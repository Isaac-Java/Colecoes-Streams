package com.revisao.classeAtributoMetodo.controleTarefas;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        Tarefa t1 = new Tarefa();
        t1.descricao = "Estudar java";
        t1.concluida = false;
        Tarefa t2 = new Tarefa();
        t2.descricao = "Fazer exercícios";
        t2.concluida = true;

        ArrayList<Tarefa> listaDeTarefas = new ArrayList<>();
        listaDeTarefas.add(t1);
        listaDeTarefas.add(t2);
        for (Tarefa t : listaDeTarefas){
            t.verificacaoDeTarefa();
        }

    }
}
