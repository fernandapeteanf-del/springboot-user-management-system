package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Reembolso;
import com.foodtech.pweb.repository.ReembolsoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReembolsoService {

    private final ReembolsoRepository reembolsoRepository;

    public ReembolsoService(ReembolsoRepository reembolsoRepository) {
        this.reembolsoRepository = reembolsoRepository;
    }

    @Transactional(readOnly = true)
    public List<Reembolso> listarTodos() {
        return reembolsoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Reembolso> buscarPorId(Long id) {
        return reembolsoRepository.findById(id);
    }

    public Reembolso salvar(Reembolso reembolso) {
        if (reembolso.getDataSolicitacao() == null) {
            reembolso.setDataSolicitacao(LocalDateTime.now());
        }
        if ("Concluído".equalsIgnoreCase(reembolso.getStatusReembolso()) && reembolso.getDataConclusao() == null) {
            reembolso.setDataConclusao(LocalDateTime.now());
        }
        return reembolsoRepository.save(reembolso);
    }

    public void excluir(Long id) {
        reembolsoRepository.deleteById(id);
    }
}
