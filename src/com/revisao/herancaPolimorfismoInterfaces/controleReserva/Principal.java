package com.revisao.herancaPolimorfismoInterfaces.controleReserva;

public class Principal {
    public static void main(String[] args) {

        Reserva r = new Reserva();
        r.reservar();
        r.reservar("18/04");
        r.reservar("18/04","4");

        Reserva rvip = new ReservaVip();
        rvip.reservar();

    }
}
