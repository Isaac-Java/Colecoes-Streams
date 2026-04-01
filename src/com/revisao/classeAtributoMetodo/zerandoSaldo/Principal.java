package com.revisao.classeAtributoMetodo.zerandoSaldo;

public class Principal {
    public static void main(String[] args) {

        Conta saldo1 = new Conta();
        saldo1.saldo = 1899;
        saldo1.exibirSaldo();
        saldo1.zerarSaldo();
        saldo1.exibirSaldo();

    }
}
