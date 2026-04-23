package com.revisao.stringRegex.formatandoNumeros;

import java.util.Scanner;

public class RelatorioFinanceiro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o valor:");
        double valor = scanner.nextDouble();

        String valorFormated = String.format("R$%.2f",valor);
        System.out.printf("Valor formatado: %s",valorFormated);
    }
}
