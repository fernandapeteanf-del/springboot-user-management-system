package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntregaRepository extends JpaRepository<Entrega, Long> {
    List<Entrega> findByPedidoId(Long pedidoId);
    List<Entrega> findByEmpresaId(Long empresaId);
}
