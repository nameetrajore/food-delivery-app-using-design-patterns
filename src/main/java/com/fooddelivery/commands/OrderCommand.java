package com.fooddelivery.commands;

public interface OrderCommand {
    void execute();
    void undo();
    String getDescription();
}
