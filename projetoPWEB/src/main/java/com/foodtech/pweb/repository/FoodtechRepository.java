package com.foodtech.pweb.repository;

import com.foodtech.pweb.entity.Foodtech;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodtechRepository extends JpaRepository<Foodtech, Long> {
    List<Foodtech> findByNomeContainingIgnoreCase(String nome);
}
