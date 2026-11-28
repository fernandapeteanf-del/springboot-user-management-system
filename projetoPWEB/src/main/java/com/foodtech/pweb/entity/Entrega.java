package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * INFERÊNCIA: entrega individual por empresa fornecedora e pedido.
 * O tempo legado é conservado sem presumir entrega concluída.
 */
@Entity
@Table(name = "entregas")
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "status_entrega", length = 50)
    private String statusEntrega;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_previsao")
    private LocalDateTime dataPrevisao;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_saida")
    private LocalDateTime dataSaida;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_entrega")
    private LocalDateTime dataEntrega;

    @Column(name = "tempo_previsto_min", precision = 6, scale = 2)
    private BigDecimal tempoPrevistoMin;

    @Column(name = "tempo_entrega_min", precision = 6, scale = 2)
    private BigDecimal tempoEntregaMin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    public Entrega() {}

    public Entrega(Long id, String statusEntrega, LocalDateTime dataPrevisao, LocalDateTime dataSaida,
                   LocalDateTime dataEntrega, BigDecimal tempoPrevistoMin, BigDecimal tempoEntregaMin,
                   Pedido pedido, Empresa empresa) {
        this.id = id;
        this.statusEntrega = statusEntrega;
        this.dataPrevisao = dataPrevisao;
        this.dataSaida = dataSaida;
        this.dataEntrega = dataEntrega;
        this.tempoPrevistoMin = tempoPrevistoMin;
        this.tempoEntregaMin = tempoEntregaMin;
        this.pedido = pedido;
        this.empresa = empresa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatusEntrega() {
        return statusEntrega;
    }

    public void setStatusEntrega(String statusEntrega) {
        this.statusEntrega = statusEntrega;
    }

    public LocalDateTime getDataPrevisao() {
        return dataPrevisao;
    }

    public void setDataPrevisao(LocalDateTime dataPrevisao) {
        this.dataPrevisao = dataPrevisao;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDateTime dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public BigDecimal getTempoPrevistoMin() {
        return tempoPrevistoMin;
    }

    public void setTempoPrevistoMin(BigDecimal tempoPrevistoMin) {
        this.tempoPrevistoMin = tempoPrevistoMin;
    }

    public BigDecimal getTempoEntregaMin() {
        return tempoEntregaMin;
    }

    public void setTempoEntregaMin(BigDecimal tempoEntregaMin) {
        this.tempoEntregaMin = tempoEntregaMin;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    @Override
    public String toString() {
        return "Entrega #" + id + " - " + statusEntrega;
    }
}
