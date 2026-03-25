package com.revisao.datahora.verificandoDataDoEvento;

import java.time.LocalDate;

public class VerificandoDataEvento {

    public static void main(String[] args) {

        LocalDate dataEvento = LocalDate.of(2026,9,13);
        LocalDate dataAtual = LocalDate.of(2026,3,7);

        System.out.println("Data do evento: " +dataEvento);
        System.out.println("\nData atual: " +dataAtual);

        if (dataEvento.isEqual(dataAtual)){
            System.out.println("\nO evento é hoje!");
        } else if (dataEvento.isAfter(dataAtual)) {
            System.out.println("\nO evento ainda não chegou.");
        } else {
            System.out.println("\nO evento ja passou.");
        }
    }
}
