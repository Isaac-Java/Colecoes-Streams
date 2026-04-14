package com.revisao.encapsulamento.saldoBancario;

public class Principal {
    public static void main(String[] args) {
        Conta conta = new Conta("Ana");
        conta.depositar(1000);
        conta.sacar(900);
        conta.exibirSaldo();

    }
}
