package br.com.senai.api_reservas.service;

import br.com.senai.api_reservas.dto.CancelamentoResponseDTO;
import br.com.senai.api_reservas.dto.ReservaRequestDTO;
import br.com.senai.api_reservas.dto.ReservaResponseDTO;
import br.com.senai.api_reservas.entity.Reserva;
import br.com.senai.api_reservas.entity.Sala;
import br.com.senai.api_reservas.enums.StatusReserva;
import br.com.senai.api_reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.api_reservas.exception.RegraNegocioException;
import br.com.senai.api_reservas.repository.ReservaRepository;
import jdk.jshell.Snippet;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository repository;
    private final SalaService salaService;

    public ReservaService(ReservaRepository repository, SalaService salaService) {
        this.repository = repository;
        this.salaService = salaService;
    }

    @Transactional
    public ReservaResponseDTO cadastrar(ReservaRequestDTO dto){
        Sala sala = validar(dto, -1L);
        Reserva reserva = new Reserva();
        reserva.setStatus(StatusReserva.AGENDADA);
        preencher(reserva, dto, sala);
        return ReservaResponseDTO.from(repository.save(reserva));
    }

    @Transactional
    public ReservaResponseDTO atualizar(Long id, ReservaRequestDTO dto){
       Reserva reserva = buscarEntidade(id);
       Sala sala = validar(dto, id);
       preencher(reserva, dto, sala);
       return ReservaResponseDTO.from(repository.save(reserva));
    }

    @Transactional(readOnly = true)
    public List<ReservaResponseDTO> listar(Long salaId, StatusReserva status){
        return repository.filtrar(salaId, status).stream()
                .map(ReservaResponseDTO::from).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponseDTO buscarPorId(Long id){
        return ReservaResponseDTO.from(buscarEntidade(id));
    }

    @Transactional
    public CancelamentoResponseDTO cancelar(Long id){
        Reserva reserva = buscarEntidade(id);
        if(reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new RegraNegocioException("Reserva já está cancelada", HttpStatus.CONFLICT);
        }
        if(reserva.getStatus() == StatusReserva.CONCLUIDA) {
            throw new RegraNegocioException("Reserva concluída não pode ser cancelada", HttpStatus.CONFLICT);
        }
        reserva.setStatus(StatusReserva.CANCELADA);
        repository.save(reserva);
        return new CancelamentoResponseDTO(reserva.getId(), reserva.getResponsavel(), reserva.getStatus());
    }



    private Sala validar(ReservaRequestDTO dto, Long ignorarId){
        Sala sala = salaService.buscarEntidade(dto.salaId());

        if(!sala.getAtiva()){
            throw new RegraNegocioException("Sala inativa", HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if(dto.quantidadeParticipantes() > sala.getCapacidade()){
            throw new RegraNegocioException("Capacidade da sala excedida",HttpStatus.UNPROCESSABLE_ENTITY);
        }
        if(!dto.dataHoraInicio().isBefore(dto.dataHoraFim())){
            throw new RegraNegocioException("Início deve ser anterior ao término", HttpStatus.BAD_REQUEST);
        }
        if(repository.existeConflito(sala.getId(), StatusReserva.AGENDADA,
                dto.dataHoraInicio(), dto.dataHoraFim(), ignorarId)){
            throw new RegraNegocioException("Conflito de horário nesta sala", HttpStatus.CONFLICT);
        }
        return sala;
    }


    // Parece inútil mas a função na verdade, modifica o objeto que foi passado.
    //O metodo está recebendo uma referencia do objeto e modificando
    private void preencher(Reserva r, ReservaRequestDTO dto, Sala sala){
        r.setResponsavel(dto.responsavel());
        r.setEmailResponsavel(dto.emailResponsavel());
        r.setQuantidadeParticipantes(dto.quantidadeParticipantes());
        r.setDataHoraInicio(dto.dataHoraInicio());
        r.setDataHoraFim(dto.dataHoraFim());
        r.setFinalidade(dto.finalidade());
        r.setSala(sala);
    }

    private Reserva buscarEntidade(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada: "+ id));
    }


}
