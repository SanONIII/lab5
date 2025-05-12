package com.example.commands.impl;

import com.example.commands.Command;
import com.example.commands.ParameterlessCommand;
import com.example.managers.impl.CommandManager;
import java.util.Map;

public class HelpCommand implements ParameterlessCommand {
    private final CommandManager commandManager;

    public HelpCommand(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    @Override
    public String description() {
        return "help : вывести справку по доступным командам";
    }

    @Override
    public void execute() {
        try {
            System.out.println("Список доступных команд:");
            for (Map.Entry<String, Command> entry : commandManager.getCommands().entrySet()) {
                String name = entry.getKey();
                String desc = entry.getValue().description();
                System.out.printf("  %s : %s%n", name, desc);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при выводе справки: " + e.getMessage());
        }
    }

}
