package com.sistema.vendas.controller;

import com.sistema.vendas.dto.VendaRequest;
import com.sistema.vendas.model.Cliente;
import com.sistema.vendas.service.ClienteService;
import com.sistema.vendas.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para processamento de vendas.
 */
@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendaService vendaService;

    @Autowired
    private ClienteService clienteService;

    @PostMapping("/checkout")
    public ResponseEntity<String> realizarCheckout(@RequestBody VendaRequest request) {
        try {
            Cliente cliente = clienteService.buscarPorId(request.getClienteId());
            String resultado = vendaService.realizarVenda(cliente, request.getItens(), request.getTipoPagamento());
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao processar venda: " + e.getMessage());
        }
    }
}
