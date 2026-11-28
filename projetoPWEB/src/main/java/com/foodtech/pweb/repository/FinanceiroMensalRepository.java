package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.FinanceiroMensal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FinanceiroMensalRepository extends JpaRepository<FinanceiroMensal, Long> {
    List<FinanceiroMensal> findByFoodtechId(Long foodtechId);
}
