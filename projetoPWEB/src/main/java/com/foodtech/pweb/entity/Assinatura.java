package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Assinatura de um cliente em uma Foodtech, vinculada a um plano.
 */
@Entity
@Table(name = "assinaturas")
public class Assinatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_assinatura", nullable = false)
    private LocalDate dataAssinatura;

    @Column(name = "valor_assinatura", precision = 10, scale = 2)
    private BigDecimal valorAssinatura;

    @Column(name = "status_assinatura", length = 50)
    private String statusAssinatura;

    @Column(name = "meses_relacionamento")
    private Integer mesesRelacionamento;

    @Column(name = "cancelamento_confirmado")
    private Boolean cancelamentoConfirmado = false;

    @Column(name = "score_renovacao", precision = 4, scale = 3)
    private BigDecimal scoreRenovacao;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_fim_vigencia")
    private LocalDate dataFimVigencia;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_cancelamento")
    private LocalDateTime dataCancelamento;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_referencia_relacionamento")
    private LocalDate dataReferenciaRelacionamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plano_id")
    private PlanoAssinatura planoAssinatura;

    public Assinatura() {}

    public Assinatura(Long id, LocalDate dataAssinatura, BigDecimal valorAssinatura,
                      String statusAssinatura, Integer mesesRelacionamento, Boolean cancelamentoConfirmado,
                      BigDecimal scoreRenovacao, LocalDate dataFimVigencia, LocalDateTime dataCancelamento,
                      LocalDate dataReferenciaRelacionamento, Cliente cliente, Foodtech foodtech,
                      PlanoAssinatura planoAssinatura) {
        this.id = id;
        this.dataAssinatura = dataAssinatura;
        this.valorAssinatura = valorAssinatura;
        this.statusAssinatura = statusAssinatura;
        this.mesesRelacionamento = mesesRelacionamento;
        this.cancelamentoConfirmado = cancelamentoConfirmado;
        this.scoreRenovacao = scoreRenovacao;
        this.dataFimVigencia = dataFimVigencia;
        this.dataCancelamento = dataCancelamento;
        this.dataReferenciaRelacionamento = dataReferenciaRelacionamento;
        this.cliente = cliente;
        this.foodtech = foodtech;
        this.planoAssinatura = planoAssinatura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataAssinatura() {
        return dataAssinatura;
    }

    public void setDataAssinatura(LocalDate dataAssinatura) {
        this.dataAssinatura = dataAssinatura;
    }

    public BigDecimal getValorAssinatura() {
        return valorAssinatura;
    }

    public void setValorAssinatura(BigDecimal valorAssinatura) {
        this.valorAssinatura = valorAssinatura;
    }

    public String getStatusAssinatura() {
        return statusAssinatura;
    }

    public void setStatusAssinatura(String statusAssinatura) {
        this.statusAssinatura = statusAssinatura;
    }

    public Integer getMesesRelacionamento() {
        return mesesRelacionamento;
    }

    public void setMesesRelacionamento(Integer mesesRelacionamento) {
        this.mesesRelacionamento = mesesRelacionamento;
    }

    public Boolean getCancelamentoConfirmado() {
        return cancelamentoConfirmado;
    }

    public void setCancelamentoConfirmado(Boolean cancelamentoConfirmado) {
        this.cancelamentoConfirmado = cancelamentoConfirmado;
    }

    public BigDecimal getScoreRenovacao() {
        return scoreRenovacao;
    }

    public void setScoreRenovacao(BigDecimal scoreRenovacao) {
        this.scoreRenovacao = scoreRenovacao;
    }

    public LocalDate getDataFimVigencia() {
        return dataFimVigencia;
    }

    public void setDataFimVigencia(LocalDate dataFimVigencia) {
        this.dataFimVigencia = dataFimVigencia;
    }

    public LocalDateTime getDataCancelamento() {
        return dataCancelamento;
    }

    public void setDataCancelamento(LocalDateTime dataCancelamento) {
        this.dataCancelamento = dataCancelamento;
    }

    public LocalDate getDataReferenciaRelacionamento() {
        return dataReferenciaRelacionamento;
    }

    public void setDataReferenciaRelacionamento(LocalDate dataReferenciaRelacionamento) {
        this.dataReferenciaRelacionamento = dataReferenciaRelacionamento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Foodtech getFoodtech() {
        return foodtech;
    }

    public void setFoodtech(Foodtech foodtech) {
        this.foodtech = foodtech;
    }

    public PlanoAssinatura getPlanoAssinatura() {
        return planoAssinatura;
    }

    public void setPlanoAssinatura(PlanoAssinatura planoAssinatura) {
        this.planoAssinatura = planoAssinatura;
    }

    @Override
    public String toString() {
        return "Assinatura #" + id + " (" + (planoAssinatura != null ? planoAssinatura.getNome() : "") + ")";
    }
}
