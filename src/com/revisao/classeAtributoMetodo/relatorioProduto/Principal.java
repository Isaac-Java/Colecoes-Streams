package com.revisao.classeAtributoMetodo.relatorioProduto;

public class Principal {

    public static void main(String[] args) {

        Produto produto1 = new Produto();
        produto1.nome = "Celular";
        produto1.preco = 2566;
        produto1.quantidade = 40;
        produto1.exibirFicha();
    }
}
