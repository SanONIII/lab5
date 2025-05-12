package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.data.Movie;
import com.example.managers.CollectionGettable;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PrintFieldAscendingTotalBoxOfficeCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGetter;

    public PrintFieldAscendingTotalBoxOfficeCommand(CollectionGettable collectionGetter) {
        this.collectionGetter = collectionGetter;
    }

    @Override
    public String description() {
        return "print_field_ascending_total_box_office : вывести значения поля totalBoxOffice всех элементов в порядке возрастания";
    }

    @Override
    public void execute() {
        try {
            List<Double> sortedBoxOffices = collectionGetter.getCollection().stream()
                    .map(Movie::getTotalBoxOffice)
                    .sorted(Comparator.naturalOrder())
                    .collect(Collectors.toList());

            if (sortedBoxOffices.isEmpty()) {
                System.out.println("Коллекция пуста. Нет данных для отображения.");
                return;
            }

            System.out.println("Значения поля totalBoxOffice в порядке возрастания:");
            sortedBoxOffices.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Ошибка при сортировке и выводе totalBoxOffice: " + e.getMessage());
        }
    }

}
