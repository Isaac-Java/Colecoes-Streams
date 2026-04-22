package com.revisao.herancaPolimorfismoInterfaces.sistemaPagamentos;

public class Credito extends Pagamento{


    public Credito(double valor) {
        super(valor);
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Pagamento de R$%.2f confirmado no cartão de crédito. (Taxa: R$%.2f)\n",getValor(),calcularTaxa());
    }

    @Override
    public double calcularTaxa() {
        return getValor() * 0.03;
    }
}
