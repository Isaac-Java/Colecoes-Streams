package com.revisao.classeAtributoMetodo.compras;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        Compras item1 = new Compras();
        item1.nome = "Teclado";
        item1.preco = 244.99;
        item1.quantidade = 1;

        Compras item2 = new Compras();
        item2.nome = "Mouse";
        item2.preco = 89.90;
        item2.quantidade = 2;

        ArrayList<Compras> lista = new ArrayList<>();
        lista.add(item1);
        lista.add(item2);
        double totalCompra = 0;
        for (Compras c : lista){
            totalCompra += c.calcularTotal();
        }
        System.out.printf("Total da compra: R$%.2f",totalCompra);

    }
}
