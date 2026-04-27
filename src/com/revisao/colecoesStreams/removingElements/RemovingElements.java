package com.revisao.colecoesStreams.removingElements;

import java.util.ArrayList;

public class RemovingElements {
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList<>();
        alunos.add("Joana");
        alunos.add("Lucas");
        alunos.add("Pedro");
        alunos.add("Antônio");
        System.out.println("Lista inicial: "+alunos);
        alunos.remove("Pedro");
        System.out.println("Lista após a exclusão: "+alunos);

    }
}
