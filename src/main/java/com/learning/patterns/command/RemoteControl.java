package com.learning.patterns.command;

import java.util.Stack;

/**
 * Invoker class - The remote control that invokes commands
 * Demonstrates the Command pattern with undo functionality
 */
public class RemoteControl {
    private Command[] onCommands;
    private Command[] offCommands;
    private Stack<Command> commandHistory;
    private static final int SLOTS = 7;
    
    public RemoteControl() {
        onCommands = new Command[SLOTS];
        offCommands = new Command[SLOTS];
        commandHistory = new Stack<>();
        
        // Initialize with no-op commands
        Command noCommand = new NoCommand();
        for (int i = 0; i < SLOTS; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
    }
    
    /**
     * Set commands for a specific slot
     */
    public void setCommand(int slot, Command onCommand, Command offCommand) {
        if (slot >= 0 && slot < SLOTS) {
            onCommands[slot] = onCommand;
            offCommands[slot] = offCommand;
        }
    }
    
    /**
     * Press the ON button for a slot
     */
    public void onButtonPressed(int slot) {
        if (slot >= 0 && slot < SLOTS) {
            onCommands[slot].execute();
            commandHistory.push(onCommands[slot]);
            System.out.println("Executed: " + onCommands[slot].getDescription());
        }
    }
    
    /**
     * Press the OFF button for a slot
     */
    public void offButtonPressed(int slot) {
        if (slot >= 0 && slot < SLOTS) {
            offCommands[slot].execute();
            commandHistory.push(offCommands[slot]);
            System.out.println("Executed: " + offCommands[slot].getDescription());
        }
    }
    
    /**
     * Undo the last command
     */
    public void undoButtonPressed() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            lastCommand.undo();
            System.out.println("Undone: " + lastCommand.getDescription());
        } else {
            System.out.println("Nothing to undo");
        }
    }
    
    /**
     * Display remote control status
     */
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n------ Remote Control ------\n");
        for (int i = 0; i < onCommands.length; i++) {
            stringBuilder.append("[slot " + i + "] " + 
                onCommands[i].getDescription() + " | " + 
                offCommands[i].getDescription() + "\n");
        }
        return stringBuilder.toString();
    }
    
    /**
     * No-op command for empty slots
     */
    private static class NoCommand implements Command {
        @Override
        public void execute() {
            // Do nothing
        }
        
        @Override
        public void undo() {
            // Do nothing
        }
        
        @Override
        public String getDescription() {
            return "Empty";
        }
    }
}
