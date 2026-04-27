package com.revisao.colecoesStreams.calculandoTotalImposto;

import java.util.List;

public class CaculandoTotalImposto {
    public static void main(String[] args) {
        List<Double> precosProdutos = List.of(29.99, 49.50, 15.75, 99.99);

        double somaPrecos = precosProdutos.stream().reduce(0.0, Double::sum);

        System.out.printf("Valor total antes do imposto: R$%.2f\n",somaPrecos);
        double totalComImposto = (somaPrecos * 0.08) + somaPrecos;
        System.out.printf("Valor total com imposto de 8%%: R$%.2f",totalComImposto);

    }
}
