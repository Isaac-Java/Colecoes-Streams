package com.revisao.datahora.controleExpediente;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ControleExpediente {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        System.out.print("Digite o horário de entrada: ");
        LocalTime entrada = LocalTime.parse(scanner.next(),formato);

        System.out.print("Digite a carga horária diária: ");
        int cargaHorariaDiaria = scanner.nextInt();
        Duration cargaHoraria = Duration.ofHours(cargaHorariaDiaria);

        System.out.print("Digite o horário real de saída: ");
        LocalTime saidaReal = LocalTime.parse(scanner.next(),formato);

        LocalTime saidaPrevista = entrada.plus(cargaHoraria);

        Duration tempoTrabalhado = Duration.between(entrada,saidaReal);

        int comparacao = tempoTrabalhado.compareTo(cargaHoraria);

        Duration saldo = tempoTrabalhado.minus(cargaHoraria);

        String sinal = saldo.isNegative() ? "-":"+";
        Duration saldoAbsoluto = saldo.abs();
        long horas =  saldoAbsoluto.toHours();
        long minutos = saldoAbsoluto.toMinutes() % 60;


        System.out.println("\nHorário de entrada: " +entrada);
        System.out.println("Horário de saída previsto: " +saidaPrevista);
        System.out.println("Horário real de saída: " +saidaReal);
        System.out.println("\nSaldo de horas: " + sinal + horas + "h " + minutos + "min");


    }
}
