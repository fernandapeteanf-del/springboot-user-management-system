package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Atendimento;
import com.foodtech.pweb.repository.AtendimentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;

    public AtendimentoService(AtendimentoRepository atendimentoRepository) {
        this.atendimentoRepository = atendimentoRepository;
    }

    @Transactional(readOnly = true)
    public List<Atendimento> listarTodos() {
        return atendimentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Atendimento> buscarPorId(Long id) {
        return atendimentoRepository.findById(id);
    }

    public Atendimento salvar(Atendimento atendimento) {
        if (atendimento.getDataAtendimento() == null) {
            atendimento.setDataAtendimento(LocalDate.now());
        }
        atendimento.atualizarCategoriaNps();
        return atendimentoRepository.save(atendimento);
    }

    public void excluir(Long id) {
        atendimentoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return atendimentoRepository.count();
    }
}
