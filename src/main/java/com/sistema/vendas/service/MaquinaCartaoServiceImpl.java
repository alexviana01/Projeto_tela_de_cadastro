package com.sistema.vendas.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Random;
import java.util.UUID;

/**
 * Simulação de integração com uma máquina de cartão física.
 */
@Service
public class MaquinaCartaoServiceImpl implements GatewayPagamento {

    @Override
    public String processarPagamento(BigDecimal valorTotal, String tipoPagamento) {
        try {
            System.out.println("Processando pagamento de R$ " + valorTotal + " via " + tipoPagamento + "...");

            // Simula o delay da comunicação com a máquina de cartão
            Thread.sleep(3000);

            // Simulação de resultado aleatório
            int randomValue = new Random().nextInt(10);

            if (randomValue < 7) {
                return "APROVADO";
            } else if (randomValue < 9) {
                return "RECUSADO";
            } else {
                return "FALHA_COMUNICACAO";
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "FALHA_INTERNA";
        } catch (Exception e) {
            return "ERRO: " + e.getMessage();
        }
    }

    @Override
    public String verificarStatusTransacao(String idTransacao) {
        // Mock de verificação de status
        return "APROVADO";
    }
}
