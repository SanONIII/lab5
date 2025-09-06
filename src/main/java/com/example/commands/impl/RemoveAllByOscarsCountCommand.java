package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.dao.MoviesDAO;
import com.example.dao.UserDAO;

public class RemoveAllByOscarsCountCommand implements ParameterizedCommand {
    private final MoviesDAO moviesDAO;
    private final UserDAO userDAO;

    public RemoveAllByOscarsCountCommand(MoviesDAO moviesDAO, UserDAO userDAO) {
        this.moviesDAO = moviesDAO;
        this.userDAO = userDAO;
    }

    @Override
    public String description() {
        return "remove_all_by_oscars_count oscarsCount : удалить из БД все фильмы пользователя с заданным количеством Оскаров";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 1) {
            System.out.println("Ошибка: необходимо указать ровно одно значение — количество Оскаров.");
            return;
        }

        int targetCount;
        try {
            targetCount = Integer.parseInt(args[0]);
            if (targetCount <= 0) {
                System.out.println("Ошибка: количество Оскаров должно быть больше 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргумент должен быть целым числом.");
            return;
        }

        try {
            long userId = userDAO.getCurrentUser().getId();
            int removed = moviesDAO.removeAllByOscarsCount(userId, targetCount);

            if (removed > 0) {
                System.out.println("Удалено фильмов: " + removed);
            } else {
                System.out.println("Нет фильмов с заданным количеством Оскаров.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при удалении фильмов: " + e.getMessage());
        }
    }
}
