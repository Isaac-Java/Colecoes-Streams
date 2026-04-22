package com.revisao.herancaPolimorfismoInterfaces.controleReserva;

public class Reserva {

    void reservar(){
        System.out.println("Reserva feita com sucesso!");
    }

    void reservar(String data){
        System.out.println("Reserva para o dia "+data+" feita com sucesso.");
    }

    void reservar(String data,String pessoas){
        System.out.println("Reserva para "+pessoas+" pessoas, no dia "+data+" feita com sucesso.");
    }

}
