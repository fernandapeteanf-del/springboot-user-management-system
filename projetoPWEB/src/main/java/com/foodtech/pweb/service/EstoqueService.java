package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Estoque;
import com.foodtech.pweb.repository.EstoqueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EstoqueService {

    private final EstoqueRepository estoqueRepository;

    public EstoqueService(EstoqueRepository estoqueRepository) {
        this.estoqueRepository = estoqueRepository;
    }

    @Transactional(readOnly = true)
    public List<Estoque> listarTodos() {
        return estoqueRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Estoque> buscarPorId(Long id) {
        return estoqueRepository.findById(id);
    }

    public Estoque salvar(Estoque estoque) {
        estoque.setDataAtualizacao(LocalDateTime.now());
        if (estoque.getQuantidadeDisponivel() != null) {
            if (estoque.getQuantidadeDisponivel() <= 0) {
                estoque.setSituacao("Indisponível");
            } else if (estoque.getQuantidadeDisponivel() <= 10) {
                estoque.setSituacao("Baixo Estoque");
            } else {
                estoque.setSituacao("Disponível");
            }
        }
        return estoqueRepository.save(estoque);
    }

    public void excluir(Long id) {
        estoqueRepository.deleteById(id);
    }
}
