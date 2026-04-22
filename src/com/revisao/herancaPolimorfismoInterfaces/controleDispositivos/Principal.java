package com.revisao.herancaPolimorfismoInterfaces.controleDispositivos;

public class Principal {
    public static void main(String[] args) {
        Luz luz = new Luz();
        ArCondicionado arCondicionado = new ArCondicionado();

        luz.ligar();
        luz.ligar();
        luz.desligar();
        luz.desligar();

        arCondicionado.desligar();
    }
}
