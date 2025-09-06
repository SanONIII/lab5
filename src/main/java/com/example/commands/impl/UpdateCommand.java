package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;

import java.util.LinkedList;

public class UpdateCommand implements ParameterizedCommand {
    private final CollectionGettable collectionGettable;
    private final Creatable creatable;

    public UpdateCommand(CollectionGettable collectionGettable, Creatable creatable) {
        this.collectionGettable = collectionGettable;
        this.creatable = creatable;
    }

    @Override
    public String description() {
        return "update id {element} : обновить элемент коллекции по ID";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Ошибка: необходимо указать ID (например, update 5).");
            return;
        }

        long id;
        try {
            id = Long.parseLong(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        LinkedList<Movie> collection = collectionGettable.getCollection();

        Movie oldMovie = collection.stream()
                .filter(movie -> movie.getId() == id)
                .findFirst()
                .orElse(null);

        if (oldMovie == null) {
            System.out.println("Фильм с ID " + id + " не найден.");
            return;
        }

        System.out.println("Введите новые данные для фильма (ID и дата создания сохраняются):");
        Movie newMovie = creatable.createElement();
        newMovie.setId(id);
        newMovie.setCreationDate(oldMovie.getCreationDate());

        collection.remove(oldMovie);
        collection.add(newMovie);

        System.out.println("Фильм с ID " + id + " успешно обновлён.");
    }
}
