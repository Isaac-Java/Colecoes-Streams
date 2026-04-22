package com.revisao.herancaPolimorfismoInterfaces.gerenciamentoBiblioteca;

public class Ebook extends Midia {
    private String formato;

    public Ebook(String titulo, int anoPublicacao, String formato) {
        super(titulo, anoPublicacao);
        this.formato = formato;
    }

    void exibirFicha(){
        System.out.println("Codigo: " +gerarCodigo()+ "| E-book: " +getTitulo()+ "| Formato: " +formato);
    }

}
