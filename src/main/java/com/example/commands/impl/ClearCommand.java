package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;
import com.example.dao.UserDAO;

public class ClearCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;
    private final UserDAO userDAO;

    public ClearCommand(MoviesDAO moviesDAO, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "clear : удалить все элементы коллекции, принадлежащие текущему пользователю";
    }

    @Override
    public void execute() {
        if (userDAO.getCurrentUser() == null) {
            System.out.println("Ошибка: пользователь не авторизован.");
            return;
        }

        try {
            int deleted = moviesDAO.clearByUser(userDAO.getCurrentUser().getId());
            if (deleted == 0) {
                System.out.println("У вас не было фильмов для удаления.");
            } else {
                System.out.println("Удалено фильмов: " + deleted);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении фильмов: " + e.getMessage());
        }
    }
}
