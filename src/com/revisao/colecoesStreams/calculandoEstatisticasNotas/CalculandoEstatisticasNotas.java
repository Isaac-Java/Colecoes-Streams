package com.revisao.colecoesStreams.calculandoEstatisticasNotas;

import java.util.List;

public class CalculandoEstatisticasNotas {
    public static void main(String[] args) {
        List<Double> notas = List.of(7.5, 8.0, 6.5, 9.0, 10.0);

        double somaNotas = notas.stream().reduce(0.0, Double::sum);
        double media = somaNotas/notas.size();
        double menorNota = notas.stream().min(Double::compare).orElse(0.0);
        double maiorNota = notas.stream().max(Double::compare).orElse(0.0);

        System.out.println("Média das notas é: " +media);
        System.out.println("Menor nota é: " +menorNota);
        System.out.println("Maior nota é: " +maiorNota);

    }
}
