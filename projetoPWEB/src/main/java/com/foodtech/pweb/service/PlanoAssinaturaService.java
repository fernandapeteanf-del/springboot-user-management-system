package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.PlanoAssinatura;
import com.foodtech.pweb.repository.PlanoAssinaturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlanoAssinaturaService {

    private final PlanoAssinaturaRepository repository;

    public PlanoAssinaturaService(PlanoAssinaturaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<PlanoAssinatura> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<PlanoAssinatura> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public PlanoAssinatura salvar(PlanoAssinatura plano) {
        return repository.save(plano);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
