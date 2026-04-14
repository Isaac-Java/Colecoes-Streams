package com.revisao.encapsulamento.nivelBateria;

public class Principal {
    public static void main(String[] args) {

        Bateria b = new Bateria();
        b.setNivel(100);
        System.out.println("Status: " +b.exibirEstatus());

    }
}
