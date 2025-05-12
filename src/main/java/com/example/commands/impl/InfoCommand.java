package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.impl.CollectionManager;

public class InfoCommand implements ParameterlessCommand {
    private final CollectionManager collectionManager;

    public InfoCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "info : вывести информацию о коллекции (тип, дата инициализации, размер)";
    }

    @Override
    public void execute() {
        try {
            int collectionSize = collectionManager.getCollection().size();
            System.out.println("Информация о коллекции:");
            System.out.println("Тип коллекции: LinkedList<Movie>");
            System.out.println("Количество элементов в коллекции: " + collectionSize);
            System.out.println("Дата инициализации коллекции: " + collectionManager.getInitializationDate());
            System.out.println("Состояние коллекции: " + (collectionSize > 0 ? "Не пуста" : "Пустая"));
        } catch (Exception e) {
            System.out.println("Ошибка при получении информации о коллекции: " + e.getMessage());
        }
    }

}
