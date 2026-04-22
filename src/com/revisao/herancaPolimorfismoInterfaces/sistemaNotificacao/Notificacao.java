package com.revisao.herancaPolimorfismoInterfaces.sistemaNotificacao;

public class Notificacao {
    private String destinatario;
    private String mensagem;

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensagem() {
        return mensagem;
    }

    public Notificacao(String destinatario, String mensagem){
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    void enviar(){
    }

}
