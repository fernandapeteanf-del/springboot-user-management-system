package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.HistoricoStatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoricoStatusPedidoRepository extends JpaRepository<HistoricoStatusPedido, Long> {
    List<HistoricoStatusPedido> findByPedidoIdOrderByDataAlteracaoDesc(Long pedidoId);
}
