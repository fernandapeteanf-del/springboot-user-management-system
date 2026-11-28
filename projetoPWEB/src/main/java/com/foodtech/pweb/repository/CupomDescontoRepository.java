package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.CupomDesconto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CupomDescontoRepository extends JpaRepository<CupomDesconto, Long> {
    Optional<CupomDesconto> findByCodigo(String codigo);
    List<CupomDesconto> findByFoodtechId(Long foodtechId);
    List<CupomDesconto> findByAtivoTrue();
}
