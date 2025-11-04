package com.project.mobile.command;

public class AddTariffCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Додати тариф'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        // Опис для 'help' меню
        return "Додати новий тариф до компанії";
    }
}