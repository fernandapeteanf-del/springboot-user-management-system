package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Classe associativa original preservada. Um item por par Pedido–Produto;
 * produtos repetidos são consolidados na quantidade.
 */
@Entity
@Table(name = "itens_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer quantidade = 1;

    @Column(precision = 10, scale = 2)
    private BigDecimal valor = BigDecimal.ZERO;

    @Column(name = "sub_total", precision = 10, scale = 2)
    private BigDecimal subTotal = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    public ItemPedido() {}

    public ItemPedido(Long id, Integer quantidade, BigDecimal valor, BigDecimal subTotal, Pedido pedido, Produto produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.valor = valor;
        this.subTotal = subTotal;
        this.pedido = pedido;
        this.produto = produto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
        recalcularSubTotal();
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
        recalcularSubTotal();
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void recalcularSubTotal() {
        if (this.quantidade != null && this.valor != null) {
            this.subTotal = this.valor.multiply(BigDecimal.valueOf(this.quantidade));
        }
    }

    @Override
    public String toString() {
        return (produto != null ? produto.getNomeProduto() : "Item #" + id) + " (x" + quantidade + ")";
    }
}
