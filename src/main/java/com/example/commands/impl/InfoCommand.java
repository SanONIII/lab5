package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;

public class InfoCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;

    public InfoCommand(MoviesDAO moviesDAO) {
        this.moviesDAO = moviesDAO;
    }

    @Override
    public String description() {
        return "info : вывести информацию о коллекции (тип, размер и др.)";
    }

    @Override
    public void execute() {
        try {
            int collectionSize = moviesDAO.countAllMovies();
            System.out.println("Информация о коллекции:");
            System.out.println("Тип коллекции: SQL-backed LinkedList<Movie>");
            System.out.println("Количество элементов в коллекции: " + collectionSize);
            System.out.println("Состояние коллекции: " + (collectionSize > 0 ? "Не пуста" : "Пустая"));
        } catch (Exception e) {
            System.out.println("Ошибка при получении информации о коллекции: " + e.getMessage());
        }
    }
}
