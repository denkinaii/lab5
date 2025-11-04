package com.project.mobile.app;
import com.project.mobile.command.*;

import java.util.Map;
import java.util.Scanner;
import java.util.LinkedHashMap;

public class Menu {

    private final Map<String, Command> commands;
    private final Scanner scanner;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.commands = new LinkedHashMap<>();
        registerCommands();
    }

    private void registerCommands() {
        commands.put("1", new AddTariffCommand());
        commands.put("2", new SortTariffsCommand());
        commands.put("3", new FindTariffCommand());
        commands.put("4", new CalculateTotalClientsCommand());
        commands.put("5", new SaveToFileCommand());
        commands.put("6", new LoadFromFileCommand());
        commands.put("7", new Info());
    }

    public void run() {
        boolean running = true;
        System.out.println("--- Менеджер тарифів мобільної компанії ---");
        System.out.println("Введіть 'help' для перегляду доступних команд.");

        while (running) {
            System.out.print("\nВведіть команду > ");
            String input = scanner.nextLine().trim();

            switch (input.toLowerCase()) {
                case "exit":
                    running = false;
                    System.out.println("Завершення роботи програми.");
                    break;
                case "help":
                    printHelp();
                    break;
                default:
                    Command command = commands.get(input);
                    if (command != null) {
                        command.execute();
                    } else {
                        System.out.println("Помилка: невідома команда '" + input + "'.");
                        System.out.println("Введіть 'help' для списку команд.");
                    }
                    break;
            }
        }
        scanner.close();
    }

    private void printHelp() {
        System.out.println("\n--- Доступні команди ---");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.printf("%-5s : %s\n", entry.getKey(), entry.getValue().getDescription());
        }

        System.out.printf("%-5s : %s\n", "help", "Показати це меню допомоги");
        System.out.printf("%-5s : %s\n", "exit", "Вийти з програми");
        System.out.println("--------------------------");
    }
}