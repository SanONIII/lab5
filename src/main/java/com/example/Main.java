package com.example;

import com.example.commands.Command;
import com.example.commands.impl.*;
import com.example.dao.MoviesDAO;
import com.example.dao.UserDAO;
import com.example.data.Movie;
import com.example.db.DBConnector;
import com.example.db.SchemaBootstrapper;
import com.example.managers.impl.*;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        SchemaBootstrapper.bootstrap();

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("lab5PU");
        UserDAO userDAO = new UserDAO(emf);

        Connection connection;
        try {
            connection = DBConnector.getConnection();
            System.out.println("Установлено JDBC-подключение к базе данных!");
        } catch (Exception e) {
            System.err.println("Ошибка при подключении к базе: " + e.getMessage());
            return;
        }

        MoviesDAO moviesDAO = new MoviesDAO(connection);

        LinkedList<Movie> collection = new LinkedList<>();
        HashMap<String, Command> commands = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        CollectionManager collectionManager = new CollectionManager(collection, null);
        InputManager inputManager = new InputManager(collectionManager);
        collectionManager.setInputManager(inputManager);
        FileManager fileManager = new FileManager();

        // Здесь передаётся ссылка на метод userDAO::isLoggedIn вместо переменной currentUser
        CommandManager commandManager = new CommandManager(commands, userDAO::isLoggedIn);

        // Команды, не требующие авторизации
        commandManager.register("login", new LoginCommand(userDAO));
        commandManager.register("register", new RegisterCommand(userDAO));
        commandManager.register("logout", new LogoutCommand(userDAO));
        commandManager.register("help", new HelpCommand(commandManager));
        commandManager.register("exit", new ExitCommand(collectionManager));

        // Команды, требующие авторизации
        commandManager.register("info", new InfoCommand(moviesDAO));
        commandManager.register("add", new AddCommand(collectionManager, collectionManager, moviesDAO, userDAO));
        commandManager.register("update", new UpdateCommand(collectionManager, collectionManager));
        commandManager.register("show", new ShowCommand(collectionManager));
        commandManager.register("clear", new ClearCommand(moviesDAO, userDAO));
        commandManager.register("save", new SaveCommand(collectionManager, fileManager));
        commandManager.register("remove_by_id", new RemoveByIdCommand(moviesDAO, userDAO));
        commandManager.register("min_by_coordinates", new MinByCoordinatesCommand(moviesDAO));
        commandManager.register("remove_lower", new RemoveLowerCommand(moviesDAO, collectionManager, userDAO));
        commandManager.register("remove_greater", new RemoveGreaterCommand(moviesDAO, collectionManager, userDAO));
        commandManager.register("remove_all_by_oscars_count", new RemoveAllByOscarsCountCommand(moviesDAO, userDAO));
        commandManager.register("print_field_ascending_total_box_office", new PrintFieldAscendingTotalBoxOfficeCommand(moviesDAO));
        commandManager.register("execute_script", new ExecuteScriptCommand(commandManager, inputManager));
        commandManager.register("add_if_min", new AddIfMinCommand(moviesDAO, collectionManager, userDAO));

        // Главный цикл
        System.out.println("Добро пожаловать! Используйте login/register для начала.");
        while (true) {
            try {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    System.out.println("\nОбнаружено завершение ввода. Программа завершена.");
                    break;
                }
                String input = scanner.nextLine().trim();
                if (!input.isEmpty()) {
                    commandManager.executeCommand(input);
                }
            } catch (NoSuchElementException | IllegalStateException e) {
                System.out.println("\nОбнаружено завершение ввода. Программа завершена.");
                break;
            }
        }

        scanner.close();
    }
}
