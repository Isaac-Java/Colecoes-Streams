package com.revisao.classeAtributoMetodo.calculoNotas;

public class CalculoNotas {

    String nome;
    double nota1;
    double nota2;
    double mediaDoAluno;

    public double media(){
        return mediaDoAluno = (nota1 + nota2)/2;
    }

    void exibirInformacoes(){
        System.out.printf("Aluno: %s \nNota 1: %.1f \nNota 2: %.1f \nMédia: %.1f",nome,nota1,nota2,media());
    }

    void aprovacao(){
        if (mediaDoAluno >= 7){
            System.out.println("\nSituação: Aprovado!");
        } else {
            System.out.println("\nSituação: Reprovado.");
        }
    }

}
