package com.sistema.vendas.exception;

/**
 * Exceção lançada quando não há estoque suficiente para realizar uma venda.
 */
public class EstoqueInsuficienteException extends RuntimeException {
    public EstoqueInsuficienteException(String message) {
        super(message);
    }
}
