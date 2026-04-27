package com.revisao.colecoesStreams.verificandoChave;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VerificandoChave {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer,String> clientes = new HashMap<>();
        clientes.put(1, "Maria");
        clientes.put(2, "Marcos");
        clientes.put(3, "Ana");
        clientes.put(4, "Joana");
        clientes.put(5, "Karen");

        System.out.println("Digite o Id do cliente para procurar:");
        int idProcurando = scanner.nextInt();

        if (idProcurando <= 0){
            System.out.println("ID do cliente não encontrada");
        } else if (!clientes.containsKey(idProcurando)){
            System.out.println("Cliente não encontrado.");
        } else {
            System.out.println("Cliente com ID "  +idProcurando+ " encontrado: " +clientes.get(idProcurando));
        }
    }
}
