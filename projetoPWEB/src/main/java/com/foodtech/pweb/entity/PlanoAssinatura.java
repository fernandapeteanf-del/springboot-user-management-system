package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Plano oferecido por uma Foodtech.
 * O valor contratado efetivo fica registrado na Assinatura.
 */
@Entity
@Table(name = "planos_assinatura")
public class PlanoAssinatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 50)
    private String periodicidade;

    @Column(length = 50)
    private String categoria;

    @Column(name = "valor_base", precision = 10, scale = 2)
    private BigDecimal valorBase;

    @Column(nullable = false)
    private Boolean ativo = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @OneToMany(mappedBy = "planoAssinatura", cascade = CascadeType.ALL)
    private List<Assinatura> assinaturas = new ArrayList<>();

    public PlanoAssinatura() {}

    public PlanoAssinatura(Long id, String nome, String periodicidade, String categoria,
                           BigDecimal valorBase, Boolean ativo, Foodtech foodtech) {
        this.id = id;
        this.nome = nome;
        this.periodicidade = periodicidade;
        this.categoria = categoria;
        this.valorBase = valorBase;
        this.ativo = ativo;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPeriodicidade() {
        return periodicidade;
    }

    public void setPeriodicidade(String periodicidade) {
        this.periodicidade = periodicidade;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValorBase() {
        return valorBase;
    }

    public void setValorBase(BigDecimal valorBase) {
        this.valorBase = valorBase;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Foodtech getFoodtech() {
        return foodtech;
    }

    public void setFoodtech(Foodtech foodtech) {
        this.foodtech = foodtech;
    }

    public List<Assinatura> getAssinaturas() {
        return assinaturas;
    }

    public void setAssinaturas(List<Assinatura> assinaturas) {
        this.assinaturas = assinaturas;
    }

    @Override
    public String toString() {
        return nome != null ? (nome + " (" + periodicidade + " - R$ " + valorBase + ")") : ("Plano #" + id);
    }
}
