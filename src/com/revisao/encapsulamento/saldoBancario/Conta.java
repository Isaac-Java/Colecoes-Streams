package com.revisao.encapsulamento.saldoBancario;

public class Conta {
    private String titular;
    private double saldoInicial;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public Conta(String titular){
        this.titular = titular;
    }


    void depositar(double valor){
        if (valor > 0){
            System.out.println("Saldo atualizado!");
            saldoInicial += valor;
        } else {
            System.out.println("Por favor digite um valor maior que 0.");
        }
    }

    void sacar(double valorSaque){
        if (valorSaque > saldoInicial){
            System.out.println("Saldo insuficiente.");
        } else if (valorSaque < 0) {
            System.out.println("Por favor digite um valor maior que 0.");
        } else {
            System.out.println("Saque realizado com sucuesso");
            saldoInicial -= valorSaque;
        }
    }

    void exibirSaldo(){
        System.out.printf("Saldo Atual de %s: R$%.2f",titular,saldoInicial);
    }

}
