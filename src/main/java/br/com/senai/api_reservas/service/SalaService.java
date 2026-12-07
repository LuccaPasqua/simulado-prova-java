package br.com.senai.api_reservas.service;

import br.com.senai.api_reservas.dto.SalasRequestDTO;
import br.com.senai.api_reservas.dto.SalasResponseDTO;
import br.com.senai.api_reservas.entity.Sala;
import br.com.senai.api_reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.api_reservas.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository repository;

    public SalaService(SalaRepository repository){
        this.repository = repository;
    }

    public SalasResponseDTO cadastrar(SalasRequestDTO dto) {
        Sala sala = new Sala();
        sala.setNome(dto.nome());
        sala.setLocalizacao(dto.localizacao());
        sala.setCapacidade(dto.capacidade());
        sala.setAtiva(dto.ativa() == null || dto.ativa());
        return SalasResponseDTO.from(repository.save(sala));
    }

    public List<SalasResponseDTO> listar(){
        return repository.findAll().stream().map(SalasResponseDTO::from).toList();
    }

    public SalasResponseDTO buscarPorId(Long id){
        return SalasResponseDTO.from(buscarEntidade(id));
    }

    public Sala buscarEntidade(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(("Sala não encontrada: "+ id)));
    }
}
