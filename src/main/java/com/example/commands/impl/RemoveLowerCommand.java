package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.data.Movie;
import com.example.managers.Creatable;
import com.example.model.User;
import com.example.dao.UserDAO;

import java.util.List;

public class RemoveLowerCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;
    private final Creatable creatable;
    private final UserDAO userDAO;

    public RemoveLowerCommand(MoviesDAO moviesDAO, Creatable creatable, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.creatable = creatable;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "remove_lower {element} : удалить из коллекции все элементы, меньшие, чем заданный";
    }

    @Override
    public void execute() {
        User user = userDAO.getCurrentUser();
        if (user == null) {
            System.out.println("Ошибка: пользователь не авторизован.");
            return;
        }

        try {
            Movie reference = creatable.createElement();
            if (reference == null) {
                System.out.println("Ошибка: не удалось создать опорный элемент.");
                return;
            }

            List<Movie> userMovies = moviesDAO.fetchAllByUser(user.getId());
            int deletedCount = 0;

            for (Movie movie : userMovies) {
                if (movie.compareTo(reference) < 0) {
                    boolean success = moviesDAO.deleteByIdAndUser(movie.getId(), user.getId());
                    if (success) deletedCount++;
                }
            }

            if (deletedCount > 0) {
                System.out.println("Удалено элементов: " + deletedCount);
            } else {
                System.out.println("Нет элементов, меньших заданного.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении: " + e.getMessage());
        }
    }
}
