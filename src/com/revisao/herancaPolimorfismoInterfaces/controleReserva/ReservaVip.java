package com.revisao.herancaPolimorfismoInterfaces.controleReserva;

public class ReservaVip extends Reserva{

    @Override
    void reservar() {
        System.out.println("Reserva VIP confirmada com atendimento exclusivo");
    }
}
