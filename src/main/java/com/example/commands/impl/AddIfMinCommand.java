package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.data.Movie;
import com.example.managers.Creatable;
import com.example.dao.UserDAO;

public class AddIfMinCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;
    private final Creatable creatable;
    private final UserDAO userDAO;

    public AddIfMinCommand(MoviesDAO moviesDAO, Creatable creatable, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.creatable = creatable;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "add_if_min {element} : добавить новый элемент в коллекцию, если он меньше минимального (по сравнению с элементами в БД)";
    }

    @Override
    public void execute() {
        try {
            Movie newMovie = creatable.createElement();
            Movie minMovie = moviesDAO.findMinMovie();

            if (minMovie == null || newMovie.compareTo(minMovie) < 0) {
                Movie saved = moviesDAO.save(newMovie, userDAO.getCurrentUser().getId());
                if (saved != null) {
                    System.out.println("Элемент успешно добавлен в базу данных, так как он минимален.");
                } else {
                    System.out.println("Ошибка при сохранении элемента.");
                }
            } else {
                System.out.println("Элемент не был добавлен, так как он не минимален.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при выполнении команды add_if_min: " + e.getMessage());
        }
    }
}
