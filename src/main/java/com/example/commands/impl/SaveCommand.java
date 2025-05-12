package com.example.commands.impl;

import com.example.commands.ParameterlessCommand;
import com.example.managers.CollectionGettable;
import com.example.managers.Saveable;
import com.example.managers.impl.CollectionManager;
import java.io.IOException;

public class SaveCommand implements ParameterlessCommand {
    private final CollectionGettable collectionGettable;
    private final Saveable saveable;

    public SaveCommand(CollectionManager collectionManager, Saveable saveable) {
        this.collectionGettable = collectionManager;
        this.saveable = saveable;
    }

    @Override
    public String description() {
        return "save : сохранить коллекцию в файл";
    }

    @Override
    public void execute() {
        try {
            saveable.saveCollection(collectionGettable.getCollection());
            System.out.println("Коллекция успешно сохранена.");
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении коллекции: " + e.getMessage());
        }
    }

}
