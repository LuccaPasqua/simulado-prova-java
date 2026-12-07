package br.com.senai.api_reservas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record ReservaRequestDTO(
        @NotBlank String responsavel,
        @NotBlank @Email String emailResponsavel,
        @NotNull @Positive Integer quantidadeParticipantes,
        @NotNull LocalDateTime dataHoraInicio,
        @NotNull LocalDateTime dataHoraFim,
        @NotBlank String finalidade,
        @NotNull Long salaId
) {
}
