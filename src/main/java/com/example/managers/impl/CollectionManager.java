package com.example.managers.impl;

import com.example.data.*;
import com.example.managers.CheckIDs;
import com.example.managers.CollectionGettable;
import com.example.managers.Creatable;

import java.util.Date;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CollectionManager implements Creatable, CheckIDs, CollectionGettable {
    private final LinkedList<Movie> collection;
    private InputManager inputManager;
    private final Date initializationDate;
    private final Set<String> usedIDs = new HashSet<>();
    private final Set<Long> usedMovieIds = new HashSet<>();
    private final FileManager fileManager = new FileManager();
    private boolean loaded = false;

    public CollectionManager(LinkedList<Movie> collection, InputManager inputManager) {
        this.collection = collection;
        this.inputManager = inputManager;
        this.initializationDate = new Date();
        ensureLoaded();
    }

    public InputManager getInputManager() {
        return inputManager;
    }

    @Override
    public LinkedList<Movie> getCollection() {
        ensureLoaded();
        return collection;
    }

    public Date getInitializationDate() {
        return initializationDate;
    }

    @Override
    public boolean checkIDs(String passportID) {
        return !usedIDs.contains(passportID);
    }

    @Override
    public void registerID(String passportID) {
        usedIDs.add(passportID);
    }

    public void setInputManager(InputManager inputManager) {
        this.inputManager = inputManager;
    }

    public Movie createPredefinedElement() {
        Coordinates coordinates = new Coordinates(1, 1L);
        Location location = new Location(1, 2f, 3f, "StaticLocation");
        String passportID = "STATIC" + System.nanoTime();
        Person operator = new Person("StaticName", 70, passportID, location);
        registerID(passportID);
        return new Movie("StaticMovie", coordinates, 2, 1000.0, 500.0, MpaaRating.PG, operator);
    }

    @Override
    public Movie createElement() {
        String name = inputManager.getString("Введите имя:", false);
        Integer x = inputManager.getNumber("Введите координату x:", Integer.class, null, null, false);
        long y = inputManager.getNumber("Введите координату y: ", Long.class, null, null, false);
        Coordinates coordinates = new Coordinates(x, y);

        Integer oscarsCount = inputManager.getNumber("Введите количество оскаров", Integer.class, 0, null, false);
        double totalBoxOffice = inputManager.getNumber("Введите общие кассовые сборы:", Double.class, 0D, null, false);
        Double usaBoxOffice = inputManager.getNumber("Сборы в США:", Double.class, 0D, null, true);
        MpaaRating mpaaRating = inputManager.getEnum("Введите МПАА рейтинг. Доступные значения: ", MpaaRating.class);
        Person person = inputManager.getPerson("Введите информацию о персоне:");

        return new Movie(name, coordinates, oscarsCount, totalBoxOffice, usaBoxOffice, mpaaRating, person);
    }

    public Movie createElementFromArgs(Map<String, String> args) {
        try {
            String name = args.get("name");
            Integer x = Integer.parseInt(args.get("x"));
            Long y = Long.parseLong(args.get("y"));
            Coordinates coordinates = new Coordinates(x, y);

            Integer oscarsCount = Integer.parseInt(args.get("oscarsCount"));
            Double totalBoxOffice = Double.parseDouble(args.get("totalBoxOffice"));
            Double usaBoxOffice = args.get("usaBoxOffice") != null ? Double.parseDouble(args.get("usaBoxOffice")) : null;
            MpaaRating mpaaRating = MpaaRating.valueOf(args.get("mpaaRating"));

            String operatorName = args.get("operatorName");
            Integer weight = Integer.parseInt(args.get("weight"));
            String passportID = args.get("passportID");
            if (passportID != null && (passportID.length() < 8 || passportID.length() > 23 || !checkIDs(passportID))) {
                throw new IllegalArgumentException("Недопустимый паспортный ID");
            }
            registerID(passportID);

            long locX = Long.parseLong(args.get("locX"));
            Float locY = Float.parseFloat(args.get("locY"));
            float locZ = Float.parseFloat(args.get("locZ"));
            String locName = args.get("locName");
            Location location = new Location(locX, locY, locZ, locName);

            Person operator = new Person(operatorName, weight, passportID, location);
            return new Movie(name, coordinates, oscarsCount, totalBoxOffice, usaBoxOffice, mpaaRating, operator);
        } catch (Exception e) {
            throw new IllegalArgumentException("Ошибка при создании элемента из аргументов: " + e.getMessage());
        }
    }

    private void ensureLoaded() {
        if (!loaded) {
            LinkedList<Movie> loadedCollection = fileManager.load();
            collection.clear();

            long maxId = 0;
            for (Movie movie : loadedCollection) {
                if (usedMovieIds.contains(movie.getId())) {
                    System.out.println(" Пропущен элемент с неуникальным id: " + movie.getId());
                    continue;
                }
                usedMovieIds.add(movie.getId());
                collection.add(movie);
                registerID(movie.getOperator().getPassportID());

                if (movie.getId() > maxId) {
                    maxId = movie.getId();
                }
            }

            Movie.updateIdGenerator(maxId + 1);
            loaded = true;
        }
    }
}
