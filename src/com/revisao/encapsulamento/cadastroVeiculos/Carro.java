package com.revisao.encapsulamento.cadastroVeiculos;

public class Carro {

    private String modelo;
    private final String placa;
    private int ano;

    public Carro(String modelo, String placa, int ano){
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
    }

    void exibirFicha(){
        System.out.printf("Modelo: %s \nPlaca: %s \nAno: %d", modelo,placa,ano);
    }

}
