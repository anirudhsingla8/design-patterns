package com.learning.patterns.command;

/**
 * COMMAND PATTERN - Command Interface
 * 
 * The Command pattern encapsulates a request as an object, thereby allowing
 * you to parameterize clients with different requests, queue operations,
 * and support undo operations.
 * 
 * Real-world example: Smart Home Control System
 * 
 * Benefits:
 * - Decouples sender from receiver
 * - Allows undo/redo operations
 * - Enables logging and queuing of requests
 * - Supports macro commands (composite commands)
 */
public interface Command {
    /**
     * Execute the command
     */
    void execute();
    
    /**
     * Undo the command
     */
    void undo();
    
    /**
     * Get description of the command for logging
     */
    String getDescription();
}
