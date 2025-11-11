package com.project.mobile.app;

import com.project.mobile.command.*;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.TariffFileManager;

import java.util.Map;
import java.util.Scanner;
import java.util.LinkedHashMap;

public class Menu {

    private final Map<String, Command> commands;
    private final Scanner scanner;
    private final MobileCompany company;
    private final TariffFileManager fileManager;

    public Menu(MobileCompany company, TariffFileManager fileManager) {
        this.scanner = new Scanner(System.in);
        this.commands = new LinkedHashMap<>();

        this.company = company;
        this.fileManager = fileManager;

        registerCommands();
    }

    private void registerCommands() {
        commands.put("1", new AddTariffCommand(company));
        commands.put("2", new ShowTariffListCommand(company));

        commands.put("3", new SortTariffsCommand(company));
        commands.put("4", new FindTariffCommand(company));
        commands.put("5", new CalculateTotalClientsCommand(company));


        commands.put("6", new SaveToFileCommand(company, fileManager));
        commands.put("7", new LoadFromFileCommand(company, fileManager));


        commands.put("info", new Info());
    }

    public void run() {
        boolean running = true;
        System.out.println("--- Менеджер тарифів мобільної компанії ---");
        System.out.println("Вітаємо! Введіть 'help' для перегляду доступних команд.");

        while (running) {
            System.out.print("\nВведіть вашу команду > ");
            String input = scanner.nextLine().trim();

            switch (input.toLowerCase()) {
                case "exit":
                    running = false;
                    System.out.println("Завершення роботи програми. До побачення!");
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
            System.out.printf("%-10s : %s\n", entry.getKey(), entry.getValue().getDescription());
        }

        System.out.printf("%-10s : %s\n", "help", "Показати це меню допомоги");
        System.out.printf("%-10s : %s\n", "exit", "Вийти з програми");
        System.out.println("--------------------------");
    }
}