package com.project.mobile.command;

public class LoadFromFileCommand implements Command {

    @Override
    public void execute() {
        System.out.println(">>> Виконується команда 'Завантажити з файлу'... (поки не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "Завантажити список тарифів з файлу";
    }
}