package com.revisao.classeAtributoMetodo.multaAtraso;

public class Titulo {
    String titulo;
    int diasDeAtraso;

    void exibir(){
        double multa = diasDeAtraso * 2.50;
        System.out.printf("Livro: %s | Multa por %d dias de atraso R$%.2f",titulo,diasDeAtraso,multa);
    }
}
