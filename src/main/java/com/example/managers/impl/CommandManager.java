package com.example.managers.impl;

import com.example.commands.Command;
import com.example.commands.ParameterizedCommand;
import com.example.commands.ParameterlessCommand;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class CommandManager {
    private final HashMap<String, Command> commands;
    private final Supplier<Boolean> isLoggedInSupplier;

    public CommandManager(HashMap<String, Command> commands, Supplier<Boolean> isLoggedInSupplier) {
        this.commands = commands;
        this.isLoggedInSupplier = isLoggedInSupplier;
    }

    public void register(String name, Command command) {
        commands.put(name, command);
    }

    public void executeCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Пожалуйста, введите команду");
            return;
        }

        String[] parts = input.trim().split("\\s+", 2);
        String commandName = parts[0];
        String[] args = parts.length > 1 ? parts[1].trim().split("\\s+") : new String[0];

        Command command = commands.get(commandName);

        if (command == null) {
            System.out.println("Неизвестная команда: " + commandName);
            return;
        }

        if (!isLoggedInSupplier.get()
                && !Set.of("login", "register", "help", "exit").contains(commandName)) {
            System.out.println("Ошибка: вы должны войти в систему.");
            return;
        }

        if (command instanceof ParameterizedCommand) {
            ((ParameterizedCommand) command).execute(args);
        } else if (command instanceof ParameterlessCommand) {
            ((ParameterlessCommand) command).execute();
        } else {
            System.out.println("Ошибка: команда не может быть выполнена");
        }
    }

    public Map<String, Command> getCommands() {
        return commands;
    }
}
