package com.sistema.vendas.service;

import com.sistema.vendas.exception.EstoqueInsuficienteException;
import com.sistema.vendas.model.Cliente;
import com.sistema.vendas.model.Produto;
import com.sistema.vendas.model.Venda;
import com.sistema.vendas.model.VendaItem;
import com.sistema.vendas.repository.ProdutoRepository;
import com.sistema.vendas.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Serviço responsável por processar as vendas e aplicar regras de negócio.
 */
@Service
public class VendaService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private GatewayPagamento gatewayPagamento;

    /**
     * Retorna a lista de todas as vendas realizadas para o histórico.
     */
    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    public long contarTotalVendas() {
        return vendaRepository.count();
    }

    public List<Venda> buscarVendasRecentes(int limit) {
        return vendaRepository.findRecentSales(PageRequest.of(0, limit));
    }

    /**
     * Processa uma venda completa: valida estoque, calcula total, processa pagamento,
     * persiste a venda e deduz estoque.
     */
    @Transactional
    public String realizarVenda(Cliente cliente, Map<Long, Integer> itensPedido, String tipoPagamento) {
        BigDecimal valorTotal = BigDecimal.ZERO;
        List<VendaItem> vendaItens = new ArrayList<>();

        // 1. Validar estoque e Calcular Valor Total
        for (Map.Entry<Long, Integer> entry : itensPedido.entrySet()) {
            Produto produto = produtoRepository.findById(entry.getKey())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado ID: " + entry.getKey()));

            if (produto.getEstoque() < entry.getValue()) {
                throw new EstoqueInsuficienteException("Estoque insuficiente para o produto: " + produto.getNome());
            }

            BigDecimal subtotal = produto.getPreco().multiply(new BigDecimal(entry.getValue()));
            valorTotal = valorTotal.add(subtotal);

            VendaItem item = new VendaItem();
            item.setProduto(produto);
            item.setQuantidade(entry.getValue());
            item.setPrecoUnitario(produto.getPreco());
            vendaItens.add(item);
        }

        // 2. Processar Pagamento (Mock)
        String statusPagamento = gatewayPagamento.processarPagamento(valorTotal, tipoPagamento);

        if (!"APROVADO".equals(statusPagamento)) {
            return "Venda não realizada: " + statusPagamento;
        }

        // 3. Persistir a Venda
        Venda venda = new Venda();
        venda.setCliente(cliente);
        venda.setDataVenda(LocalDateTime.now());
        venda.setValorTotal(valorTotal);
        venda.setItens(vendaItens);

        // Associar cada item à venda
        for (VendaItem item : vendaItens) {
            item.setVenda(venda);
        }

        vendaRepository.save(venda);

        // 4. Deduzir Estoque após confirmação
        for (VendaItem item : vendaItens) {
            Produto produto = item.getProduto();
            produto.setEstoque(produto.getEstoque() - item.getQuantidade());
            produtoRepository.save(produto);
        }

        return "Venda realizada com sucesso para o cliente " + cliente.getNome() + ". ID Venda: " + venda.getId() + ". Total: R$ " + valorTotal;
    }
}
