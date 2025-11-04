package com.project.mobile.command;

public class CalculateTotalClientsCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Підрахувати клієнтів'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "Підрахувати загальну кількість клієнтів";
    }
}