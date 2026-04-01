package com.revisao.classeAtributoMetodo.controleTemperatura;

public class Estufa {
    String local;
    double temperatura;

    void exibirSetor(){
        System.out.printf("Sensor no local: %s \nTemperatura: %.2fºC",local,temperatura);
    }

    void alertaTemperatura(){
        if (temperatura > 37.5){
            System.out.println("\nAlerta: Temperatura acima do limite!");
        } else {
            System.out.println("\nTemperatura está boa.");
        }
    }

}
