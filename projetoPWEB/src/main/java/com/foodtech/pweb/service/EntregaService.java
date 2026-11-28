package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Entrega;
import com.foodtech.pweb.repository.EntregaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EntregaService {

    private final EntregaRepository entregaRepository;

    public EntregaService(EntregaRepository entregaRepository) {
        this.entregaRepository = entregaRepository;
    }

    @Transactional(readOnly = true)
    public List<Entrega> listarTodos() {
        return entregaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Entrega> buscarPorId(Long id) {
        return entregaRepository.findById(id);
    }

    public Entrega salvar(Entrega entrega) {
        return entregaRepository.save(entrega);
    }

    public void excluir(Long id) {
        entregaRepository.deleteById(id);
    }
}
