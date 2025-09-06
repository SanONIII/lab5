package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.CollectionGettable;
import com.example.data.Movie;

public class ShowCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGettable;

    public ShowCommand(CollectionGettable collectionGettable) {
        this.collectionGettable = collectionGettable;
    }

    @Override
    public String description() {
        return "show : вывести все элементы коллекции";
    }

    @Override
    public void execute() {
        if (collectionGettable.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста.");
        } else {
            System.out.println("Все элементы коллекции:");
            for (Movie movie : collectionGettable.getCollection()) {
                System.out.println(movie);
            }
        }
    }
}
