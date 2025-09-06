package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.MoviesDAO;

import java.util.List;

public class PrintFieldAscendingTotalBoxOfficeCommand implements ParameterlessCommand {
    private final MoviesDAO moviesDAO;

    public PrintFieldAscendingTotalBoxOfficeCommand(MoviesDAO moviesDAO) {
        this.moviesDAO = moviesDAO;
    }

    @Override
    public String description() {
        return "print_field_ascending_total_box_office : вывести значения поля totalBoxOffice всех элементов в порядке возрастания";
    }

    @Override
    public void execute() {
        try {
            List<Double> sortedBoxOffices = moviesDAO.fetchTotalBoxOfficesAscending();
            if (sortedBoxOffices.isEmpty()) {
                System.out.println("В базе нет фильмов для отображения.");
                return;
            }

            System.out.println("Значения поля totalBoxOffice в порядке возрастания:");
            sortedBoxOffices.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Ошибка при получении totalBoxOffice из базы: " + e.getMessage());
        }
    }
}
