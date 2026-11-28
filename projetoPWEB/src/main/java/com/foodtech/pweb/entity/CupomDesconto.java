package com.foodtech.pweb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Periférica: Cupom de Desconto.
 * Permite a aplicação de promoções e descontos em pedidos gerenciados pela Foodtech,
 * alinhando-se à regra de negócio do Pedido.desconto do domínio.
 */
@Entity
@Table(name = "cupons_desconto")
public class CupomDesconto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O código do cupom é obrigatório.")
    @Size(min = 3, max = 30, message = "O código do cupom deve ter entre 3 e 30 caracteres.")
    @Column(nullable = false, unique = true, length = 30)
    private String codigo;

    @Size(max = 200, message = "A descrição deve ter no máximo 200 caracteres.")
    @Column(length = 200)
    private String descricao;

    @NotNull(message = "Informe o percentual de desconto.")
    @DecimalMin(value = "0.01", message = "O percentual deve ser maior que zero.")
    @DecimalMax(value = "100.00", message = "O percentual não pode exceder 100%.")
    @Column(name = "percentual_desconto", precision = 5, scale = 2)
    private BigDecimal percentualDesconto;

    @DecimalMin(value = "0.00", message = "O valor mínimo não pode ser negativo.")
    @Column(name = "valor_minimo_pedido", precision = 10, scale = 2)
    private BigDecimal valorMinimoPedido;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "data_validade")
    private LocalDate dataValidade;

    @Column(nullable = false)
    private Boolean ativo = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "foodtech_id")
    private Foodtech foodtech;

    @OneToMany(mappedBy = "cupom")
    private List<Pedido> pedidos = new ArrayList<>();

    public CupomDesconto() {}

    public CupomDesconto(Long id, String codigo, String descricao, BigDecimal percentualDesconto,
                         BigDecimal valorMinimoPedido, LocalDate dataValidade, Boolean ativo, Foodtech foodtech) {
        this.id = id;
        this.codigo = codigo;
        this.descricao = descricao;
        this.percentualDesconto = percentualDesconto;
        this.valorMinimoPedido = valorMinimoPedido;
        this.dataValidade = dataValidade;
        this.ativo = ativo;
        this.foodtech = foodtech;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPercentualDesconto() {
        return percentualDesconto;
    }

    public void setPercentualDesconto(BigDecimal percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    public BigDecimal getValorMinimoPedido() {
        return valorMinimoPedido;
    }

    public void setValorMinimoPedido(BigDecimal valorMinimoPedido) {
        this.valorMinimoPedido = valorMinimoPedido;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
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

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return codigo != null ? (codigo + " (" + percentualDesconto + "%)") : ("Cupom #" + id);
    }
}
