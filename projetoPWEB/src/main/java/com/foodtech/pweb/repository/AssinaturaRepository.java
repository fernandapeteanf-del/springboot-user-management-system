package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssinaturaRepository extends JpaRepository<Assinatura, Long> {
    List<Assinatura> findByClienteId(Long clienteId);
    List<Assinatura> findByFoodtechId(Long foodtechId);
}
