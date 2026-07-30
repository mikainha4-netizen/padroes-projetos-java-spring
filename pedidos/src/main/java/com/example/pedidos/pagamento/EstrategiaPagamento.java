package com.example.pedidos.pagamento;

public interface EstrategiaPagamento {
    double calcularValorFinal(double valorOriginal);
    String getNomeMetodo();
}
