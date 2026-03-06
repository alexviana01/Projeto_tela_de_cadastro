package com.sistema.vendas.dto;

import lombok.Data;
import java.util.Map;

/**
 * DTO para representar uma solicitação de venda.
 */
@Data
public class VendaRequest {
    private Long clienteId;
    private Map<Long, Integer> itens; // ID do Produto e Quantidade
    private String tipoPagamento;
}
