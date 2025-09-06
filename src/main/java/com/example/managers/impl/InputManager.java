package com.example.managers.impl;

import com.example.data.Location;
import com.example.data.Person;
import com.example.managers.CheckIDs;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class InputManager {
    private final CheckIDs checkIDs;
    private Scanner scanner;
    private boolean interactive = true;

    public InputManager(CheckIDs checkIDs) {
        this.checkIDs = checkIDs;
        this.scanner = new Scanner(System.in);
    }

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void setInteractive(boolean interactive) {
        this.interactive = interactive;
    }

    public boolean isInteractive() {
        return interactive;
    }

    private String readLine(String prompt) {
        System.out.println(prompt);
        try {
            if (!scanner.hasNextLine()) {
                if (!interactive) return null;
                System.out.println("\nОбнаружено завершение ввода. Завершаем программу.");
                System.exit(0);
            }
            return scanner.nextLine().trim();
        } catch (NoSuchElementException e) {
            if (!interactive) return null;
            System.out.println("\nОбнаружено завершение ввода. Завершаем программу.");
            System.exit(0);
        }
        return null;
    }

    public String getString(String prompt, boolean nullable) {
        while (true) {
            String input = readLine(prompt);
            if (input == null || (input.isEmpty() && nullable)) {
                return null;
            }
            if (!nullable && input.isEmpty()) {
                System.out.println("Ошибка: поле не может быть пустым.");
                continue;
            }
            return input;
        }
    }

    public <T extends Number & Comparable<T>> T getNumber(String prompt, Class<T> type, T min, T max, boolean nullable) {
        while (true) {
            String input = readLine(prompt);
            if (input == null || (input.isEmpty() && nullable)) {
                return null;
            }
            try {
                T number;
                if (type.equals(Integer.class)) {
                    number = type.cast(Integer.parseInt(input));
                } else if (type.equals(Long.class)) {
                    number = type.cast(Long.parseLong(input));
                } else if (type.equals(Float.class)) {
                    number = type.cast(Float.parseFloat(input));
                } else if (type.equals(Double.class)) {
                    number = type.cast(Double.parseDouble(input));
                } else {
                    throw new IllegalArgumentException("Unsupported number type: " + type.getName());
                }

                if (min != null && number.compareTo(min) < 0) {
                    System.out.println("Ошибка: число должно быть больше или равно " + min);
                    continue;
                }
                if (max != null && number.compareTo(max) > 0) {
                    System.out.println("Ошибка: число должно быть меньше или равно " + max);
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введено не число.");
            }
        }
    }

    public <T extends Enum<T>> T getEnum(String prompt, Class<T> enumClass) {
        while (true) {
            String input = readLine(prompt);
            if (input == null) return null;
            try {
                return Enum.valueOf(enumClass, input.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: некорректное значение. Допустимые значения:");
                for (T constant : enumClass.getEnumConstants()) {
                    System.out.println("- " + constant.name());
                }
            }
        }
    }

    public Location getLocation() {
        long x = getNumber("Введите координату X для локации:", Long.class, null, null, false);
        Float y = getNumber("Введите координату Y для локации:", Float.class, null, null, false);
        float z = getNumber("Введите координату Z для локации:", Float.class, null, null, false);
        String name = getString("Введите название локации:", false);
        return new Location(x, y, z, name);
    }

    public Person getPerson(String prompt) {
        if (prompt != null && !prompt.isEmpty()) {
            System.out.println(prompt);
        }

        String name = getString("Введите имя оператора:", false);
        Integer weight = getNumber("Введите вес оператора:", Integer.class, 1, null, false);

        String passportID;
        while (true) {
            String passportIDInput = getString("Введите уникальный паспортный ID (от 8 до 23 символов) или оставьте пустым:", true);
            if (passportIDInput == null || (checkIDs.checkIDs(passportIDInput) && passportIDInput.length() >= 8 && passportIDInput.length() <= 23)) {
                passportID = passportIDInput;
                checkIDs.registerID(passportID);
                break;
            } else if (!checkIDs.checkIDs(passportIDInput)) {
                System.out.println("Кажется вы ввели неуникальный ID");
            } else {
                System.out.println("ID должен быть длиной от 8 до 23 символов");
            }
        }

        Location location = getLocation();

        return new Person(name, weight, passportID, location);
    }
}
