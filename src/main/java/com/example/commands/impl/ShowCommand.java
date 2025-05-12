package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.impl.CollectionManager;

public class ShowCommand implements ParameterlessCommand {
    private final CollectionManager collectionManager;

    public ShowCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "show - вывести все элементы коллекции";
    }

    @Override
    public void execute() {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста.");
        } else {
            System.out.println("Все элементы коллекции:");
            collectionManager.getCollection().forEach(System.out::println);
        }
    }

}
