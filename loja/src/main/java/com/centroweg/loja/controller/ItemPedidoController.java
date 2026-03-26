package com.centroweg.loja.controller;

import com.centroweg.loja.dto.ItemPedidoRequisicaoDto;
import com.centroweg.loja.dto.ItemPedidoRespostaDto;
import com.centroweg.loja.service.ItemPedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/itens")
@RequiredArgsConstructor
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    @PostMapping
    public ItemPedidoRespostaDto registrarItemPedido(@Valid @RequestBody ItemPedidoRequisicaoDto itemPedidoRequisicaoDto){
        return itemPedidoService.registrarItemPedido(itemPedidoRequisicaoDto);
    }

}
