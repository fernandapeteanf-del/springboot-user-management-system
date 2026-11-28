package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Foodtech;
import com.foodtech.pweb.repository.FoodtechRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FoodtechService {

    private final FoodtechRepository foodtechRepository;

    public FoodtechService(FoodtechRepository foodtechRepository) {
        this.foodtechRepository = foodtechRepository;
    }

    @Transactional(readOnly = true)
    public List<Foodtech> listarTodos() {
        return foodtechRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Foodtech> buscarPorId(Long id) {
        return foodtechRepository.findById(id);
    }

    public Foodtech salvar(Foodtech foodtech) {
        return foodtechRepository.save(foodtech);
    }

    public void excluir(Long id) {
        foodtechRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return foodtechRepository.count();
    }
}
