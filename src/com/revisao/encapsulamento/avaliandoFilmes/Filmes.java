package com.revisao.encapsulamento.avaliandoFilmes;

public class Filmes {
    private String titulo;
    private int totalAvaliacao;
    private int somaAvaliacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Filmes(String titulo){
        this.titulo = titulo;
    }

    public int adicionarAvaliacao(int nota){
        somaAvaliacao += nota;
        return totalAvaliacao++;
    }

    public double mediaAvaliacao(){
        return somaAvaliacao / totalAvaliacao;
    }

}
