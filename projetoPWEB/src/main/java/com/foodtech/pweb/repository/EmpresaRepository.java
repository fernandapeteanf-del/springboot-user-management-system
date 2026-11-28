package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    List<Empresa> findByNomeContainingIgnoreCase(String nome);
}
