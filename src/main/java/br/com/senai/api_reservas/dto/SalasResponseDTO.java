package br.com.senai.api_reservas.dto;

import br.com.senai.api_reservas.entity.Sala;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record SalasResponseDTO(
        Long id,
        String nome,
        String localizacao,
        Integer capacidade,
        Boolean ativa
) {
    public static SalasResponseDTO from(Sala sala){
        return new SalasResponseDTO(
                sala.getId(),
                sala.getNome(),
                sala.getLocalizacao(),
                sala.getCapacidade(),
                sala.getAtiva()
        );
    }
}
