package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.dao.UserDAO;

public class RegisterCommand implements ParameterizedCommand {
    private final UserDAO userDAO;

    public RegisterCommand(UserDAO userDAO) { // ← вот это нужно добавить
        this.userDAO = userDAO;
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: register <username> <password>");
            return;
        }

        String username = args[0];
        String password = args[1];

        boolean success = userDAO.register(username, password);
        if (success) {
            System.out.println("Регистрация успешна.");
        } else {
            System.out.println("Пользователь с таким именем уже существует.");
        }
    }

    @Override
    public String description() {
        return "Регистрация нового пользователя: register <username> <password>";
    }
}
