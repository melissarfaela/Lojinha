package com.centroweg.loja.service;

import com.centroweg.loja.dto.ItemPedidoRequisicaoDto;
import com.centroweg.loja.dto.ItemPedidoRespostaDto;
import com.centroweg.loja.mapper.ItemPedidoMapper;
import com.centroweg.loja.model.ItemPedido;
import com.centroweg.loja.model.Pedido;
import com.centroweg.loja.repository.ItemPedidoRepository;
import com.centroweg.loja.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    public final ItemPedidoRepository itemPedidoRepository;
    public final PedidoRepository pedidoRepository;

    public final ItemPedidoMapper itemPedidoMapper;

    public ItemPedidoRespostaDto registrarItemPedido(
            ItemPedidoRequisicaoDto itemPedidoRequisicaoDto
    ) {
        Pedido pedido = pedidoRepository.findById(
                itemPedidoRequisicaoDto.idPedido())
                .orElseThrow(() -> new RuntimeException("Pedido não Existe"));

        ItemPedido itemPedido = itemPedidoMapper.paraEntidade(
                itemPedidoRequisicaoDto
        );

        itemPedido.setPedido(pedido);

        return itemPedidoMapper.paraResposta(itemPedidoRepository.save(itemPedido));
    }
}
