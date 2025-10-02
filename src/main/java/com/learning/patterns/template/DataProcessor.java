package com.learning.patterns.template;

/**
 * TEMPLATE METHOD PATTERN - Abstract Class
 * 
 * The Template Method pattern defines the skeleton of an algorithm in a base class,
 * letting subclasses override specific steps without changing the algorithm's structure.
 * 
 * Real-world example: Processing different types of data files
 * 
 * Benefits:
 * - Code reuse: Common code is in the abstract class
 * - Control: Parent class controls the overall process
 * - Flexibility: Subclasses can override specific steps
 */
public abstract class DataProcessor {
    
    /**
     * Template method - defines the algorithm structure
     * This method is final to prevent subclasses from changing the algorithm
     */
    public final void process() {
        readData();
        processData();
        if (isValidationRequired()) {
            validateData();
        }
        saveData();
        // Hook method - subclasses can optionally override
        performCleanup();
    }
    
    /**
     * Abstract methods that must be implemented by subclasses
     */
    protected abstract void readData();
    protected abstract void processData();
    protected abstract void saveData();
    
    /**
     * Hook method - provides default implementation but can be overridden
     */
    protected void performCleanup() {
        System.out.println("Performing default cleanup...");
    }
    
    /**
     * Hook method - subclasses can decide if validation is needed
     */
    protected boolean isValidationRequired() {
        return true;
    }
    
    /**
     * Concrete method - common to all subclasses
     */
    private void validateData() {
        System.out.println("Validating data integrity...");
    }
}
