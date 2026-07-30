package com.example.pedidos.pagamento;
import org.springframework.stereotype.Component;

@Component("pix")
public class PagamentoPix implements EstrategiaPagamento {

    public double calcularValorFinal(double valorOriginal) {
        return valorOriginal * 0.95;
    }
    public String getNomeMetodo() {
        return "PIX";
    }
}
