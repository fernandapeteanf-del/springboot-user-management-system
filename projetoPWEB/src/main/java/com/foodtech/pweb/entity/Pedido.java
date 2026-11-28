package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Pedido de um cliente em uma Foodtech; os produtos podem ser fornecidos por várias empresas participantes.
 * Invariante de integridade: total = soma(itens.subTotal) + taxaEntrega - desconto.
 */
@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Column(nullable = false)
    private LocalDateTime data;

    @NotNull(message = "Informe o valor total do pedido.")
    @DecimalMin(value = "0.00", message = "O valor total não pode ser negativo.")
    @Column(precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @DecimalMin(value = "0.00", message = "O desconto não pode ser negativo.")
    @Column(precision = 10, scale = 2)
    private BigDecimal desconto = BigDecimal.ZERO;

    @DecimalMin(value = "0.00", message = "A taxa de entrega não pode ser negativa.")
    @Column(name = "taxa_entrega", precision = 10, scale = 2)
    private BigDecimal taxaEntrega = BigDecimal.ZERO;

    @Column(name = "status_pedido", length = 50)
    private String statusPedido;

    @Column(name = "probabilidade_recompra", precision = 4, scale = 3)
    private BigDecimal probabilidadeRecompra;

    @NotNull(message = "Selecione o cliente do pedido.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @NotNull(message = "Selecione a plataforma Foodtech.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cupom_id")
    private CupomDesconto cupom;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoricoStatusPedido> historico = new ArrayList<>();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pagamento> pagamentos = new ArrayList<>();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Entrega> entregas = new ArrayList<>();

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private Avaliacao avaliacao;

    public Pedido() {}

    public Pedido(Long id, LocalDateTime data, BigDecimal total, BigDecimal desconto,
                  BigDecimal taxaEntrega, String statusPedido, BigDecimal probabilidadeRecompra,
                  Cliente cliente, Foodtech foodtech) {
        this.id = id;
        this.data = data;
        this.total = total;
        this.desconto = desconto;
        this.taxaEntrega = taxaEntrega;
        this.statusPedido = statusPedido;
        this.probabilidadeRecompra = probabilidadeRecompra;
        this.cliente = cliente;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public BigDecimal getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(BigDecimal taxaEntrega) {
        this.taxaEntrega = taxaEntrega;
    }

    public String getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(String statusPedido) {
        this.statusPedido = statusPedido;
    }

    public BigDecimal getProbabilidadeRecompra() {
        return probabilidadeRecompra;
    }

    public void setProbabilidadeRecompra(BigDecimal probabilidadeRecompra) {
        this.probabilidadeRecompra = probabilidadeRecompra;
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

    public CupomDesconto getCupom() {
        return cupom;
    }

    public void setCupom(CupomDesconto cupom) {
        this.cupom = cupom;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public List<HistoricoStatusPedido> getHistorico() {
        return historico;
    }

    public void setHistorico(List<HistoricoStatusPedido> historico) {
        this.historico = historico;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<Pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }

    public List<Entrega> getEntregas() {
        return entregas;
    }

    public void setEntregas(List<Entrega> entregas) {
        this.entregas = entregas;
    }

    public Avaliacao getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Avaliacao avaliacao) {
        this.avaliacao = avaliacao;
        if (avaliacao != null) {
            avaliacao.setPedido(this);
        }
    }

    public void addItem(ItemPedido item) {
        itens.add(item);
        item.setPedido(this);
    }

    public void removeItem(ItemPedido item) {
        itens.remove(item);
        item.setPedido(null);
    }

    @Override
    public String toString() {
        return "Pedido #" + id + (cliente != null ? (" - " + cliente.getNome()) : "");
    }
}
