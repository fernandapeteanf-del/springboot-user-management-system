package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.OperacaoLogistica;
import com.foodtech.pweb.repository.OperacaoLogisticaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OperacaoLogisticaService {

    private final OperacaoLogisticaRepository repository;

    public OperacaoLogisticaService(OperacaoLogisticaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<OperacaoLogistica> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<OperacaoLogistica> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public OperacaoLogistica salvar(OperacaoLogistica operacao) {
        if (operacao.getDataOperacao() == null) {
            operacao.setDataOperacao(LocalDate.now());
        }
        return repository.save(operacao);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
