package com.revisao.colecoesStreams.assecingElements;

import java.util.ArrayList;
import java.util.List;

public class AssecingElements {
    public static void main(String[] args) {
        ArrayList<String> funcionarios = new ArrayList<>();
        funcionarios.add("João");
        funcionarios.add("Maria");
        funcionarios.add("Ana");
        funcionarios.add("Pedro");
        funcionarios.add("Antônio");

        System.out.println("Quantidade de funcionários: " +funcionarios.size());
        System.out.println("Segundo funcionário da lista: " +funcionarios.get(1));
    }
}
