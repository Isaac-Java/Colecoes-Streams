package com.revisao.encapsulamento.avaliandoFilmes;

public class Principal {
    public static void main(String[] args) {
        Filmes filme = new Filmes("Matrix");
        filme.adicionarAvaliacao(6);
        filme.adicionarAvaliacao(7);
        filme.adicionarAvaliacao(8);
        filme.adicionarAvaliacao(9);
        System.out.printf("Média de avaliações para %s: %.2f",filme.getTitulo(),filme.mediaAvaliacao());

    }
}
