package com.revisao.classeAtributoMetodo.relatorioProduto;

public class Produto {

    String nome;
    double preco;
    int quantidade;

    public void exibirFicha(){
        System.out.printf("Produto: %s \nPreço: R$%.2f \nQuantidade: %d",nome,preco,quantidade);
    }

}
