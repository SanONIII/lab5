package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.impl.CollectionManager;

public class ExitCommand implements ParameterlessCommand {
    private final CollectionManager collectionManager;

    public ExitCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "exit : завершить программу без сохранения коллекции в файл";
    }

    @Override
    public void execute() {
        try {
            System.out.println("До свидания!");
            System.exit(0);
        } catch (Exception e) {
            System.out.println("Ошибка при завершении программы: " + e.getMessage());
        }
    }

}
