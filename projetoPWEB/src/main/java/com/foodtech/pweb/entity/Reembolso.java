package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * INFERÊNCIA: devolução parcial ou total de um pagamento.
 * Cancelamento do pedido não significa reembolso concluído.
 */
@Entity
@Table(name = "reembolsos")
public class Reembolso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal valor;

    @Column(length = 255)
    private String motivo;

    @Column(name = "status_reembolso", length = 50)
    private String statusReembolso;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_solicitacao")
    private LocalDateTime dataSolicitacao;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pagamento_id")
    private Pagamento pagamento;

    public Reembolso() {}

    public Reembolso(Long id, BigDecimal valor, String motivo, String statusReembolso,
                     LocalDateTime dataSolicitacao, LocalDateTime dataConclusao, Pagamento pagamento) {
        this.id = id;
        this.valor = valor;
        this.motivo = motivo;
        this.statusReembolso = statusReembolso;
        this.dataSolicitacao = dataSolicitacao;
        this.dataConclusao = dataConclusao;
        this.pagamento = pagamento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getStatusReembolso() {
        return statusReembolso;
    }

    public void setStatusReembolso(String statusReembolso) {
        this.statusReembolso = statusReembolso;
    }

    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(LocalDateTime dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDateTime dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    @Override
    public String toString() {
        return "Reembolso #" + id + " - R$ " + valor + " (" + statusReembolso + ")";
    }
}
