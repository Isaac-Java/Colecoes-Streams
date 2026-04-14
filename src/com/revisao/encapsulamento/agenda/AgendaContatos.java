package com.revisao.encapsulamento.agenda;

public class AgendaContatos {

    private String nome;
    private String telefone;

    public AgendaContatos(String nome,String telefone){
        this.nome = nome;
        this.telefone = telefone;
    }

    void exibirAgenda(){
        System.out.printf("%s - %s\n",nome,telefone);
    }

}
