package com.revisao.datahora.ajustandoDataDeVencimento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AjustandoData {

    public static void main(String[] args) {

        LocalDate dataDeVencimento = LocalDate.of(2026,06,20);
        int adiamentoMeses = 1;
        LocalDate mesesAdiantados = dataDeVencimento.plusMonths(adiamentoMeses);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String dataFormatada = mesesAdiantados.format(formato);

        System.out.println("Nova data de vencimento: " +dataFormatada);

    }

}
