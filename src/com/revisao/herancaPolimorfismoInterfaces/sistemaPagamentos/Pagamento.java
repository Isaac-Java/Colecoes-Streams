package com.revisao.herancaPolimorfismoInterfaces.sistemaPagamentos;

public class Pagamento {
    private double valor;

    public double getValor() {
        return valor;
    }

    public Pagamento(double valor){
        this.valor = valor;
    }

    public void confirmarPagamento(){
        System.out.printf("Pagamento de R$%2.f confirmado.\n");
    }

    public double calcularTaxa(){
        return valor * 0.0;
    }

}
