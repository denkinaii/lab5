package com.project.mobile.command;

public class FindTariffCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Знайти тариф'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "Знайти тариф у заданому діапазоні параметрів";
    }
}