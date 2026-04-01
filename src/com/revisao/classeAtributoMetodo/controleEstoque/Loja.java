package com.revisao.classeAtributoMetodo.controleEstoque;

public class Loja {
    String nome;
    int quantidade;

    void vender(int venda){
        if (venda > 0 && venda <= quantidade){
            quantidade = quantidade - venda;
            System.out.printf("Venda realizada. Estoque restante de %s: %d\n",nome,quantidade);
        } else if (venda > quantidade ){
            System.out.printf("Estoque insuficiente.\n");
        } else {
            System.out.println("Estoque indisponível.\n");
        }
    }
}
