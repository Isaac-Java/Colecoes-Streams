package com.revisao.herancaPolimorfismoInterfaces.sistemaBancario;

public class OperacaoBancaria implements AcaoBancaria{

    private double valor;

    public double getValor() {
        return valor;
    }

    public OperacaoBancaria(double valor){
        this.valor = valor;
    }


    @Override
    public void executar() {
    }
}
