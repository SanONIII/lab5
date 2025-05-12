package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;
import java.util.LinkedList;

public class RemoveGreaterCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGettable;
    private final Creatable creatable;

    public RemoveGreaterCommand(CollectionGettable collectionGettable, Creatable creatable) {
        this.collectionGettable = collectionGettable;
        this.creatable = creatable;
    }

    @Override
    public void execute() {
        Movie referenceMovie = creatable.createElement();

        if (referenceMovie == null) {
            System.out.println("Ошибка: не удалось создать опорный элемент.");
            return;
        }

        LinkedList<Movie> collection = collectionGettable.getCollection();

        boolean removed = collection.removeIf(movie -> movie.compareTo(referenceMovie) > 0);
        if (removed) {
            System.out.println("Элементы, превышающие заданный, удалены из коллекции.");
        } else {
            System.out.println("Нет элементов, превышающих заданный.");
        }
    }

    @Override
    public String description() {
        return "remove_greater {element} : удалить из коллекции все элементы, превышающие заданный";
    }
}
