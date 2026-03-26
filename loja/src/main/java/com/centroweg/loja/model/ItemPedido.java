package com.centroweg.loja.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "item_pedido")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nomeItem;

    @ManyToOne
            @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    public ItemPedido(String nomeItem) {
        this.nomeItem = nomeItem;
    }
}
