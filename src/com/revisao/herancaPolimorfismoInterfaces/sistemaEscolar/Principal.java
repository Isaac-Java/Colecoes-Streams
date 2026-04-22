package com.revisao.herancaPolimorfismoInterfaces.sistemaEscolar;

public class Principal {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Ana",18, 9.5);
        Docente docente1 = new Docente("Bobby", 30, "Física");
        aluno1.exibirDados();
        docente1.exibirDados();

    }
}
