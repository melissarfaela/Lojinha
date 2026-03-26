package com.centroweg.loja.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedido")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dataGeracao;

    @Column(nullable = false)
    private LocalDate dataEntrega;

    public Pedido(LocalDateTime dataGeracao, LocalDate dataEntrega) {
        this.dataGeracao = dataGeracao;
        this.dataEntrega = dataEntrega;
    }

    @OneToMany(mappedBy = "pedido")
    private List<ItemPedido> pedidos;

    public Pedido(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
        this.dataGeracao = LocalDateTime.now();
    }
}
