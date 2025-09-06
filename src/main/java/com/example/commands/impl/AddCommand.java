package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.dao.UserDAO;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;
import com.example.model.User;

public class AddCommand implements ParameterlessCommand {
    private final Creatable creatable;
    private final CollectionGettable collectionGettable;
    private final MoviesDAO moviesDAO;
    private final UserDAO userDAO;

    public AddCommand(Creatable creatable, CollectionGettable collectionGettable,
                      MoviesDAO moviesDAO, UserDAO userDAO) {
        this.creatable = creatable;
        this.collectionGettable = collectionGettable;
        this.moviesDAO = moviesDAO;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "add {element} : добавить новый элемент в коллекцию и базу данных";
    }

    @Override
    public void execute() {
        try {
            User currentUser = userDAO.getCurrentUser();
            if (currentUser == null) {
                System.out.println("Ошибка: пользователь не авторизован.");
                return;
            }

            Movie movie = creatable.createElement();
            Movie savedMovie = moviesDAO.save(movie, currentUser.getId());

            if (savedMovie != null) {
                collectionGettable.getCollection().add(savedMovie);
                System.out.println("Фильм успешно добавлен и сохранён в базу данных.");
            } else {
                System.out.println("Ошибка при сохранении фильма в базу данных.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании элемента: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неизвестная ошибка: " + e.getMessage());
        }
    }
}
