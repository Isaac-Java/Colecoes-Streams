package com.revisao.stringRegex.validandoCpf;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidandoCpf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe seu CPF");
        String cpf = scanner.nextLine();

//        Pattern pattern = Pattern.compile("^\\d{3}.\\d{3}.\\d{3}-\\d{2}$");
//        Matcher matcher = pattern.matcher(cpf);

        String regex = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}";

        if (cpf.matches(regex)){
            System.out.println("O CPF "+cpf+" está no formato válido");
        } else {
            System.out.println("O CPF não está no formato válido.");
        }
    }
}
