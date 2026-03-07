package com.sistema.vendas.service;

import com.sistema.vendas.exception.ResourceNotFoundException;
import com.sistema.vendas.model.Produto;
import com.sistema.vendas.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Serviço para gerenciamento de Produtos.
 */
@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com ID: " + id));
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public void excluir(Long id) {
        Produto produto = buscarPorId(id);
        repository.delete(produto);
    }

    public long contarTotalProdutos() {
        return repository.count();
    }

    public List<Produto> buscarProdutosComEstoqueBaixo(int limite) {
        return repository.findAll().stream()
                .filter(p -> p.getEstoque() != null && p.getEstoque() < limite)
                .collect(java.util.stream.Collectors.toList());
    }
}
