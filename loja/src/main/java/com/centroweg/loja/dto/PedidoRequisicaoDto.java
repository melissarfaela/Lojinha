package com.centroweg.loja.dto;

import jakarta.validation.constraints.Future;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PedidoRequisicaoDto(
        @Future(message = "Data de Entrega tem que ser no Futuro")
        LocalDate dataEntrega
){
}
