package com.sistema.vendas.controller;

import com.sistema.vendas.model.Cliente;
import com.sistema.vendas.model.Produto;
import com.sistema.vendas.model.Venda;
import com.sistema.vendas.service.ClienteService;
import com.sistema.vendas.service.ProdutoService;
import com.sistema.vendas.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

/**
 * Controlador responsável por gerenciar a navegação das telas e o Dashboard do StoreManager Pro.
 */
@Controller
public class ViewController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private VendaService vendaService;

    @GetMapping("/")
    public String index(Model model) {
        // Usa contadores otimizados do banco de dados em vez de carregar listas inteiras
        model.addAttribute("totalClientes", clienteService.contarTotalClientes());
        model.addAttribute("totalProdutos", produtoService.contarTotalProdutos());
        model.addAttribute("totalVendas", vendaService.contarTotalVendas());

        // Busca apenas o necessário para o Dashboard
        model.addAttribute("produtosBaixoEstoque", produtoService.buscarProdutosComEstoqueBaixo(5));
        model.addAttribute("ultimasVendas", vendaService.buscarVendasRecentes(5));

        return "index";
    }

    @GetMapping("/clientes")
    public String clientes(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        return "clientes";
    }

    @GetMapping("/produtos")
    public String produtos(Model model) {
        model.addAttribute("produtos", produtoService.listarTodos());
        return "produtos";
    }

    @GetMapping("/vendas")
    public String vendas(Model model) {
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("produtos", produtoService.listarTodos());
        model.addAttribute("historicoVendas", vendaService.listarTodas());
        return "vendas";
    }
}
