package com.example.commands;

public interface ParameterizedCommand extends Command {
    void execute(String[] args);
}
