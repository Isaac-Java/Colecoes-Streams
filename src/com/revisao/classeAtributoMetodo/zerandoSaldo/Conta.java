package com.revisao.classeAtributoMetodo.zerandoSaldo;

public class Conta {

    double saldo;

    public void exibirSaldo(){
        System.out.printf("Saldo atual: R$%.2f%n",saldo);
    }

    public double zerarSaldo(){
        return saldo = 0;
    }



}
