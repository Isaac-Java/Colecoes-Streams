package com.revisao.encapsulamento.sistemaDePontos;

public class Aluno {
    private String nome;
    private int nivel;
    private int pontos;

    public Aluno(String nome){
        this.nome = nome;
    }

    private void atualizarNivel(){
        this.nivel = (pontos/100) +1;
    }

    void ganharPontos(int quantidade){
        this.pontos += quantidade;
        atualizarNivel();
    }

    void exibirStatus(){
        System.out.printf("\nNome: %s\nPontos: %d\nNível: %d",nome,pontos,nivel);
    }


}
