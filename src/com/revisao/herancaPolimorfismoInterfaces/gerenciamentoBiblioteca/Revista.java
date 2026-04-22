package com.revisao.herancaPolimorfismoInterfaces.gerenciamentoBiblioteca;

public class Revista extends Midia {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    void exibirFicha(){
        System.out.println("Codigo: " +gerarCodigo()+ "| Revista: " +getTitulo()+ "| Edição: " +edicao);
    }
}
