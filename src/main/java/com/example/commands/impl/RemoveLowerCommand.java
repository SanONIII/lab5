package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;
import java.util.LinkedList;

public class RemoveLowerCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGettable;
    private final Creatable creatable;

    public RemoveLowerCommand(CollectionGettable collectionGettable, Creatable creatable) {
        this.collectionGettable = collectionGettable;
        this.creatable = creatable;
    }

    @Override
    public String description() {
        return "remove_lower {element} : удалить из коллекции все элементы, меньшие, чем заданный";
    }

    @Override
    public void execute() {
        try {
            Movie referenceMovie = creatable.createElement();
            LinkedList<Movie> collection = collectionGettable.getCollection();

            boolean removed = collection.removeIf(movie -> movie.compareTo(referenceMovie) < 0);
            if (removed) {
                System.out.println("Элементы, меньшие заданного, удалены из коллекции.");
            } else {
                System.out.println("Нет элементов, меньших заданного.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении элементов: " + e.getMessage());
        }
    }

}
