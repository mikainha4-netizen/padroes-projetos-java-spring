package com.example.pedidos.pedido;

import com.example.pedidos.estoque.EstoqueManager;
import com.example.pedidos.pagamento.EstrategiaPagamento;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PedidoFacade {

    private final EstrategiaPagamento estrategiaPix;
    private final EstrategiaPagamento estrategiaCartao;
    private final EstrategiaPagamento estrategiaBoleto;

    public PedidoFacade(@Qualifier("pix") EstrategiaPagamento estrategiaPix,
                        @Qualifier("cartao") EstrategiaPagamento estrategiaCartao,
                        @Qualifier("boleto") EstrategiaPagamento estrategiaBoleto) {
        this.estrategiaPix = estrategiaPix;
        this.estrategiaCartao = estrategiaCartao;
        this.estrategiaBoleto = estrategiaBoleto;
    }
    public String processarPedido(int quantidade, double valorUnitario, String metodoPagamento) {
        EstoqueManager estoque = EstoqueManager.getInstance();

        if (!estoque.temEstoque(quantidade)) {
            return "Pedido não realizado: estoque insuficiente.";
        }
        EstrategiaPagamento estrategia = escolherEstrategia(metodoPagamento);
        double valorTotal = valorUnitario * quantidade;
        double valorFinal = estrategia.calcularValorFinal(valorTotal);

        estoque.baixarEstoque(quantidade);

        return String.format("Pedido confirmado! Método: %s | Valor final: R$ %.2f | Estoque restante: %d",
                estrategia.getNomeMetodo(), valorFinal, estoque.getQuantidadeDisponivel());
    }
    private EstrategiaPagamento escolherEstrategia(String metodo) {
        return switch (metodo.toLowerCase()) {
            case "pix" -> estrategiaPix;
            case "cartao" -> estrategiaCartao;
            case "boleto" -> estrategiaBoleto;
            default -> throw new IllegalArgumentException("Método de pagamento inválido: " + metodo);
        };
      }
    }


