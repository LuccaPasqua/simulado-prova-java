package br.com.senai.api_reservas.dto;

import br.com.senai.api_reservas.entity.Reserva;
import br.com.senai.api_reservas.entity.Sala;
import br.com.senai.api_reservas.enums.StatusReserva;

import java.time.LocalDateTime;

public record ReservaResponseDTO(
        Long id, String responsavel, String emailResponsavel,
        Integer quantidadeParticipantes,
        LocalDateTime dataHoraInicio, LocalDateTime dataHoraFim,
        String finalidade, StatusReserva status, SalaResumoDTO sala
) {
    public static ReservaResponseDTO from(Reserva r) {
        Sala s = r.getSala();
        return new ReservaResponseDTO(
                r.getId(),
                r.getResponsavel(),
                r.getEmailResponsavel(),
                r.getQuantidadeParticipantes(),
                r.getDataHoraInicio(),
                r.getDataHoraFim(),
                r.getFinalidade(),
                r.getStatus(),
                new SalaResumoDTO(s.getId(), s.getNome(), s.getLocalizacao()));
    }
}
