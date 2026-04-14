package com.revisao.encapsulamento.controleSenha;

public class Usuario {
    private String senha;

    public void setAlteraSenha(String senhaAtual, String novaSenha) {

        if (senha.equals(senhaAtual)){
            System.out.println("Senha alterada com sucesso!");
            senha = novaSenha;
        } else {
            System.out.println("Senha atual incorreta. A senha não foi alterada.");
        }
    }

    public Usuario(String senha){
        this.senha = senha;
    }

}
