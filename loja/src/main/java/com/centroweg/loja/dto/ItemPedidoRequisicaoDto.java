package com.centroweg.loja.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ItemPedidoRequisicaoDto(
        @NotBlank
        String nomeItem,
        @Positive
        Long idPedido
) {
}
