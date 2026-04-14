package com.revisao.encapsulamento.registroDeNotas;

import java.util.SortedMap;

public class Disciplina {
    private String nome;
    private int totalNotas;
    private double somaNotas;

    public Disciplina(String nome){
        this.nome = nome;
    }

    void adicionarNota(double nota){
        if (nota >= 0 && nota <=10){
            this.somaNotas += nota;
            totalNotas++;
        } else {
            System.out.println("Nota inválida ignorada: " +nota);
        }
    }

    public double media(){
        return somaNotas/totalNotas;
    }

    void exibirMedia(){
        System.out.printf("Total de notas: %d\nMédia em %s: %.2f",totalNotas,nome,media());
    }

}
