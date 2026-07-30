package com.example.pedidos.pagamento;
import org.springframework.stereotype.Component;

@Component("cartao")
public class PagamentoCartao implements EstrategiaPagamento {

    @Override
    public double calcularValorFinal(double valorOriginal) {
        return valorOriginal * 1.02;
    }
    public String getNomeMetodo() {
        return "Cartão de Crédito";
    }
}
