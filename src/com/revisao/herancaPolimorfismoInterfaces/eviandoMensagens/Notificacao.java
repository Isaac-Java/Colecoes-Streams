package com.revisao.herancaPolimorfismoInterfaces.eviandoMensagens;

public class Notificacao {

    void enviarMensagem(String mensagem){
        System.out.printf("Mensagem para todos: %s\n",mensagem);
    }

    void enviarMensagem(String nome,String mensagem){
        System.out.printf("Mensagem para %s: %s\n",nome,mensagem);
    }

    void enviarMensagem(String nome, String mensagem, int repeticao){
        for (int i = 0; i < repeticao; i++) {
            System.out.printf("Mensagem para %s: %s\n",nome,mensagem);
        }
    }

}
