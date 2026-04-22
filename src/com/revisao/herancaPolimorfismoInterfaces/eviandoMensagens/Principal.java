package com.revisao.herancaPolimorfismoInterfaces.eviandoMensagens;

public class Principal {
    public static void main(String[] args) {
        Notificacao notificacao = new Notificacao();
        notificacao.enviarMensagem("Óla");
        notificacao.enviarMensagem("João","Bom dia");
        notificacao.enviarMensagem("Maria","Atenção!",2);
    }
}
