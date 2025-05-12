package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;
import java.util.LinkedList;

public class AddIfMinCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGettable;
    private final Creatable creatable;

    public AddIfMinCommand(CollectionGettable collectionGettable, Creatable creatable) {
        this.collectionGettable = collectionGettable;
        this.creatable = creatable;
    }

    @Override
    public String description() {
        return "add_if_min {element} : добавить новый элемент в коллекцию, если он меньше минимального";
    }

    @Override
    public void execute() {
        try {
            Movie newMovie = creatable.createElement();
            LinkedList<Movie> collection = collectionGettable.getCollection();

            boolean shouldAdd = collection.stream().allMatch(movie -> newMovie.compareTo(movie) < 0);
            if (shouldAdd) {
                collection.add(newMovie);
                System.out.println("Элемент добавлен в коллекцию, так как он минимален.");
            } else {
                System.out.println("Элемент не был добавлен, так как он не минимален.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании элемента: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Произошла ошибка при выполнении команды add_if_min: " + e.getMessage());
        }
    }
}