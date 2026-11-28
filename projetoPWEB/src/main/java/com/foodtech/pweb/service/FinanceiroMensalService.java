package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.FinanceiroMensal;
import com.foodtech.pweb.repository.FinanceiroMensalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FinanceiroMensalService {

    private final FinanceiroMensalRepository repository;

    public FinanceiroMensalService(FinanceiroMensalRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<FinanceiroMensal> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<FinanceiroMensal> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public FinanceiroMensal salvar(FinanceiroMensal financeiro) {
        if (financeiro.getDataReferencia() == null) {
            financeiro.setDataReferencia(LocalDate.now().withDayOfMonth(1));
        }
        // Recalcular resultado operacional: Receita Total (Pedidos + Assinaturas + B2B) - Custo Operacional
        BigDecimal receitaTotal = BigDecimal.ZERO;
        if (financeiro.getReceitaPedidos() != null) receitaTotal = receitaTotal.add(financeiro.getReceitaPedidos());
        if (financeiro.getReceitaAssinaturas() != null) receitaTotal = receitaTotal.add(financeiro.getReceitaAssinaturas());
        if (financeiro.getReceitaB2b() != null) receitaTotal = receitaTotal.add(financeiro.getReceitaB2b());
        
        BigDecimal custo = financeiro.getCustoOperacional() != null ? financeiro.getCustoOperacional() : BigDecimal.ZERO;
        financeiro.setResultadoOperacional(receitaTotal.subtract(custo));

        return repository.save(financeiro);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
