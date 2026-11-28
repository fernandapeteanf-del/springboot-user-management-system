package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.ItemPedido;
import com.foodtech.pweb.entity.Pedido;
import com.foodtech.pweb.repository.ItemPedidoRepository;
import com.foodtech.pweb.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;

    public ItemPedidoService(ItemPedidoRepository itemPedidoRepository, PedidoRepository pedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional(readOnly = true)
    public List<ItemPedido> listarTodos() {
        return itemPedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<ItemPedido> buscarPorId(Long id) {
        return itemPedidoRepository.findById(id);
    }

    public ItemPedido salvar(ItemPedido itemPedido) {
        if (itemPedido.getProduto() != null && (itemPedido.getValor() == null || itemPedido.getValor().compareTo(BigDecimal.ZERO) == 0)) {
            itemPedido.setValor(itemPedido.getProduto().getPrecoProduto());
        }
        itemPedido.recalcularSubTotal();
        ItemPedido salvo = itemPedidoRepository.save(itemPedido);

        // Atualizar total do pedido
        if (salvo.getPedido() != null) {
            Pedido pedido = pedidoRepository.findById(salvo.getPedido().getId()).orElse(null);
            if (pedido != null) {
                BigDecimal soma = BigDecimal.ZERO;
                for (ItemPedido item : pedido.getItens()) {
                    if (item.getSubTotal() != null) {
                        soma = soma.add(item.getSubTotal());
                    }
                }
                BigDecimal taxa = pedido.getTaxaEntrega() != null ? pedido.getTaxaEntrega() : BigDecimal.ZERO;
                BigDecimal desc = pedido.getDesconto() != null ? pedido.getDesconto() : BigDecimal.ZERO;
                pedido.setTotal(soma.add(taxa).subtract(desc));
                pedidoRepository.save(pedido);
            }
        }

        return salvo;
    }

    public void excluir(Long id) {
        itemPedidoRepository.deleteById(id);
    }
}
