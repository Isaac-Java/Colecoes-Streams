package com.revisao.herancaPolimorfismoInterfaces.indentificandoEstudante;

public class Principal {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Carla", "Regular");
        Bolsista bolsista1 = new Bolsista("Leo");
        aluno1.indentificar();
        bolsista1.indentificar();

    }
}
