package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.dao.MoviesDAO;
import com.example.dao.UserDAO;

public class RemoveByIdCommand implements ParameterizedCommand {
    private final MoviesDAO moviesDAO;
    private final UserDAO userDAO;

    public RemoveByIdCommand(MoviesDAO moviesDAO, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "remove_by_id id : удалить элемент из базы данных по его id (принадлежащий текущему пользователю)";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Ошибка: необходимо указать команду и ID (например, remove_by_id 5).");
            return;
        }

        String argument = args[1];
        if (argument == null || argument.trim().isEmpty()) {
            System.out.println("Ошибка: ID не может быть пустым.");
            return;
        }

        try {
            long id = Long.parseLong(argument.trim());
            long userId = userDAO.getCurrentUser().getId();
            boolean success = moviesDAO.removeById(id, userId);

            if (success) {
                System.out.println("Элемент с ID " + id + " успешно удалён.");
            } else {
                System.out.println("Элемент с таким ID не найден или не принадлежит вам.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        } catch (Exception e) {
            System.out.println("Произошла ошибка при удалении элемента: " + e.getMessage());
        }
    }
}
