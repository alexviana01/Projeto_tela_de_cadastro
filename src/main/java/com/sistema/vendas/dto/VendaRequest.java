package com.sistema.vendas.dto;

import java.util.Map;

/**
 * DTO para representar uma solicitação de venda.
 */
public class VendaRequest {
    private Long clienteId;
    private Map<Long, Integer> itens; // ID do Produto e Quantidade
    private String tipoPagamento;

    public VendaRequest() {}

    public VendaRequest(Long clienteId, Map<Long, Integer> itens, String tipoPagamento) {
        this.clienteId = clienteId;
        this.itens = itens;
        this.tipoPagamento = tipoPagamento;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Map<Long, Integer> getItens() {
        return itens;
    }

    public void setItens(Map<Long, Integer> itens) {
        this.itens = itens;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }
}
