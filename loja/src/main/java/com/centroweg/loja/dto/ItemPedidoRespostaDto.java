package com.centroweg.loja.dto;

public record ItemPedidoRespostaDto(
        Long id,
        String nomeItem,
        Long idPedido
) {
}
