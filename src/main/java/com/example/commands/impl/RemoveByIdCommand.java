package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.data.Movie;
import com.example.managers.impl.CollectionManager;
import java.util.Iterator;

public class RemoveByIdCommand implements ParameterizedCommand {
    private final CollectionManager collectionManager;

    public RemoveByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "remove_by_id id : удалить элемент из коллекции по его id";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Ошибка: необходимо указать команду и ID (например, remove_by_id 5).");
            return;
        }

        String argument = args[1];
        if (argument == null || argument.trim().isEmpty()) {
            System.out.println("Ошибка: ID не может быть пустым.");
            return;
        }

        try {
            long id = Long.parseLong(argument.trim());
            Iterator<Movie> iterator = collectionManager.getCollection().iterator();
            boolean removed = false;

            while (iterator.hasNext()) {
                Movie movie = iterator.next();
                if (movie.getId() == id) {
                    iterator.remove();
                    removed = true;
                    System.out.println("Элемент с ID " + id + " успешно удалён.");
                    break;
                }
            }

            if (!removed) {
                System.out.println("Элемент с таким ID не найден.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        } catch (Exception e) {
            System.out.println("Произошла ошибка при удалении элемента: " + e.getMessage());
        }
    }

}
