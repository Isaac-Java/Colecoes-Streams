package com.revisao.stringRegex.removendoEspacos;

import java.util.Scanner;

public class Nome {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();
        String nomeFormatado = nome.trim();
       System.out.println(nomeFormatado);
    }
}
