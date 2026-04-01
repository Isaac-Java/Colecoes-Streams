package com.revisao.classeAtributoMetodo.imprimindoResumo;

public class Livro {
    String nome;
    String autor;
    int paginas;

    public void exibirFicha(){
        System.out.printf("%s de %s com %d páginas",nome,autor,paginas);
    }
}
