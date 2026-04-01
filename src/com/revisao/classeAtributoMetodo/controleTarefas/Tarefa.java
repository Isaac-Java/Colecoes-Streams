package com.revisao.classeAtributoMetodo.controleTarefas;

public class Tarefa {
    String descricao;
    boolean concluida;


    void verificacaoDeTarefa(){
        if (concluida == true){
            System.out.printf("Tarefa: %s - Status: Concluída\n",descricao);
        } else {
            System.out.printf("Tarefa: %s - Status: Pendente\n",descricao);
        }
    }

}
