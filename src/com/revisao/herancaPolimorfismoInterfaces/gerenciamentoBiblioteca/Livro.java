package com.revisao.herancaPolimorfismoInterfaces.gerenciamentoBiblioteca;

public class Livro extends Midia{
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    void exibirFicha(){
        System.out.println("Codigo: " +gerarCodigo()+ "| Livro: " +getTitulo()+ "| Autor: " +autor);
    }

}
