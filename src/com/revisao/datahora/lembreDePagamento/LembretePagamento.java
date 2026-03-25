package com.revisao.datahora.lembreDePagamento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LembretePagamento {

    public static void main(String[] args) {

        LocalDate dataDeVencimento = LocalDate.of(2026,9,14);
        int antecedencia = 15;
        LocalDate dataLembrete = dataDeVencimento.minusDays(antecedencia);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String lembrete = dataLembrete.format(formato);

        System.out.println("Data do lembrete: " +lembrete);

    }
}
