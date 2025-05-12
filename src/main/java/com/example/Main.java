package com.example;

import com.example.commands.Command;
import com.example.commands.impl.*;
import com.example.data.Movie;
import com.example.managers.impl.*;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main( String[] args ) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        LinkedList<Movie> collection = new LinkedList<>();
        HashMap<String, Command> commands = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        CommandManager commandManager = new CommandManager(commands);
        CollectionManager collectionManager = new CollectionManager(collection, null);
        InputManager inputManager = new InputManager(collectionManager);
        collectionManager.setInputManager(inputManager);
        FileManager fileManager = new FileManager();
        collectionManager.getCollection();

        commandManager.register("info", new InfoCommand(collectionManager));
        commandManager.register("add", new AddCommand(collectionManager, collectionManager));
        commandManager.register("update", new UpdateCommand(collectionManager, collectionManager));
        commandManager.register("show", new ShowCommand(collectionManager));
        commandManager.register("clear", new ClearCommand(collectionManager));
        commandManager.register("help", new HelpCommand(commandManager));
        commandManager.register("exit", new ExitCommand(collectionManager));
        commandManager.register("save", new SaveCommand(collectionManager, fileManager));
        commandManager.register("remove_by_id", new RemoveByIdCommand(collectionManager));
        commandManager.register("min_by_coordinates", new MinByCoordinatesCommand(collectionManager));
        commandManager.register("remove_lower", new RemoveLowerCommand(collectionManager, collectionManager));
        commandManager.register("remove_greater", new RemoveGreaterCommand(collectionManager, collectionManager));
        commandManager.register("remove_all_by_oscars_count", new RemoveAllByOscarsCountCommand(collectionManager));
        commandManager.register("print_field_ascending_total_box_office", new PrintFieldAscendingTotalBoxOfficeCommand(collectionManager));
        commandManager.register("execute_script", new ExecuteScriptCommand(commandManager,inputManager));
        commandManager.register("add_if_min", new AddIfMinCommand(collectionManager, collectionManager));


        System.out.println("Добро пожаловать! Введите команду: ");
        while (true) {
            try {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    System.out.println("\nОбнаружено завершение ввода. Программа завершена.");
                    break;
                }
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    input = null;
                }
                commandManager.executeCommand(input);
                if (input != null && input.equals("exit")) {
                    break;
                }
            } catch (NoSuchElementException | IllegalStateException e) {
                System.out.println("\nОбнаружено завершение ввода. Программа завершена.");
                break;
            }
        }
        scanner.close();

    }
}
