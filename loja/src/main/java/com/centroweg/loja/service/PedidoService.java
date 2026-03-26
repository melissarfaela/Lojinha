package com.centroweg.loja.service;

import com.centroweg.loja.dto.PedidoRequisicaoDto;
import com.centroweg.loja.dto.PedidoRespostaDto;
import com.centroweg.loja.mapper.PedidoMapper;
import com.centroweg.loja.model.Pedido;
import com.centroweg.loja.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;

    public PedidoRespostaDto registrarPedido(PedidoRequisicaoDto pedidoRequisicaoDto){
        Pedido pedido = pedidoMapper.paraEntidade(pedidoRequisicaoDto);
        pedido = pedidoRepository.save(pedido);
        return pedidoMapper.paraResposta(pedido);
    }

    public List<PedidoRespostaDto> listarTodosPedidos(){
        List<Pedido> pedidos = pedidoRepository.findAll();
        return pedidoMapper.paraListaResposta(pedidos);
    }

    public PedidoRespostaDto listarPorId(Long id){
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não existe"));
        return pedidoMapper.paraResposta(pedido);
    }

    public PedidoRespostaDto atualizarPedido(PedidoRequisicaoDto pedidoRequisicaoDto, Long id){
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não existe"));
        pedido.setDataEntrega(pedidoRequisicaoDto.dataEntrega());
        return pedidoMapper.paraResposta(pedido);
    }

    public void deletarPedido(Long id){
        if (pedidoRepository.existsById(id)){
            pedidoRepository.deleteById(id);
        }

        throw new RuntimeException("Pedido não existe");
    }
}
