package com.learning.patterns.decorator;

/**
 * DECORATOR PATTERN - Component Interface
 * 
 * The Decorator pattern allows behavior to be added to individual objects,
 * either statically or dynamically, without affecting the behavior of other
 * objects from the same class.
 * 
 * Real-world example: Coffee shop where you can add various toppings to your coffee
 * 
 * Benefits:
 * - Flexible alternative to subclassing for extending functionality
 * - Responsibilities can be added and removed at run-time
 * - Follows Single Responsibility Principle
 */
public interface Coffee {
    /**
     * Get the description of the coffee
     * @return description of the coffee with all decorations
     */
    String getDescription();
    
    /**
     * Calculate the total cost of the coffee
     * @return total cost including all decorations
     */
    double getCost();
}
