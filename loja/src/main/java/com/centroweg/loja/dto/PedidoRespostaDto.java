package com.centroweg.loja.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PedidoRespostaDto(
        Long id,
        LocalDateTime dataGeracao,
        LocalDate dataEnterga
) {
}
