package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * INFERÊNCIA: tentativa de pagamento separada do pedido.
 * Um pedido pode ter tentativas sem sucesso, mas apenas uma cobrança aprovada vigente neste modelo.
 */
@Entity
@Table(name = "pagamentos")
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "forma_pagamento", length = 50)
    private String formaPagamento;

    @Column(precision = 10, scale = 2)
    private BigDecimal valor;

    @Column(name = "status_pagamento", length = 50)
    private String statusPagamento;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_confirmacao")
    private LocalDateTime dataConfirmacao;

    @Column(name = "referencia_transacao", length = 100)
    private String referenciaTransacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @OneToMany(mappedBy = "pagamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reembolso> reembolsos = new ArrayList<>();

    public Pagamento() {}

    public Pagamento(Long id, String formaPagamento, BigDecimal valor, String statusPagamento,
                     LocalDateTime dataCriacao, LocalDateTime dataConfirmacao,
                     String referenciaTransacao, Pedido pedido) {
        this.id = id;
        this.formaPagamento = formaPagamento;
        this.valor = valor;
        this.statusPagamento = statusPagamento;
        this.dataCriacao = dataCriacao;
        this.dataConfirmacao = dataConfirmacao;
        this.referenciaTransacao = referenciaTransacao;
        this.pedido = pedido;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataConfirmacao() {
        return dataConfirmacao;
    }

    public void setDataConfirmacao(LocalDateTime dataConfirmacao) {
        this.dataConfirmacao = dataConfirmacao;
    }

    public String getReferenciaTransacao() {
        return referenciaTransacao;
    }

    public void setReferenciaTransacao(String referenciaTransacao) {
        this.referenciaTransacao = referenciaTransacao;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<Reembolso> getReembolsos() {
        return reembolsos;
    }

    public void setReembolsos(List<Reembolso> reembolsos) {
        this.reembolsos = reembolsos;
    }

    @Override
    public String toString() {
        return "Pagamento #" + id + " - " + formaPagamento + " (" + statusPagamento + ")";
    }
}
