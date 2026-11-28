package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.CupomDesconto;
import com.foodtech.pweb.repository.CupomDescontoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CupomDescontoService {

    private final CupomDescontoRepository repository;

    public CupomDescontoService(CupomDescontoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CupomDesconto> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<CupomDesconto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<CupomDesconto> buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public List<CupomDesconto> listarAtivos() {
        return repository.findByAtivoTrue();
    }

    public CupomDesconto salvar(CupomDesconto cupom) {
        if (cupom.getCodigo() != null) {
            String codigoNormalizado = cupom.getCodigo().toUpperCase().trim();
            cupom.setCodigo(codigoNormalizado);
            repository.findByCodigo(codigoNormalizado)
                    .filter(existente -> cupom.getId() == null || !existente.getId().equals(cupom.getId()))
                    .ifPresent(existente -> {
                        throw new IllegalArgumentException("Já existe um cupom cadastrado com o código '" + codigoNormalizado + "'.");
                    });
        }
        return repository.save(cupom);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
