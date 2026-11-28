package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Oferta de produto de uma única Empresa em uma única Foodtech, preservando Produtos.foodtech_id.
 * Uma empresa pode publicar ofertas em várias plataformas.
 */
@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_produto", nullable = false, length = 150)
    private String nomeProduto;

    @Column(name = "categoria_produto", length = 100)
    private String categoriaProduto;

    @Column(name = "preco_produto", precision = 10, scale = 2)
    private BigDecimal precoProduto;

    @Column
    private Integer calorias;

    @Column(name = "avaliacao_media", precision = 3, scale = 2)
    private BigDecimal avaliacaoMedia;

    @Column(name = "quantidade_vendida_mes")
    private Integer quantidadeVendidaMes;

    @Column(name = "margem_lucro_percentual", precision = 5, scale = 2)
    private BigDecimal margemLucroPercentual;

    @Column(name = "mes_referencia_vendas", length = 20)
    private String mesReferenciaVendas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    private Estoque estoque;

    @OneToMany(mappedBy = "produto")
    private List<ItemPedido> itensPedido = new ArrayList<>();

    public Produto() {}

    public Produto(Long id, String nomeProduto, String categoriaProduto, BigDecimal precoProduto,
                   Integer calorias, BigDecimal avaliacaoMedia, Integer quantidadeVendidaMes,
                   BigDecimal margemLucroPercentual, String mesReferenciaVendas,
                   Empresa empresa, Foodtech foodtech) {
        this.id = id;
        this.nomeProduto = nomeProduto;
        this.categoriaProduto = categoriaProduto;
        this.precoProduto = precoProduto;
        this.calorias = calorias;
        this.avaliacaoMedia = avaliacaoMedia;
        this.quantidadeVendidaMes = quantidadeVendidaMes;
        this.margemLucroPercentual = margemLucroPercentual;
        this.mesReferenciaVendas = mesReferenciaVendas;
        this.empresa = empresa;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getCategoriaProduto() {
        return categoriaProduto;
    }

    public void setCategoriaProduto(String categoriaProduto) {
        this.categoriaProduto = categoriaProduto;
    }

    public BigDecimal getPrecoProduto() {
        return precoProduto;
    }

    public void setPrecoProduto(BigDecimal precoProduto) {
        this.precoProduto = precoProduto;
    }

    public Integer getCalorias() {
        return calorias;
    }

    public void setCalorias(Integer calorias) {
        this.calorias = calorias;
    }

    public BigDecimal getAvaliacaoMedia() {
        return avaliacaoMedia;
    }

    public void setAvaliacaoMedia(BigDecimal avaliacaoMedia) {
        this.avaliacaoMedia = avaliacaoMedia;
    }

    public Integer getQuantidadeVendidaMes() {
        return quantidadeVendidaMes;
    }

    public void setQuantidadeVendidaMes(Integer quantidadeVendidaMes) {
        this.quantidadeVendidaMes = quantidadeVendidaMes;
    }

    public BigDecimal getMargemLucroPercentual() {
        return margemLucroPercentual;
    }

    public void setMargemLucroPercentual(BigDecimal margemLucroPercentual) {
        this.margemLucroPercentual = margemLucroPercentual;
    }

    public String getMesReferenciaVendas() {
        return mesReferenciaVendas;
    }

    public void setMesReferenciaVendas(String mesReferenciaVendas) {
        this.mesReferenciaVendas = mesReferenciaVendas;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public Foodtech getFoodtech() {
        return foodtech;
    }

    public void setFoodtech(Foodtech foodtech) {
        this.foodtech = foodtech;
    }

    public Estoque getEstoque() {
        return estoque;
    }

    public void setEstoque(Estoque estoque) {
        this.estoque = estoque;
        if (estoque != null) {
            estoque.setProduto(this);
        }
    }

    public List<ItemPedido> getItensPedido() {
        return itensPedido;
    }

    public void setItensPedido(List<ItemPedido> itensPedido) {
        this.itensPedido = itensPedido;
    }

    @Override
    public String toString() {
        return nomeProduto != null ? nomeProduto : ("Produto #" + id);
    }
}
