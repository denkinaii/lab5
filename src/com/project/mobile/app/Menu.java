package com.project.mobile.app;

// ... (всі твої імпорти)
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.project.mobile.command.*;
import com.project.mobile.service.MobileCompany;
import com.project.mobile.util.TariffFileManager;
import java.util.Map;
import java.util.Scanner;
import java.util.LinkedHashMap;

public class Menu {

    private static final Logger logger = LogManager.getLogger(Menu.class);
    // ... (решта полів)
    private final Map<String, Command> commands;
    private final Scanner scanner;
    private final MobileCompany company;
    private final TariffFileManager fileManager;

    // ... (конструктор і registerCommands() не змінились)
    public Menu(MobileCompany company, TariffFileManager fileManager) {
        this.scanner = new Scanner(System.in);
        this.commands = new LinkedHashMap<>();
        this.company = company;
        this.fileManager = fileManager;

        registerCommands();
        logger.info("Меню успішно створено та ініціалізовано.");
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
        logger.debug("Усі команди успішно зареєстровані.");
    }

    public void run() {
        boolean running = true;
        logger.info("--- Менеджер тарифів мобільної компанії запущено ---");
        printHelp();

        while (running) {
            System.out.print("\nВведіть вашу команду > ");
            String input = scanner.nextLine().trim();

            switch (input.toLowerCase()) {
                case "exit":
                    running = false;
                    logger.info("Користувач ввів 'exit'. Завершення роботи.");
                    System.out.println("Завершення роботи програми. До побачення!");
                    break;
                case "help":
                    logger.debug("Користувач ввів 'help'.");
                    printHelp();
                    break;
                default:
                    Command command = commands.get(input);
                    if (command != null) {
                        // --- ВИПРАВЛЕНО ТУТ ---
                        logger.info("Виконується команда: {}", command.getClass().getSimpleName());
                        try {
                            command.execute();
                        } catch (Exception e) {
                            System.out.println("❌ Сталася критична помилка: " + e.getMessage());
                            // --- І ВИПРАВЛЕНО ТУТ ---
                            logger.error("Критична помилка під час виконання команди: {}", input, e);
                        }
                    } else {
                        // --- І ВИПРАВЛЕНО ТУТ ---
                        logger.warn("Введено невідому команду: '{}'", input);
                        System.out.println("Помилка: невідома команда '" + input + "'.");
                    }
                    break;
            }
        }
        scanner.close();
    }

    // ... (printHelp() не змінився)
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