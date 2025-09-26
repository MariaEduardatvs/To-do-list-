/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gerenciadordetarefas;

import java.util.ArrayList;

/**
 *
 * @author User
 */
import java.util.*;

public class GerenciadorDeTarefas {

    private int options = 0;
    private List<String> tarefas = new ArrayList<>();
    private List<String> tarefasConcluidas = new ArrayList<>();
    private int tarefasRemovidas=0; 

    public void setTarefasRemovidas(int tarefasRemovidas) {
        this.tarefasRemovidas = tarefasRemovidas;
    }
    
    

    public int getOptions() {
        return options;
    }

    public void setOptions(int options) {
        this.options = options;
    }

    public void setTarefasConcluidas(int indice) {
        this.tarefasConcluidas = tarefasConcluidas;
        String tarefa = tarefas.get(indice); // // Pega a tarefa da lista de tarefas
        tarefasConcluidas.add(tarefa); 
    }

    public List<String> getTarefasConcluidas() {
        return tarefasConcluidas;
    }
    
    
   
    public List<String> getTarefas() {
        return tarefas;
    }

    public void adicionarTarefa(String tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada");
    }

    public void concluirTarefa(int indice) {
        if (indice >= 0 && indice < tarefas.size()) {
            System.out.println("Tarefa concluida: " + tarefas.get(indice));
            tarefas.remove(indice);
            
        }
    }
    
    public void removerTarefa(int indiceRemover){
        if (indiceRemover>=0 && indiceRemover<tarefas.size()) {
        System.out.println("Tarefa removida: " + tarefas.get(indiceRemover));
        tarefas.remove(indiceRemover);
        }
    
    }
    
   

} //end 
