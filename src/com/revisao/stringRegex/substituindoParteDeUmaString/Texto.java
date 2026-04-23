package com.revisao.stringRegex.substituindoParteDeUmaString;

import java.util.Scanner;

public class Texto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o texto:");
        String texto = scanner.nextLine();

        System.out.println("Digite a palavra a ser substituída:");
        String palavraAntiga = scanner.nextLine();

        if (!texto.contains(palavraAntiga)){
            System.out.println("Palavra não encontrada, não é possível fazer a alteração.\n" +
                    "Texto: "+texto);
            scanner.close();
            return;
        }

        System.out.println("Digite a nova palavra:");
        String novaPalavra = scanner.nextLine();

        System.out.println("Texto modificado: " + texto.replace(palavraAntiga, novaPalavra));

        scanner.close();

    }
}
