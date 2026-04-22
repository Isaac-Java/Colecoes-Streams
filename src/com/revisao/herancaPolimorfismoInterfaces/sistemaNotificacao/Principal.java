package com.revisao.herancaPolimorfismoInterfaces.sistemaNotificacao;

public class Principal {
    public static void main(String[] args) {
        Email email1 = new Email("isaacSilva","Aproveite nossos descontos esta semana.",
                "Promoção especial!!");
        Sms sms1 = new Sms("(85) 99747-9963","Sua fatura foi paga com sucesso!");
        Push push1 = new Push("Isac123","Desconto nas cervejas!","Final de semana chegou!!");

        email1.enviar();
        sms1.enviar();
        push1.enviar();

    }
}
