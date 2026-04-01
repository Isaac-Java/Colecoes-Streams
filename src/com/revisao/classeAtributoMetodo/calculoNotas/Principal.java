package com.revisao.classeAtributoMetodo.calculoNotas;

public class Principal {
    public static void main(String[] args) {

        CalculoNotas aluno1 = new CalculoNotas();
        aluno1.nome = "Ana";
        aluno1.nota1 = 7.8;
        aluno1.nota2 = 5.2;
        aluno1.exibirInformacoes();
        aluno1.aprovacao();

    }
}
