package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Demonstrativo mensal agregado por Foodtech.
 * Não é uma transação nem uma cobrança individual.
 */
@Entity
@Table(name = "financeiro_mensal")
public class FinanceiroMensal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_referencia", nullable = false)
    private LocalDate dataReferencia;

    @Column(name = "clientes_ativos")
    private Integer clientesAtivos;

    @Column(name = "receita_pedidos", precision = 15, scale = 2)
    private BigDecimal receitaPedidos;

    @Column(name = "receita_assinaturas", precision = 15, scale = 2)
    private BigDecimal receitaAssinaturas;

    @Column(name = "receita_b2b", precision = 15, scale = 2)
    private BigDecimal receitaB2b;

    @Column(name = "custo_operacional", precision = 15, scale = 2)
    private BigDecimal custoOperacional;

    @Column(precision = 10, scale = 2)
    private BigDecimal cac;

    @Column(precision = 10, scale = 2)
    private BigDecimal ltv;

    @Column(name = "taxa_churn_percentual", precision = 5, scale = 2)
    private BigDecimal taxaChurnPercentual;

    @Column(name = "resultado_operacional", precision = 15, scale = 2)
    private BigDecimal resultadoOperacional;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    public FinanceiroMensal() {}

    public FinanceiroMensal(Long id, LocalDate dataReferencia, Integer clientesAtivos,
                            BigDecimal receitaPedidos, BigDecimal receitaAssinaturas, BigDecimal receitaB2b,
                            BigDecimal custoOperacional, BigDecimal cac, BigDecimal ltv,
                            BigDecimal taxaChurnPercentual, BigDecimal resultadoOperacional, Foodtech foodtech) {
        this.id = id;
        this.dataReferencia = dataReferencia;
        this.clientesAtivos = clientesAtivos;
        this.receitaPedidos = receitaPedidos;
        this.receitaAssinaturas = receitaAssinaturas;
        this.receitaB2b = receitaB2b;
        this.custoOperacional = custoOperacional;
        this.cac = cac;
        this.ltv = ltv;
        this.taxaChurnPercentual = taxaChurnPercentual;
        this.resultadoOperacional = resultadoOperacional;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataReferencia() {
        return dataReferencia;
    }

    public void setDataReferencia(LocalDate dataReferencia) {
        this.dataReferencia = dataReferencia;
    }

    public Integer getClientesAtivos() {
        return clientesAtivos;
    }

    public void setClientesAtivos(Integer clientesAtivos) {
        this.clientesAtivos = clientesAtivos;
    }

    public BigDecimal getReceitaPedidos() {
        return receitaPedidos;
    }

    public void setReceitaPedidos(BigDecimal receitaPedidos) {
        this.receitaPedidos = receitaPedidos;
    }

    public BigDecimal getReceitaAssinaturas() {
        return receitaAssinaturas;
    }

    public void setReceitaAssinaturas(BigDecimal receitaAssinaturas) {
        this.receitaAssinaturas = receitaAssinaturas;
    }

    public BigDecimal getReceitaB2b() {
        return receitaB2b;
    }

    public void setReceitaB2b(BigDecimal receitaB2b) {
        this.receitaB2b = receitaB2b;
    }

    public BigDecimal getCustoOperacional() {
        return custoOperacional;
    }

    public void setCustoOperacional(BigDecimal custoOperacional) {
        this.custoOperacional = custoOperacional;
    }

    public BigDecimal getCac() {
        return cac;
    }

    public void setCac(BigDecimal cac) {
        this.cac = cac;
    }

    public BigDecimal getLtv() {
        return ltv;
    }

    public void setLtv(BigDecimal ltv) {
        this.ltv = ltv;
    }

    public BigDecimal getTaxaChurnPercentual() {
        return taxaChurnPercentual;
    }

    public void setTaxaChurnPercentual(BigDecimal taxaChurnPercentual) {
        this.taxaChurnPercentual = taxaChurnPercentual;
    }

    public BigDecimal getResultadoOperacional() {
        return resultadoOperacional;
    }

    public void setResultadoOperacional(BigDecimal resultadoOperacional) {
        this.resultadoOperacional = resultadoOperacional;
    }

    public Foodtech getFoodtech() {
        return foodtech;
    }

    public void setFoodtech(Foodtech foodtech) {
        this.foodtech = foodtech;
    }

    @Override
    public String toString() {
        return "Demonstrativo #" + id + " (" + dataReferencia + ")";
    }
}
