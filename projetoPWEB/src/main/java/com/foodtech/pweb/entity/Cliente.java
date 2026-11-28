package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Cliente comprador. O tipo Empresa não transforma o cliente em fornecedor.
 * Status e categoria comercial são independentes.
 */
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do cliente é obrigatório.")
    @Size(min = 2, max = 150, message = "O nome do cliente deve ter entre 2 e 150 caracteres.")
    @Column(length = 150)
    private String nome;

    @Column(length = 100)
    private String cidade;

    @Column(length = 2)
    private String estado;

    @Column(length = 50)
    private String regiao;

    @Column(name = "faixa_etaria", length = 50)
    private String faixaEtaria;

    @Column(name = "faixa_renda", length = 50)
    private String faixaRenda;

    @Column(name = "tipo_cliente", length = 50)
    private String tipoCliente;

    @Column(name = "canal_aquisicao", length = 50)
    private String canalAquisicao;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;

    @Column(name = "status_cliente", length = 50)
    private String statusCliente;

    @Column(name = "score_churn")
    private Float scoreChurn;

    @Column(name = "categoria_cliente", length = 50)
    private String categoriaCliente;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Pedido> pedidos = new ArrayList<>();

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Assinatura> assinaturas = new ArrayList<>();

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Atendimento> atendimentos = new ArrayList<>();

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes = new ArrayList<>();

    public Cliente() {}

    public Cliente(Long id, String nome, String cidade, String estado, String regiao, String faixaEtaria,
                   String faixaRenda, String tipoCliente, String canalAquisicao, LocalDateTime dataCadastro,
                   String statusCliente, Float scoreChurn, String categoriaCliente) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.estado = estado;
        this.regiao = regiao;
        this.faixaEtaria = faixaEtaria;
        this.faixaRenda = faixaRenda;
        this.tipoCliente = tipoCliente;
        this.canalAquisicao = canalAquisicao;
        this.dataCadastro = dataCadastro;
        this.statusCliente = statusCliente;
        this.scoreChurn = scoreChurn;
        this.categoriaCliente = categoriaCliente;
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

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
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

    public String getFaixaEtaria() {
        return faixaEtaria;
    }

    public void setFaixaEtaria(String faixaEtaria) {
        this.faixaEtaria = faixaEtaria;
    }

    public String getFaixaRenda() {
        return faixaRenda;
    }

    public void setFaixaRenda(String faixaRenda) {
        this.faixaRenda = faixaRenda;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getCanalAquisicao() {
        return canalAquisicao;
    }

    public void setCanalAquisicao(String canalAquisicao) {
        this.canalAquisicao = canalAquisicao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getStatusCliente() {
        return statusCliente;
    }

    public void setStatusCliente(String statusCliente) {
        this.statusCliente = statusCliente;
    }

    public Float getScoreChurn() {
        return scoreChurn;
    }

    public void setScoreChurn(Float scoreChurn) {
        this.scoreChurn = scoreChurn;
    }

    public String getCategoriaCliente() {
        return categoriaCliente;
    }

    public void setCategoriaCliente(String categoriaCliente) {
        this.categoriaCliente = categoriaCliente;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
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

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }

    @Override
    public String toString() {
        return (nome != null && !nome.isBlank()) ? nome : ("Cliente #" + id);
    }
}
