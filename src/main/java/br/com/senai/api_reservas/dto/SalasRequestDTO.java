package br.com.senai.api_reservas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SalasRequestDTO(
        @NotBlank String nome,
        @NotBlank String localizacao,
        @NotNull @Positive Integer capacidade,
        Boolean ativa
) {
}


