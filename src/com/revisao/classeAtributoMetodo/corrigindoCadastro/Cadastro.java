package com.revisao.classeAtributoMetodo.corrigindoCadastro;

public class Cadastro {
    String nome;
    String cargo;
    int nivelDeAcesso;

    void atualizacaDados(String novoCargo, int novoNivel){
        System.out.println("---Antes da atulização---");
        System.out.printf("Nome: %s \nCargo: %s \nNível de acesso: %d\n",nome,cargo,nivelDeAcesso);

        cargo = novoCargo;
        nivelDeAcesso = novoNivel;

        System.out.println("\n---Após a atualização---");
        System.out.printf("Nome: %s \nCargo: %s \nNível de acesso: %d",nome,cargo,nivelDeAcesso);

    }

}
