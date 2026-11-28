package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.HistoricoStatusPedido;
import com.foodtech.pweb.entity.ItemPedido;
import com.foodtech.pweb.entity.Pedido;
import com.foodtech.pweb.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido salvar(Pedido pedido) {
        if (pedido.getData() == null) {
            pedido.setData(LocalDateTime.now());
        }
        if (pedido.getStatusPedido() == null || pedido.getStatusPedido().isBlank()) {
            pedido.setStatusPedido("Pendente");
        }
        if (pedido.getTaxaEntrega() == null) {
            pedido.setTaxaEntrega(BigDecimal.ZERO);
        }
        if (pedido.getDesconto() == null) {
            pedido.setDesconto(BigDecimal.ZERO);
        }

        // Aplicação automática de desconto pelo cupom se associado
        if (pedido.getCupom() != null && pedido.getCupom().getPercentualDesconto() != null && pedido.getTotal() != null) {
            BigDecimal perc = pedido.getCupom().getPercentualDesconto().divide(BigDecimal.valueOf(100));
            pedido.setDesconto(pedido.getTotal().multiply(perc));
        }

        // Recalcular total se houver itens
        if (pedido.getItens() != null && !pedido.getItens().isEmpty()) {
            BigDecimal somaItens = BigDecimal.ZERO;
            for (ItemPedido item : pedido.getItens()) {
                if (item.getSubTotal() != null) {
                    somaItens = somaItens.add(item.getSubTotal());
                }
            }
            pedido.setTotal(somaItens.add(pedido.getTaxaEntrega()).subtract(pedido.getDesconto()));
        }

        // Se for novo pedido, cria primeiro evento de histórico
        boolean isNovo = pedido.getId() == null;
        Pedido salvo = pedidoRepository.save(pedido);

        if (isNovo) {
            HistoricoStatusPedido historico = new HistoricoStatusPedido();
            historico.setPedido(salvo);
            historico.setStatusAnterior("Nenhum");
            historico.setStatusNovo(salvo.getStatusPedido());
            historico.setDataAlteracao(LocalDateTime.now());
            historico.setMotivo("Criação do pedido");
            historico.setResponsavel("Sistema");
            salvo.getHistorico().add(historico);
            salvo = pedidoRepository.save(salvo);
        }

        return salvo;
    }

    public void atualizarStatus(Long id, String novoStatus, String motivo, String responsavel) {
        buscarPorId(id).ifPresent(p -> {
            String anterior = p.getStatusPedido();
            p.setStatusPedido(novoStatus);

            HistoricoStatusPedido hist = new HistoricoStatusPedido();
            hist.setPedido(p);
            hist.setStatusAnterior(anterior);
            hist.setStatusNovo(novoStatus);
            hist.setDataAlteracao(LocalDateTime.now());
            hist.setMotivo(motivo != null ? motivo : "Alteração de status");
            hist.setResponsavel(responsavel != null ? responsavel : "Operador");

            p.getHistorico().add(hist);
            pedidoRepository.save(p);
        });
    }

    public void excluir(Long id) {
        pedidoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return pedidoRepository.count();
    }
}
