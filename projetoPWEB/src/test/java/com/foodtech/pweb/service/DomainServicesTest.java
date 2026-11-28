package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.CupomDesconto;
import com.foodtech.pweb.entity.Pedido;
import com.foodtech.pweb.repository.CupomDescontoRepository;
import com.foodtech.pweb.repository.PedidoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários — Serviços de Domínio (Pedido e Cupom)")
class DomainServicesTest {

    @Mock
    private CupomDescontoRepository cupomRepository;

    @Mock
    private PedidoRepository pedidoRepository;

    @InjectMocks
    private CupomDescontoService cupomService;

    @InjectMocks
    private PedidoService pedidoService;

    @Test
    @DisplayName("Deve normalizar código do cupom para maiúsculas ao salvar")
    void deveNormalizarCodigoCupom() {
        CupomDesconto cupom = new CupomDesconto();
        cupom.setCodigo("  promo25  ");
        cupom.setPercentualDesconto(new BigDecimal("25.00"));

        when(cupomRepository.findByCodigo("PROMO25")).thenReturn(Optional.empty());
        when(cupomRepository.save(any(CupomDesconto.class))).thenAnswer(inv -> inv.getArgument(0));

        CupomDesconto salvo = cupomService.salvar(cupom);

        assertEquals("PROMO25", salvo.getCodigo());
        verify(cupomRepository).save(cupom);
    }

    @Test
    @DisplayName("Deve impedir cadastro de cupom com código duplicado")
    void deveRejeitarCupomDuplicado() {
        CupomDesconto existente = new CupomDesconto();
        existente.setId(1L);
        existente.setCodigo("FOOD10");

        CupomDesconto novo = new CupomDesconto();
        novo.setCodigo("food10");
        novo.setPercentualDesconto(new BigDecimal("10.00"));

        when(cupomRepository.findByCodigo("FOOD10")).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class, () -> cupomService.salvar(novo));
        verify(cupomRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve calcular desconto por cupom e criar histórico inicial ao salvar novo pedido")
    void deveAplicarDescontoECriarHistoricoInicialNoPedido() {
        CupomDesconto cupom = new CupomDesconto();
        cupom.setCodigo("DESC20");
        cupom.setPercentualDesconto(new BigDecimal("20"));

        Pedido pedido = new Pedido();
        pedido.setTotal(new BigDecimal("100.00"));
        pedido.setCupom(cupom);

        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(inv -> {
            Pedido p = inv.getArgument(0);
            if (p.getId() == null) {
                p.setId(10L);
            }
            return p;
        });

        Pedido salvo = pedidoService.salvar(pedido);

        assertEquals("Pendente", salvo.getStatusPedido());
        assertEquals(0, new BigDecimal("20.00").compareTo(salvo.getDesconto()));
        assertFalse(salvo.getHistorico().isEmpty());
        assertEquals("Criação do pedido", salvo.getHistorico().get(0).getMotivo());
    }

    @Test
    @DisplayName("Deve atualizar status do pedido e registrar transição no histórico")
    void deveAtualizarStatusPedidoERegistrarHistorico() {
        Pedido pedido = new Pedido();
        pedido.setId(5L);
        pedido.setStatusPedido("Pendente");

        when(pedidoRepository.findById(5L)).thenReturn(Optional.of(pedido));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(inv -> inv.getArgument(0));

        pedidoService.atualizarStatus(5L, "Em Preparo", "Aceito pela cozinha", "Admin");

        assertEquals("Em Preparo", pedido.getStatusPedido());
        assertEquals(1, pedido.getHistorico().size());
        assertEquals("Pendente", pedido.getHistorico().get(0).getStatusAnterior());
        assertEquals("Em Preparo", pedido.getHistorico().get(0).getStatusNovo());
    }
}
