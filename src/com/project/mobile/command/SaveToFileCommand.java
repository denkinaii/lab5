package com.project.mobile.command;

public class SaveToFileCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Зберегти у файл'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "Зберегти поточний список тарифів у файл";
    }
}