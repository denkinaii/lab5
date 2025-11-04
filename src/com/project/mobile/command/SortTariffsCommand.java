package com.project.mobile.command;

public class SortTariffsCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Сортувати тарифи'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "Відсортувати тарифи за абонентською платою";
    }
}