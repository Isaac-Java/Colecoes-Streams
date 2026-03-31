package com.revisao.datahora.conversaoDeFuso;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ConversaoDeFuso {
    public static void main(String[] args) {

        ZonedDateTime america = ZonedDateTime.now(ZoneId.of("America/Sao_Paulo"));
        ZonedDateTime sydney = america.withZoneSameInstant(ZoneId.of("Australia/Sydney"));
        DateTimeFormatter  formato = DateTimeFormatter.ofPattern("HH:mm");
        String fusoSydney = sydney.format(formato);
        String fusoBrasil = america.format(formato);
        System.out.println("Horário de São Paulo: "+fusoBrasil);
        System.out.println("Horário de Sydney: "+fusoSydney);

    }

}
