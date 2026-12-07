package br.com.senai.api_reservas.dto;

import br.com.senai.api_reservas.enums.StatusReserva;

public record CancelamentoResponseDTO(
        Long id,
        String responsavel,
        StatusReserva status
) {
}
