package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Assinatura;
import com.foodtech.pweb.repository.AssinaturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AssinaturaService {

    private final AssinaturaRepository repository;

    public AssinaturaService(AssinaturaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Assinatura> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Assinatura> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Assinatura salvar(Assinatura assinatura) {
        if (assinatura.getDataAssinatura() == null) {
            assinatura.setDataAssinatura(LocalDate.now());
        }
        if (assinatura.getValorAssinatura() == null && assinatura.getPlanoAssinatura() != null) {
            assinatura.setValorAssinatura(assinatura.getPlanoAssinatura().getValorBase());
        }
        return repository.save(assinatura);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return repository.count();
    }
}
