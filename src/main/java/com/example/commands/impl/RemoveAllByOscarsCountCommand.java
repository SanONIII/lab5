package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import java.util.LinkedList;

public class RemoveAllByOscarsCountCommand implements ParameterizedCommand {
    private final CollectionGettable collectionGettable;

    public RemoveAllByOscarsCountCommand(CollectionGettable collectionGettable) {
        this.collectionGettable = collectionGettable;
    }

    @Override
    public String description() {
        return "remove_all_by_oscars_count oscarsCount : удалить из коллекции все элементы, значение поля oscarsCount которого эквивалентно заданному";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 1) {
            System.out.println("Ошибка: необходимо указать ровно одно значение — количество Оскаров.");
            return;
        }

        int targetCount;
        try {
            targetCount = Integer.parseInt(args[0]);
            if (targetCount <= 0) {
                System.out.println("Ошибка: количество Оскаров должно быть больше 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргумент должен быть целым числом.");
            return;
        }

        try {
            LinkedList<Movie> collection = collectionGettable.getCollection();
            boolean removed = collection.removeIf(movie -> movie.getOscarsCount().equals(targetCount));

            if (removed) {
                System.out.println("Элементы с количеством Оскаров " + targetCount + " удалены.");
            } else {
                System.out.println("Нет элементов с количеством Оскаров " + targetCount + ".");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении элементов: " + e.getMessage());
        }
    }

}
