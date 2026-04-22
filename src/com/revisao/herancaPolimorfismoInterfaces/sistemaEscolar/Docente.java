package com.revisao.herancaPolimorfismoInterfaces.sistemaEscolar;

public class Docente extends Pessoa{
    private String disciplina;

    public Docente(String nome, int idade, String disciplina) {
        this.disciplina = disciplina;
        super(nome, idade);
    }

    @Override
    void exibirDados() {
        System.out.printf("\nDocente: %s - Idade: %d - Disciplina: %s",getNome(),getIdade(),disciplina);

    }
}
