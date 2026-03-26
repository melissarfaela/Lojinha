package com.centroweg.loja.controller;

import com.centroweg.loja.dto.PedidoRequisicaoDto;
import com.centroweg.loja.dto.PedidoRespostaDto;
import com.centroweg.loja.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public PedidoRespostaDto registrarPedido(@Valid @RequestBody PedidoRequisicaoDto pedidoRequisicaoDto){
        return pedidoService.registrarPedido(pedidoRequisicaoDto);
    }

    @GetMapping()
    public List<PedidoRespostaDto> listarTodosPedidos(){
        return pedidoService.listarTodosPedidos();
    }

    @GetMapping("/{id}")
    public PedidoRespostaDto listarPorId(@PathVariable Long id){
        return pedidoService.listarPorId(id);
    }

    @PutMapping("{id}")
    public PedidoRespostaDto atualizarPedido(@RequestBody PedidoRequisicaoDto pedidoRequisicaoDto, @PathVariable Long id){
        return pedidoService.atualizarPedido(pedidoRequisicaoDto, id);
    }

    @DeleteMapping("{id}")
    public void deletarPedido(@PathVariable Long id){
        pedidoService.deletarPedido(id);
    }

}
