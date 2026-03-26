package com.centroweg.loja.mapper;

import com.centroweg.loja.dto.PedidoRequisicaoDto;
import com.centroweg.loja.dto.PedidoRespostaDto;
import com.centroweg.loja.model.Pedido;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PedidoMapper {

    public Pedido paraEntidade(PedidoRequisicaoDto pedidoRequisicaoDto){
        return new Pedido(
                pedidoRequisicaoDto.dataEntrega()
        );
    }

    public PedidoRespostaDto paraResposta(Pedido pedido){
        return new PedidoRespostaDto(
                pedido.getId(),
                pedido.getDataGeracao(),
                pedido.getDataEntrega()
        );
    }

    public List<PedidoRespostaDto> paraListaResposta(List<Pedido> pedidos){
        List<PedidoRespostaDto> lista = new ArrayList<>();

        for(Pedido pedido : pedidos){
            lista.add(paraResposta(pedido));
        }

        return lista;
    }
}
