package com.example.commands.impl;

import com.example.commands.ParameterizedCommand;
import com.example.dao.UserDAO;
import com.example.model.User;

public class LoginCommand implements ParameterizedCommand {
    private final UserDAO userDAO;

    public LoginCommand(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: login <username> <password>");
            return;
        }

        String username = args[0];
        String passwordHash = args[1];

        User user = userDAO.login(username, passwordHash);
        if (user != null) {
            System.out.println("Вход выполнен как " + user.getUsername());
        } else {
            System.out.println("Ошибка: неверное имя пользователя или пароль");
        }
    }

    @Override
    public String description() {
        return "Авторизация пользователя: login <username> <password>";
    }
}
