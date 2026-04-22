package com.revisao.herancaPolimorfismoInterfaces.sistemaBancario;

public class Principal {
    public static void main(String[] args) {
        OperacaoBancaria deposito = new Deposito(200);
        OperacaoBancaria saque = new Saque(150);

        deposito.executar();
        saque.executar();

    }
}
