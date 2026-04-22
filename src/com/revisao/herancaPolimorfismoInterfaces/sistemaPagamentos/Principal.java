package com.revisao.herancaPolimorfismoInterfaces.sistemaPagamentos;

public class Principal {
    public static void main(String[] args) {
        Pagamento credito = new Credito(250);
        Pagamento boletoBancario = new BoletoBancario(500);
        Pagamento pix = new Pix(77);

        credito.confirmarPagamento();
        boletoBancario.confirmarPagamento();
        pix.confirmarPagamento();

    }
}
