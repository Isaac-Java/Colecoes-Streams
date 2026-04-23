package com.revisao.stringRegex.maiusculaMinuscula;

import java.util.Scanner;

public class Texto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um texto:");
        String texto = scanner.nextLine();

        System.out.println("Texto em maiúscula: "+texto.toUpperCase());
        System.out.println("Texto em minúscula: "+texto.toLowerCase());
    }
}
