package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;

public class AddCommand implements ParameterlessCommand {
    private final Creatable creatable;
    private final CollectionGettable collectionGettable;

    public AddCommand(Creatable creatable, CollectionGettable collectionGettable) {
        this.creatable = creatable;
        this.collectionGettable = collectionGettable;
    }

    @Override
    public String description() {
        return "add {element} : добавить новый элемент в коллекцию";
    }


    @Override
    public void execute() {
        try {
            Movie movie = creatable.createElement();
            collectionGettable.getCollection().add(movie);
            System.out.println("Фильм успешно добавлен в коллекцию.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании элемента: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неизвестная ошибка при добавлении элемента: " + e.getMessage());
        }
    }
}
