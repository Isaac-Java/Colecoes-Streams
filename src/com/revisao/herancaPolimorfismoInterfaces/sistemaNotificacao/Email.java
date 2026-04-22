package com.revisao.herancaPolimorfismoInterfaces.sistemaNotificacao;

public class Email extends Notificacao{
    private String assunto;

    public Email(String destinatario, String mensagem, String assunto) {
        super(destinatario, mensagem);
        this.assunto = assunto;
    }

    @Override
    void enviar() {
        System.out.println("Eviando email para: " +getDestinatario()+"@gmail.com" +
                "\nAssunto: " +assunto+
                "\nCorpo: "+getMensagem()+"\n");
    }
}
