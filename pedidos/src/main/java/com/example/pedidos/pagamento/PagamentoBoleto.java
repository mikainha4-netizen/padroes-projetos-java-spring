package com.example.pedidos.pagamento;
import org.springframework.stereotype.Component;

@Component("boleto")
public class PagamentoBoleto implements EstrategiaPagamento {

    public double calcularValorFinal(double valorOriginal) {
        return valorOriginal;
    }
    public String getNomeMetodo() {
        return "Boleto";
    }
}
