package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Pagamento;
import com.foodtech.pweb.repository.PagamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    @Transactional(readOnly = true)
    public List<Pagamento> listarTodos() {
        return pagamentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Pagamento> buscarPorId(Long id) {
        return pagamentoRepository.findById(id);
    }

    public Pagamento salvar(Pagamento pagamento) {
        if (pagamento.getDataCriacao() == null) {
            pagamento.setDataCriacao(LocalDateTime.now());
        }
        if ("Aprovado".equalsIgnoreCase(pagamento.getStatusPagamento()) && pagamento.getDataConfirmacao() == null) {
            pagamento.setDataConfirmacao(LocalDateTime.now());
        }
        return pagamentoRepository.save(pagamento);
    }

    public void excluir(Long id) {
        pagamentoRepository.deleteById(id);
    }
}
