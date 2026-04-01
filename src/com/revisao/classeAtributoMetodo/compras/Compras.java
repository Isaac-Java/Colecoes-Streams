package com.revisao.classeAtributoMetodo.compras;

public class Compras {
    String nome;
    double preco;
    int quantidade;

    double calcularTotal(){
        return preco * quantidade;
    }


}
