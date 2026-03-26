package com.centroweg.loja.mapper;

import com.centroweg.loja.dto.ItemPedidoRequisicaoDto;
import com.centroweg.loja.dto.ItemPedidoRespostaDto;
import com.centroweg.loja.model.ItemPedido;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ItemPedidoMapper {

    public ItemPedido paraEntidade(ItemPedidoRequisicaoDto itemPedidoRequisicaoDto){
        return new ItemPedido(
                itemPedidoRequisicaoDto.nomeItem()
        );
    }

    public ItemPedidoRespostaDto paraResposta(ItemPedido itemPedido){
        return new ItemPedidoRespostaDto(
                itemPedido.getId(),
                itemPedido.getNomeItem(),
                itemPedido.getPedido().getId()
        );
    }
}
