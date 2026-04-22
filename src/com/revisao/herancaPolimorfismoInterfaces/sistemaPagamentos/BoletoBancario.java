package com.revisao.herancaPolimorfismoInterfaces.sistemaPagamentos;

public class BoletoBancario extends Pagamento{

    public BoletoBancario(double valor) {
        super(valor);
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Boleto no valor de R$%.2f confirmado. (Taxa: R$%.2f)\n",getValor(),calcularTaxa());
    }

    @Override
    public double calcularTaxa() {
        return getValor() * 0.01;
    }
}
