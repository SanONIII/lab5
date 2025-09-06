package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.data.Movie;
import com.example.managers.Creatable;
import com.example.dao.UserDAO;

import java.util.List;

public class RemoveGreaterCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;
    private final Creatable creatable;
    private final UserDAO userDAO;

    public RemoveGreaterCommand(MoviesDAO moviesDAO, Creatable creatable, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.creatable = creatable;
        this.userDAO = userDAO;
    }

    @Override
    public void execute() {
        try {
            Movie referenceMovie = creatable.createElement();
            if (referenceMovie == null) {
                System.out.println("Ошибка: не удалось создать опорный элемент.");
                return;
            }

            long userId = userDAO.getCurrentUser().getId();
            List<Movie> userMovies = moviesDAO.fetchAllByUser(userId);

            int removed = 0;
            for (Movie m : userMovies) {
                if (m.compareTo(referenceMovie) > 0) {
                    if (moviesDAO.deleteByIdAndUser(m.getId(), userId)) {
                        removed++;
                    }
                }
            }

            if (removed > 0) {
                System.out.println("Удалено фильмов, превышающих заданный: " + removed);
            } else {
                System.out.println("Нет фильмов, превышающих заданный.");
            }

        } catch (Exception e) {
            System.out.println("Ошибка при удалении элементов: " + e.getMessage());
        }
    }

    @Override
    public String description() {
        return "remove_greater {element} : удалить из БД все элементы, превышающие заданный (принадлежащие пользователю)";
    }
}
