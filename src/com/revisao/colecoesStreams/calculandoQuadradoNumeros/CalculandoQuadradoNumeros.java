package com.revisao.colecoesStreams.calculandoQuadradoNumeros;


import java.util.List;
import java.util.stream.Collectors;

public class CalculandoQuadradoNumeros {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(2, 3, 5, 7, 11);

        List<Integer> resultado = numeros.stream()
                .map(numero -> numero * numero)
                .collect(Collectors.toList());

        System.out.println("Lista de números: " +numeros);
        System.out.println("Quadrado dos números: " +resultado);

    }
}
