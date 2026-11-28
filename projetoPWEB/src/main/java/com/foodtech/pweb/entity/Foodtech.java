package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Plataforma que intermedeia pedidos. Interpretação proposta para o núcleo do sistema;
 * o Excel abrange diferentes segmentos e modelos de negócio.
 */
@Entity
@Table(name = "foodtechs")
public class Foodtech {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da Foodtech é obrigatório.")
    @Size(min = 2, max = 150, message = "O nome deve ter entre 2 e 150 caracteres.")
    @Column(nullable = false, length = 150)
    private String nome;

    @Size(max = 100, message = "O segmento deve ter no máximo 100 caracteres.")
    @Column(length = 100)
    private String segmento;

    @Size(max = 100, message = "A cidade sede deve ter no máximo 100 caracteres.")
    @Column(name = "cidade_sede", length = 100)
    private String cidadeSede;

    @Size(max = 2, message = "Informe a sigla UF com 2 letras.")
    @Column(length = 2)
    private String estado;

    @Column(length = 50)
    private String regiao;

    @Column(name = "ano_fundacao")
    private Integer anoFundacao;

    @Column(length = 50)
    private String porte;

    @Column(name = "investimento_estimado", precision = 15, scale = 2)
    private BigDecimal investimentoEstimado;

    @Column(name = "modelo_negocio", length = 100)
    private String modeloNegocio;

    // Relacionamentos com as demais entidades do ecossistema
    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Produto> produtos = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlanoAssinatura> planos = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Assinatura> assinaturas = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Atendimento> atendimentos = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OperacaoLogistica> operacoesLogisticas = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FinanceiroMensal> demonstrativosFinanceiros = new ArrayList<>();

    @OneToMany(mappedBy = "foodtech", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CupomDesconto> cupons = new ArrayList<>();

    public Foodtech() {}

    public Foodtech(Long id, String nome, String segmento, String cidadeSede, String estado,
                    String regiao, Integer anoFundacao, String porte, BigDecimal investimentoEstimado,
                    String modeloNegocio) {
        this.id = id;
        this.nome = nome;
        this.segmento = segmento;
        this.cidadeSede = cidadeSede;
        this.estado = estado;
        this.regiao = regiao;
        this.anoFundacao = anoFundacao;
        this.porte = porte;
        this.investimentoEstimado = investimentoEstimado;
        this.modeloNegocio = modeloNegocio;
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

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    public String getCidadeSede() {
        return cidadeSede;
    }

    public void setCidadeSede(String cidadeSede) {
        this.cidadeSede = cidadeSede;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    public Integer getAnoFundacao() {
        return anoFundacao;
    }

    public void setAnoFundacao(Integer anoFundacao) {
        this.anoFundacao = anoFundacao;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public BigDecimal getInvestimentoEstimado() {
        return investimentoEstimado;
    }

    public void setInvestimentoEstimado(BigDecimal investimentoEstimado) {
        this.investimentoEstimado = investimentoEstimado;
    }

    public String getModeloNegocio() {
        return modeloNegocio;
    }

    public void setModeloNegocio(String modeloNegocio) {
        this.modeloNegocio = modeloNegocio;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public List<PlanoAssinatura> getPlanos() {
        return planos;
    }

    public void setPlanos(List<PlanoAssinatura> planos) {
        this.planos = planos;
    }

    public List<Assinatura> getAssinaturas() {
        return assinaturas;
    }

    public void setAssinaturas(List<Assinatura> assinaturas) {
        this.assinaturas = assinaturas;
    }

    public List<Atendimento> getAtendimentos() {
        return atendimentos;
    }

    public void setAtendimentos(List<Atendimento> atendimentos) {
        this.atendimentos = atendimentos;
    }

    public List<OperacaoLogistica> getOperacoesLogisticas() {
        return operacoesLogisticas;
    }

    public void setOperacoesLogisticas(List<OperacaoLogistica> operacoesLogisticas) {
        this.operacoesLogisticas = operacoesLogisticas;
    }

    public List<FinanceiroMensal> getDemonstrativosFinanceiros() {
        return demonstrativosFinanceiros;
    }

    public void setDemonstrativosFinanceiros(List<FinanceiroMensal> demonstrativosFinanceiros) {
        this.demonstrativosFinanceiros = demonstrativosFinanceiros;
    }

    public List<CupomDesconto> getCupons() {
        return cupons;
    }

    public void setCupons(List<CupomDesconto> cupons) {
        this.cupons = cupons;
    }

    @Override
    public String toString() {
        return nome != null ? nome : ("Foodtech #" + id);
    }
}
