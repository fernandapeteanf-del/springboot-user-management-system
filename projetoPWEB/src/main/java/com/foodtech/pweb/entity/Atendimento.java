package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Atendimento de um cliente numa Foodtech. Pode se referir a um pedido ou assinatura.
 */
@Entity
@Table(name = "atendimentos")
public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_atendimento")
    private LocalDate dataAtendimento;

    @Column(name = "canal_atendimento", length = 50)
    private String canalAtendimento;

    @Column(length = 200)
    private String assunto;

    @Column(name = "tempo_atendimento_min", precision = 6, scale = 2)
    private BigDecimal tempoAtendimentoMin;

    @Column(name = "resolvido_primeiro_contato")
    private Boolean resolvidoPrimeiroContato = false;

    @Column(name = "nota_nps")
    private Integer notaNps;

    @Column(name = "categoria_nps", length = 50)
    private String categoriaNps;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assinatura_id")
    private Assinatura assinatura;

    public Atendimento() {}

    public Atendimento(Long id, LocalDate dataAtendimento, String canalAtendimento, String assunto,
                       BigDecimal tempoAtendimentoMin, Boolean resolvidoPrimeiroContato, Integer notaNps,
                       String categoriaNps, Cliente cliente, Foodtech foodtech) {
        this.id = id;
        this.dataAtendimento = dataAtendimento;
        this.canalAtendimento = canalAtendimento;
        this.assunto = assunto;
        this.tempoAtendimentoMin = tempoAtendimentoMin;
        this.resolvidoPrimeiroContato = resolvidoPrimeiroContato;
        this.notaNps = notaNps;
        this.categoriaNps = categoriaNps;
        this.cliente = cliente;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataAtendimento() {
        return dataAtendimento;
    }

    public void setDataAtendimento(LocalDate dataAtendimento) {
        this.dataAtendimento = dataAtendimento;
    }

    public String getCanalAtendimento() {
        return canalAtendimento;
    }

    public void setCanalAtendimento(String canalAtendimento) {
        this.canalAtendimento = canalAtendimento;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public BigDecimal getTempoAtendimentoMin() {
        return tempoAtendimentoMin;
    }

    public void setTempoAtendimentoMin(BigDecimal tempoAtendimentoMin) {
        this.tempoAtendimentoMin = tempoAtendimentoMin;
    }

    public Boolean getResolvidoPrimeiroContato() {
        return resolvidoPrimeiroContato;
    }

    public void setResolvidoPrimeiroContato(Boolean resolvidoPrimeiroContato) {
        this.resolvidoPrimeiroContato = resolvidoPrimeiroContato;
    }

    public Integer getNotaNps() {
        return notaNps;
    }

    public void setNotaNps(Integer notaNps) {
        this.notaNps = notaNps;
        atualizarCategoriaNps();
    }

    public String getCategoriaNps() {
        return categoriaNps;
    }

    public void setCategoriaNps(String categoriaNps) {
        this.categoriaNps = categoriaNps;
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

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Assinatura getAssinatura() {
        return assinatura;
    }

    public void setAssinatura(Assinatura assinatura) {
        this.assinatura = assinatura;
    }

    public void atualizarCategoriaNps() {
        if (notaNps != null) {
            if (notaNps <= 6) {
                this.categoriaNps = "Detrator";
            } else if (notaNps <= 8) {
                this.categoriaNps = "Neutro";
            } else {
                this.categoriaNps = "Promotor";
            }
        }
    }

    @Override
    public String toString() {
        return "Atendimento #" + id + " - " + assunto;
    }
}
