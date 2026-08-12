package org.example;

public class Pedido {

    private double valorTotal;

    public void adicionarItem(double valor){
        if (valor < 0) {
            throw new IllegalArgumentException("O valor do item deve ser positivo!");
        }
        this.valorTotal += valor;
    }

}
