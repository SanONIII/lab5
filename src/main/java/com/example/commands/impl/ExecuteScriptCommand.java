package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.managers.impl.CommandManager;
import com.example.managers.impl.InputManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ExecuteScriptCommand implements ParameterizedCommand {
    private final CommandManager commandManager;
    private final InputManager inputManager;
    private static final Set<String> scriptStack = new HashSet<>();

    public ExecuteScriptCommand(CommandManager commandManager, InputManager inputManager) {
        this.commandManager = commandManager;
        this.inputManager = inputManager;
    }

    @Override
    public String description() {
        return "execute_script file_name : считать и исполнить скрипт из указанного файла (без рекурсии)";
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0 || args[0].trim().isEmpty()) {
            System.out.println("Ошибка: необходимо указать имя файла");
            return;
        }

        String fileName = args[0];

        try {
            String canonicalPath = new File(fileName).getCanonicalPath();

            if (scriptStack.contains(canonicalPath)) {
                System.out.println("Обнаружен рекурсивный вызов скрипта: " + canonicalPath);
                return;
            }

            scriptStack.add(canonicalPath);

            System.out.println("Выполнение скрипта: " + canonicalPath);

            Scanner oldScanner = inputManager.getScanner(); // Сохраняем старый сканер
            Scanner scriptScanner = new Scanner(new File(canonicalPath)); // Новый сканер для скрипта
            inputManager.setScanner(scriptScanner); // Переключаем сканер на файл
            inputManager.setInteractive(false); // <-- режим неинтерактивного ввода

            while (scriptScanner.hasNextLine()) {
                String line = scriptScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    System.out.println("> " + line);
                    commandManager.executeCommand(line);
                }
            }

            inputManager.setInteractive(true); // <-- возвращаем интерактив
            inputManager.setScanner(oldScanner); // Возвращаем сканер обратно
            scriptScanner.close();

            System.out.println("Скрипт выполнен: " + canonicalPath);

        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка при обработке скрипта: " + e.getMessage());
        } finally {
            try {
                scriptStack.remove(new File(fileName).getCanonicalPath());
            } catch (IOException ignored) {}
        }
    }
}
