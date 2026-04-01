package com.revisao.classeAtributoMetodo.multaAtraso;

public class Principal {
    public static void main(String[] args) {

        Titulo pedido = new Titulo();
        pedido.titulo = "Dom Casmurro";
        pedido.diasDeAtraso = 3;
        pedido.exibir();
    }
}
