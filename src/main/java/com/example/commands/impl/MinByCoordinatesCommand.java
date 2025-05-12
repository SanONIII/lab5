package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Optional;

public class MinByCoordinatesCommand implements ParameterlessCommand {
    private final CollectionGettable collectionManager;

    public MinByCoordinatesCommand(CollectionGettable collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public String description() {
        return "min_by_coordinates : вывести фильм с минимальными координатами (по X, затем по Y)";
    }

    @Override
    public void execute() {
        try {
            LinkedList<Movie> collection = collectionManager.getCollection();
            if (collection.isEmpty()) {
                System.out.println("Коллекция пуста.");
                return;
            }

            Optional<Movie> minMovie = collection.stream()
                    .min(Comparator.comparing((Movie m) -> m.getCoordinates().getX())
                            .thenComparing(m -> m.getCoordinates().getY()));

            minMovie.ifPresent(movie -> {
                System.out.println("Фильм с минимальными координатами:");
                System.out.println(movie);
            });
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды min_by_coordinates: " + e.getMessage());
        }
    }

}
