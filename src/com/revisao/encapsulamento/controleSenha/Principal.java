package com.revisao.encapsulamento.controleSenha;

public class Principal {
    public static void main(String[] args) {

        Usuario user = new Usuario("12345");
        user.setAlteraSenha("12345","abc123");
    }

}
