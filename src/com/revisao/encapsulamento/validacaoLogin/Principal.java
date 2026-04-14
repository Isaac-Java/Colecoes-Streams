package com.revisao.encapsulamento.validacaoLogin;

import javax.swing.*;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Acesso conta = new Acesso("isaac", "1234");

        Scanner scanner = new Scanner(System.in);

        System.out.println("---SEJA BEM VINDO!--- \n");

        int tentativas = 3;

        while (tentativas > 0){
            System.out.println("Digite seu login.");
            String login = scanner.nextLine();
            System.out.println("Digite a senha.");
            String senha = scanner.nextLine();

            if (conta.validarAcesso(login,senha)){
                System.out.println("Acesso liberado!");
                break;
            } else {
                tentativas--;
                System.out.println("Login ou senha incorretos. Restam "+tentativas+ " tentativas.");
            }
            if (tentativas == 0 ){
                System.out.println("Acesso negado!");
                break;
            }


        }



    }
}
