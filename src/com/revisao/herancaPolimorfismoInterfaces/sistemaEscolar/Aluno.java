package com.revisao.herancaPolimorfismoInterfaces.sistemaEscolar;

public class Aluno extends Pessoa{

    private double nota;

    public Aluno(String nome, int idade, double nota) {
        this.nota = nota;
        super(nome, idade);
    }

    @Override
    void exibirDados() {
        System.out.printf("Aluno: %s - Idade: %d - Nota: %.2f",getNome(),getIdade(),nota);
    }
}
