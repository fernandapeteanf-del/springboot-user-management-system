package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.HistoricoStatusPedido;
import com.foodtech.pweb.repository.HistoricoStatusPedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HistoricoStatusPedidoService {

    private final HistoricoStatusPedidoRepository repository;

    public HistoricoStatusPedidoService(HistoricoStatusPedidoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<HistoricoStatusPedido> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<HistoricoStatusPedido> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public HistoricoStatusPedido salvar(HistoricoStatusPedido historico) {
        if (historico.getDataAlteracao() == null) {
            historico.setDataAlteracao(LocalDateTime.now());
        }
        return repository.save(historico);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
