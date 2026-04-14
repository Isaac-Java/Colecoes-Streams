package com.revisao.encapsulamento.sistemaDePontos;

public class Principal {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Isaac");
        aluno.ganharPontos(120);
        aluno.ganharPontos(5000);
        aluno.exibirStatus();

    }
}
