package com.revisao.stringRegex.stringSubstring;

import java.util.Scanner;

public class StringSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o texto:");
        String texto = scanner.nextLine();

        System.out.println("Digite a palavra que deseja procurar:");
        String palavra = scanner.nextLine();

        if (!texto.contains(palavra)){
            System.out.println("Palavra não encontrada.");
        } else {
            System.out.println("A palavra " +palavra+ " contém no texto.");
        }

    }
}
