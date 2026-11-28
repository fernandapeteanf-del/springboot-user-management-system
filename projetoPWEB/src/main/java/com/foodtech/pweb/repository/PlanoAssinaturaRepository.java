package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.PlanoAssinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanoAssinaturaRepository extends JpaRepository<PlanoAssinatura, Long> {
    List<PlanoAssinatura> findByFoodtechId(Long foodtechId);
    List<PlanoAssinatura> findByAtivoTrue();
}
