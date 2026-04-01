package com.revisao.classeAtributoMetodo.corrigindoCadastro;

public class Principal {
    public static void main(String[] args) {
        Cadastro funcionario1 = new Cadastro();
        funcionario1.nome = "Isaac Silva";
        funcionario1.cargo = "Desenvolvedor Júnior";
        funcionario1.nivelDeAcesso = 1;
        funcionario1.atualizacaDados("Desenvolvedor Pleno",2);
    }
}
