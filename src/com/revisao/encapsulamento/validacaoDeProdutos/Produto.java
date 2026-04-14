package com.revisao.encapsulamento.validacaoDeProdutos;

public class Produto {

     private String nome;
     private double preco;

     public Produto(String nome, double preco){
         this.nome = nome;
         this.preco = preco;
     }

     void validacao(){
         if (preco <= 0){
             preco = 0;
             System.out.printf("Preço inválido. \nNome: %s \nPreço: %.2f",nome,preco);
         } else {
             System.out.printf("Nome: %s \nPreço: %.2f",nome,preco);
         }
     }


}
