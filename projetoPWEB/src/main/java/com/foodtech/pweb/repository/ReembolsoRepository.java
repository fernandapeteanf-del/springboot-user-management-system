package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Reembolso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReembolsoRepository extends JpaRepository<Reembolso, Long> {
    List<Reembolso> findByPagamentoId(Long pagamentoId);
}
