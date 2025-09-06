package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.data.Movie;

public class MinByCoordinatesCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;

    public MinByCoordinatesCommand(MoviesDAO moviesDAO) {
        this.moviesDAO = moviesDAO;
    }

    @Override
    public String description() {
        return "min_by_coordinates : вывести фильм с минимальными координатами (по X, затем по Y)";
    }

    @Override
    public void execute() {
        try {
            Movie minMovie = moviesDAO.findMinByCoordinates();
            if (minMovie != null) {
                System.out.println("Фильм с минимальными координатами:");
                System.out.println(minMovie);
            } else {
                System.out.println("Коллекция пуста.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды min_by_coordinates: " + e.getMessage());
        }
    }
}
