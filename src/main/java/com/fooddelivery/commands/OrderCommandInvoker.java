package com.fooddelivery.commands;

import java.util.Stack;

public class OrderCommandInvoker {
    private Stack<OrderCommand> commandHistory = new Stack<>();

    public void executeCommand(OrderCommand command) {
        command.execute();
        commandHistory.push(command);
    }

    public void undoLastCommand() {
        if (!commandHistory.isEmpty()) {
            OrderCommand command = commandHistory.pop();
            command.undo();
        } else {
            System.out.println("No commands to undo!");
        }
    }

    public void showHistory() {
        System.out.println("\n--- Command History ---");
        if (commandHistory.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < commandHistory.size(); i++) {
                System.out.println((i + 1) + ". " + commandHistory.get(i).getDescription());
            }
        }
        System.out.println();
    }
}
