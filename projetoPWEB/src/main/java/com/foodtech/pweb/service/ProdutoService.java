package com.foodtech.pweb.service;

import com.foodtech.pweb.entity.Estoque;
import com.foodtech.pweb.entity.Produto;
import com.foodtech.pweb.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional(readOnly = true)
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    public Produto salvar(Produto produto) {
        // Se o produto não tiver estoque criado, inicializa um estoque padrão
        if (produto.getEstoque() == null && produto.getId() == null) {
            Estoque estoque = new Estoque();
            estoque.setSituacao("Disponível");
            estoque.setQuantidadeDisponivel(50);
            estoque.setQuantidadeReservada(0);
            estoque.setDataAtualizacao(LocalDateTime.now());
            estoque.setProduto(produto);
            produto.setEstoque(estoque);
        }
        return produtoRepository.save(produto);
    }

    public void excluir(Long id) {
        produtoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long contar() {
        return produtoRepository.count();
    }
}
