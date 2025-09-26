/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.gerenciadordetarefas;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class GerenciadorDeTarefasApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorDeTarefas Gerenciador = new GerenciadorDeTarefas();

        int Options = 0;

        do {
            System.out.println("Menu de opcoes, escolha o numero:");
            System.out.println("1- adicionar tarefa");
            System.out.println("2-concluir tarefa");
            System.out.println("3- remover tarefa");
            System.out.println("4- Vizualizar tarefas");
            System.out.println("5- vizualizar lista de tarefas concluidas");
            System.out.println("6- sair");
            System.out.println("digite o numero da sua escolha:");
            Options = scanner.nextInt(); //le o input do usuario 
            scanner.nextLine(); //Limpa o Enter que sobrou 
            Gerenciador.setOptions(Options); //encaminha para o options da classe Gerenciador com parametro dessa classe (Options);

            switch (Options) {
                case 1:
                    System.out.println("Digite a tarefa que deseja adicionar:");
                    String tarefa = scanner.nextLine();
                    Gerenciador.adicionarTarefa(tarefa);
                    break;
                case 2:
                    System.out.println("Digite o indice da tarefa que deseja concluir comecando com zero" + Gerenciador.getTarefas());
                    int indice = scanner.nextInt();
                    Gerenciador.setTarefasConcluidas(indice);
                    Gerenciador.concluirTarefa(indice);
                    break;
                case 3:
                    System.out.println("Digite o indice da tarefa que deseja remover comecando com zero: ");
                    int indiceRemover = scanner.nextInt();
                    Gerenciador.setTarefasRemovidas(indiceRemover);
                    Gerenciador.removerTarefa(indiceRemover);
                    break;
                case 4: 
                    System.out.println("Sua lista de tarefas e: " + Gerenciador.getTarefas()); 
                case 5:
                    System.out.println("Lista " + Gerenciador.getTarefasConcluidas());

            }

        } while (Options != 6);

    }
} //end
