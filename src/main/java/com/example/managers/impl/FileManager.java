package com.example.managers.impl;

import com.example.data.*;
import com.example.managers.Saveable;
import org.apache.commons.csv.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.LinkedList;

public class FileManager implements Saveable {
    private final String filePath;

    public FileManager() {
        this.filePath = System.getenv("FILE_PATH");
    }

    @Override
    public void saveCollection(LinkedList<Movie> collection) {
        if (filePath == null) {
            System.out.println(" Переменная окружения FILE_PATH не установлена");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT);

            for (Movie movie : collection) {
                printer.printRecord(serializeMovie(movie));
            }

            printer.flush();
            System.out.println(" Коллекция успешно сохранена в файл: " + filePath);
        } catch (IOException e) {
            System.out.println(" Ошибка при сохранении файла: " + e.getMessage());
        }
    }

    @Override
    public LinkedList<Movie> load() {
        LinkedList<Movie> collection = new LinkedList<>();

        if (filePath == null) {
            System.out.println(" The FILE_PATH environment variable is not set");
            return collection;
        }

        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println(" Файл коллекции не найден. Начинаем с пустой коллекции.");
            return collection;
        }

        long maxId = 0;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.parse(reader);

            for (CSVRecord record : records) {
                if (record.size() < 16) continue;

                try {
                    long id = Long.parseLong(record.get(0));
                    String name = record.get(1);
                    int x = Integer.parseInt(record.get(2));
                    long y = Long.parseLong(record.get(3));

                    long millis = (long) Double.parseDouble(record.get(4));
                    Date creationDate = new Date(millis);

                    int oscarsCount = Integer.parseInt(record.get(5));
                    double totalBoxOffice = Double.parseDouble(record.get(6));
                    Double usaBoxOffice = record.get(7).isBlank() ? null : Double.parseDouble(record.get(7));

                    MpaaRating rating = MpaaRating.valueOf(record.get(8));

                    String operatorName = record.get(9);
                    int operatorWeight = Integer.parseInt(record.get(10));
                    String passportID = record.get(11).equals("null") || record.get(11).isBlank() ? null : record.get(11);

                    long locX = Long.parseLong(record.get(12));
                    float locY = Float.parseFloat(record.get(13));
                    float locZ = Float.parseFloat(record.get(14));
                    String locName = record.get(15);

                    Movie movie = new Movie(
                            id,
                            name,
                            new Coordinates(x, y),
                            creationDate,
                            oscarsCount,
                            totalBoxOffice,
                            usaBoxOffice,
                            rating,
                            new Person(operatorName, operatorWeight, passportID, new Location(locX, locY, locZ, locName))
                    );

                    collection.add(movie);

                    if (id > maxId) maxId = id;

                } catch (Exception e) {
                    System.out.println(" Ошибка при разборе строки: " + record);
                    System.out.println("   Причина: " + e.getMessage());
                }
            }

            Movie.updateIdGenerator(maxId + 1);
            System.out.println(" Коллекция успешно загружена из файла: " + filePath);

        } catch (IOException e) {
            System.out.println(" Ошибка при чтении файла: " + e.getMessage());
        }

        return collection;
    }

    private String[] serializeMovie(Movie movie) {
        return new String[]{
                String.valueOf(movie.getId()),
                movie.getName(),
                String.valueOf(movie.getCoordinates().getX()),
                String.valueOf(movie.getCoordinates().getY()),
                String.valueOf(movie.getCreationDate().getTime()),
                String.valueOf(movie.getOscarsCount()),
                String.valueOf(movie.getTotalBoxOffice()),
                movie.getUsaBoxOffice() == null ? "" : String.valueOf(movie.getUsaBoxOffice()),
                movie.getMpaaRating().name(),
                movie.getOperator().getName(),
                String.valueOf(movie.getOperator().getWeight()),
                movie.getOperator().getPassportID() == null ? "null" : movie.getOperator().getPassportID(),
                String.valueOf(movie.getOperator().getLocation().getX()),
                String.valueOf(movie.getOperator().getLocation().getY()),
                String.valueOf(movie.getOperator().getLocation().getZ()),
                movie.getOperator().getLocation().getName()
        };
    }
}
