package com.sistema.vendas.service;

import java.math.BigDecimal;

/**
 * Interface para integração com hardware ou gateways de pagamento.
 */
public interface GatewayPagamento {

    /**
     * Processa o pagamento de um determinado valor.
     * @param valorTotal O valor a ser cobrado.
     * @param tipoPagamento O tipo de pagamento (ex: CRÉDITO, DÉBITO).
     * @return O status da transação.
     */
    String processarPagamento(BigDecimal valorTotal, String tipoPagamento);

    /**
     * Verifica o status de uma transação já iniciada.
     * @param idTransacao O identificador da transação.
     * @return O status atual da transação.
     */
    String verificarStatusTransacao(String idTransacao);
}
