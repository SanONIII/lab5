package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.dao.UserDAO;

public class LogoutCommand implements ParameterlessCommand {
    private final UserDAO userDAO;

    public LogoutCommand(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Override
    public void execute() {
        if (!userDAO.isLoggedIn()) {
            System.out.println("Вы не авторизованы.");
            return;
        }

        String username = userDAO.getCurrentUser().getUsername();
        userDAO.logout();
        System.out.println("Пользователь '" + username + "' вышел из системы.");
    }

    @Override
    public String description() {
        return "logout : завершить текущую сессию пользователя";
    }
}
