package util;

import service.TaskService;
import exception.TaskNotFoundException;
import java.util.Scanner;

public class Menu {
    private TaskService service;
    private Scanner scanner = new Scanner(System.in);

    public Menu(TaskService service) {
        this.service = service;
    }

    public void start() {
        int option;
        do {
            showMenu();
            option = readInt();

            try {
                switch (option) {
                    case 1 -> addTask();
                    case 2 -> listTasks();
                    case 3 -> completeTask();
                    case 4 -> removeTask();
                    case 0 -> System.out.println("Encerrando...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (TaskNotFoundException e) {
                System.out.println(e.getMessage());
            }
        } while (option != 0);
    }

    private void showMenu() {
        System.out.println("\n=== TASK MANAGER ===");
        System.out.println("1. Criar tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Concluir tarefa");
        System.out.println("4. Remover tarefa");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    private void addTask() {
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();
        service.addTask(desc);
        System.out.println("Tarefa adicionada.");
    }

    private void listTasks() {
        service.listTasks().forEach(System.out::println);
    }

    private void completeTask() throws TaskNotFoundException {
        System.out.print("ID da tarefa: ");
        int id = readInt();
        service.completeTask(id);
        System.out.println("Tarefa concluída.");
    }

    private void removeTask() throws TaskNotFoundException {
        System.out.print("ID da tarefa: ");
        int id = readInt();
        service.removeTask(id);
        System.out.println("Tarefa removida.");
    }

    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}