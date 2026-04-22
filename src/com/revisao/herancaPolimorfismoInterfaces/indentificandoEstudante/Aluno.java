package com.revisao.herancaPolimorfismoInterfaces.indentificandoEstudante;

public class Aluno {
    private String nome;
    private String tipo;

    public Aluno(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    void indentificar(){
        System.out.printf("\nAluno: %s - Tipo: %s", nome,tipo);
    }
}
