package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Mapeia a aba Logistica_Entregas.
 * Cada linha é um agregado operacional por Foodtech, data e tipo de veículo.
 */
@Entity
@Table(name = "operacoes_logisticas")
public class OperacaoLogistica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_operacao", nullable = false)
    private LocalDate dataOperacao;

    @Column(name = "tipo_veiculo", length = 50)
    private String tipoVeiculo;

    @Column(name = "quantidade_entregas")
    private Integer quantidadeEntregas;

    @Column(name = "custo_medio_entrega", precision = 10, scale = 2)
    private BigDecimal custoMedioEntrega;

    @Column(name = "tempo_medio_entrega_min", precision = 6, scale = 2)
    private BigDecimal tempoMedioEntregaMin;

    @Column(name = "avaliacao_entregador", precision = 3, scale = 2)
    private BigDecimal avaliacaoEntregador;

    @Column(name = "score_eficiencia_operacional", precision = 5, scale = 2)
    private BigDecimal scoreEficienciaOperacional;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    public OperacaoLogistica() {}

    public OperacaoLogistica(Long id, LocalDate dataOperacao, String tipoVeiculo, Integer quantidadeEntregas,
                             BigDecimal custoMedioEntrega, BigDecimal tempoMedioEntregaMin,
                             BigDecimal avaliacaoEntregador, BigDecimal scoreEficienciaOperacional,
                             Foodtech foodtech) {
        this.id = id;
        this.dataOperacao = dataOperacao;
        this.tipoVeiculo = tipoVeiculo;
        this.quantidadeEntregas = quantidadeEntregas;
        this.custoMedioEntrega = custoMedioEntrega;
        this.tempoMedioEntregaMin = tempoMedioEntregaMin;
        this.avaliacaoEntregador = avaliacaoEntregador;
        this.scoreEficienciaOperacional = scoreEficienciaOperacional;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataOperacao() {
        return dataOperacao;
    }

    public void setDataOperacao(LocalDate dataOperacao) {
        this.dataOperacao = dataOperacao;
    }

    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    public void setTipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }

    public Integer getQuantidadeEntregas() {
        return quantidadeEntregas;
    }

    public void setQuantidadeEntregas(Integer quantidadeEntregas) {
        this.quantidadeEntregas = quantidadeEntregas;
    }

    public BigDecimal getCustoMedioEntrega() {
        return custoMedioEntrega;
    }

    public void setCustoMedioEntrega(BigDecimal custoMedioEntrega) {
        this.custoMedioEntrega = custoMedioEntrega;
    }

    public BigDecimal getTempoMedioEntregaMin() {
        return tempoMedioEntregaMin;
    }

    public void setTempoMedioEntregaMin(BigDecimal tempoMedioEntregaMin) {
        this.tempoMedioEntregaMin = tempoMedioEntregaMin;
    }

    public BigDecimal getAvaliacaoEntregador() {
        return avaliacaoEntregador;
    }

    public void setAvaliacaoEntregador(BigDecimal avaliacaoEntregador) {
        this.avaliacaoEntregador = avaliacaoEntregador;
    }

    public BigDecimal getScoreEficienciaOperacional() {
        return scoreEficienciaOperacional;
    }

    public void setScoreEficienciaOperacional(BigDecimal scoreEficienciaOperacional) {
        this.scoreEficienciaOperacional = scoreEficienciaOperacional;
    }

    public Foodtech getFoodtech() {
        return foodtech;
    }

    public void setFoodtech(Foodtech foodtech) {
        this.foodtech = foodtech;
    }

    @Override
    public String toString() {
        return "Logística #" + id + " (" + tipoVeiculo + " - " + dataOperacao + ")";
    }
}
