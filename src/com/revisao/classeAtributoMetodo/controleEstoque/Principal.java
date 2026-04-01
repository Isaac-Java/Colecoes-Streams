package com.revisao.classeAtributoMetodo.controleEstoque;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        Loja item1 = new Loja();
        item1.nome = "Camisa";
        item1.quantidade = 10;

        Loja item2 = new Loja();
        item2.nome = "Calça jeans";
        item2.quantidade = 25;

        ArrayList<Loja> lista = new ArrayList<>();
        lista.add(item1);
        lista.add(item2);
        for (Loja i : lista){
            i.vender(34);

        }
    }
}
