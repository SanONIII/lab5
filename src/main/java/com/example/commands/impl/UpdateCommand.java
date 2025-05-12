package com.example.commands.impl;

import com.example.commands.Command;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;

public class UpdateCommand implements Command {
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

    public void execute(String argument) {
        if (argument == null || argument.trim().isEmpty()) {
            System.out.println("Ошибка: необходимо указать ID.");
            return;
        }

        long id;
        try {
            id = Long.parseLong(argument.trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        Movie oldMovie = collectionGettable.getCollection()
                .stream()
                .filter(movie -> movie.getId() == id)
                .findFirst()
                .orElse(null);

        if (oldMovie == null) {
            System.out.println("Ошибка: фильм с ID " + id + " не найден.");
            return;
        }

        System.out.println("Введите новые данные для фильма (ID сохраняется)");

        Movie newMovie = creatable.createElement();
        newMovie.setId(id); // сохраняем ID
        newMovie.setCreationDate(oldMovie.getCreationDate()); // сохраняем дату создания

        collectionGettable.getCollection().remove(oldMovie);
        collectionGettable.getCollection().add(newMovie);

        System.out.println("Фильм с ID " + id + " успешно обновлён.");
    }

}
