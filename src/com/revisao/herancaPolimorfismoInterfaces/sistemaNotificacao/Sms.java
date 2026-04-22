package com.revisao.herancaPolimorfismoInterfaces.sistemaNotificacao;

public class Sms extends Notificacao{

    public Sms(String destinatario, String mensagem) {
        super(destinatario, mensagem);
    }

    @Override
    void enviar() {
        System.out.println("Enviando SMS para: " +getDestinatario()+
                "\nMensagem: "+getMensagem()+"\n");
    }
}
