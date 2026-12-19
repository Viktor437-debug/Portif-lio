package tar;
import java.util.Scanner;
import java.util.ArrayList;

public class GerenciadorDeTarefas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lista que armazenará nossas tarefas
        ArrayList<String> tarefas = new ArrayList<>();

        // Variável que controla o funcionamento do programa
        int opcao = 0;

        // Enquanto o usuário não escolher sair
        while (opcao != 5) {

            System.out.println("\n===== GERENCIADOR DE TAREFAS =====");

            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Excluir tarefa");
            System.out.println("5 - Sair");

            System.out.print("\nEscolha uma opção: ");
            opcao = sc.nextInt();

            // Escolhe o que será executado
            switch (opcao) {

                case 1:

                    sc.nextLine(); // Limpa a quebra de linha

                    System.out.print("Nome da tarefa: ");
                    String nome = sc.nextLine();

                    tarefas.add(nome);

                    System.out.println("Tarefa adicionada!");

                    break;

                case 2:

                    System.out.println("\n===== SUAS TAREFAS =====");

                    if (tarefas.isEmpty()) {

                        System.out.println("Nenhuma tarefa cadastrada.");

                    } else {

                        for (int i = 0; i < tarefas.size(); i++) {

                            System.out.println((i + 1) + " - " + tarefas.get(i));

                        }
                    }

                    break;

                case 3:

                    System.out.println("\nQual tarefa deseja concluir?");

                    if (tarefas.isEmpty()) {

                        System.out.println("Não existem tarefas.");

                    } else {

                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println((i + 1) + " - " + tarefas.get(i));
                        }

                        System.out.print("Número da tarefa: ");
                        int numero = sc.nextInt();

                        if (numero >= 1 && numero <= tarefas.size()) {

                            String tarefa = tarefas.get(numero - 1);

                            System.out.println("Tarefa concluída: " + tarefa);

                            tarefas.remove(numero - 1);

                        } else {

                            System.out.println("Número inválido!");

                        }
                    }

                    break;

                case 4:

                    System.out.println("\nQual tarefa deseja excluir?");

                    if (tarefas.isEmpty()) {

                        System.out.println("Não existem tarefas.");

                    } else {

                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println((i + 1) + " - " + tarefas.get(i));
                        }

                        System.out.print("Número da tarefa: ");
                        int numero = sc.nextInt();

                        if (numero >= 1 && numero <= tarefas.size()) {

                            tarefas.remove(numero - 1);

                            System.out.println("Tarefa excluída!");

                        } else {

                            System.out.println("Número inválido!");

                        }
                    }

                    break;

                case 5:

                    System.out.println("Encerrando o programa...");

                    break;

                default:

                    System.out.println("Opção inválida!");

                    break;
            }
        }

        sc.close();

    }
}
