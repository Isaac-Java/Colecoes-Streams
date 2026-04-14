package com.revisao.encapsulamento.validacaoDeProdutos;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        ArrayList<Produto> lista = new ArrayList<>();
        lista.add(new Produto("Mousse", -9.99));

        lista.forEach(produto -> produto.validacao());

    }
}
