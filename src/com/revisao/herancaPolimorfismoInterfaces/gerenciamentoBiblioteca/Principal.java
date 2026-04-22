package com.revisao.herancaPolimorfismoInterfaces.gerenciamentoBiblioteca;

public class Principal {
    public static void main(String[] args) {

        Livro livro1 = new Livro("Harry Potter",2000,"J.K. Rowling");
        Revista revista1 = new Revista("National Geographic",2014,245);
        Ebook ebook1 = new Ebook("Clean Code",2008,"PDF");

        livro1.exibirFicha();
        revista1.exibirFicha();
        ebook1.exibirFicha();

    }
}
