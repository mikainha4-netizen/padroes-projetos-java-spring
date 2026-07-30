package com.example.pedidos.estoque;

public class EstoqueManager {
    private static EstoqueManager instancia;
    private int quantidadeDisponivel = 50;

    private EstoqueManager() {}
    public static EstoqueManager getInstance() {
        if (instancia == null) {
            instancia = new EstoqueManager();
        }
        return instancia;
    }
    public boolean temEstoque(int quantidade) {
        return quantidadeDisponivel >= quantidade;
    }
    public void baixarEstoque(int quantidade) {
        quantidadeDisponivel -= quantidade;
    }
    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }
}
