package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.OperacaoLogistica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperacaoLogisticaRepository extends JpaRepository<OperacaoLogistica, Long> {
    List<OperacaoLogistica> findByFoodtechId(Long foodtechId);
}
