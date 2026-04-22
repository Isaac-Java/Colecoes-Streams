package com.revisao.herancaPolimorfismoInterfaces.sistemaNotificacao;

public class Push extends Notificacao{
    private String titulo;

    public Push(String destinatario, String mensagem,String titulo) {
        super(destinatario, mensagem);
        this.titulo = titulo;
    }

    @Override
    void enviar() {
        System.out.println("Enviando Push para: " +getDestinatario()+
                "\nTítulo: " +titulo+
                "\nMensagem: " +getMensagem()+"\n");
    }
}
