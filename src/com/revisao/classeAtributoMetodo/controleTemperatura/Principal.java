package com.revisao.classeAtributoMetodo.controleTemperatura;

public class Principal {
    public static void main(String[] args) {

        Estufa e1 = new Estufa();
        e1.local = "Setor A";
        e1.temperatura = 39.4;
        e1.exibirSetor();
        e1.alertaTemperatura();

    }
}
