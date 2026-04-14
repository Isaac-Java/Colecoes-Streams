package com.revisao.encapsulamento.nivelBateria;

import javax.swing.*;

public class Bateria {
    private int nivel;

    void setNivel(int nivel) {
        if (nivel >= 0 && nivel <= 100) {
            this.nivel = nivel;
        } else {
            System.out.println("Nível de bateria incorreto.");
        }
    }

    public int getNivel() {
        return nivel;
    }

    public String exibirEstatus() {
        if (nivel <= 20) {
            return "Bateria fraca!";
        } else if (nivel <= 80) {
            return "Batria ok";
        } else {
            return "Bateria cheia.";
        }
    }

}

