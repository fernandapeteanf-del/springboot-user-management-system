package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Atendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {
    List<Atendimento> findByClienteId(Long clienteId);
    List<Atendimento> findByFoodtechId(Long foodtechId);
}
