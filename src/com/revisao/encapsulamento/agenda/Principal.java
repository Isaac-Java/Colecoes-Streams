package com.revisao.encapsulamento.agenda;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<AgendaContatos> lista = new ArrayList<>();
        lista.add(new AgendaContatos("João Silva","(11) 99872-8723"));
        lista.add(new AgendaContatos("Isaac Silva", "(85) 99747-9963"));
        lista.add(new AgendaContatos("Jéssica Oliveira","(19) 98734-2376"));
        lista.forEach(contato -> contato.exibirAgenda());

//        for (AgendaContatos contatos : lista){
//            contatos.exibirAgenda();
//        }

    }
}
