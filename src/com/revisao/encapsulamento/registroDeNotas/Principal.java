package com.revisao.encapsulamento.registroDeNotas;

public class Principal {
    public static void main(String[] args) {
        Disciplina matematica = new Disciplina("Matemática");
        matematica.adicionarNota(4);
        matematica.adicionarNota(11);
        matematica.adicionarNota(-4);
        matematica.adicionarNota(8.7);
        matematica.exibirMedia();
    }
}
