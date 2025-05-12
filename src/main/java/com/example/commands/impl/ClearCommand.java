package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.impl.CollectionManager;

public class ClearCommand implements ParameterlessCommand {
    private final CollectionManager collectionManager;

    public ClearCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "clear : очистить коллекцию";
    }

    @Override
    public void execute() {
        try {
            if (collectionManager.getCollection().isEmpty()) {
                System.out.println("Коллекция уже пуста.");
            } else {
                collectionManager.getCollection().clear();
                System.out.println("Коллекция успешно очищена!");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при очистке коллекции: " + e.getMessage());
        }
    }
}
