package com.learning.patterns.decorator;

/**
 * Concrete Component - Basic coffee implementation
 * This is the base coffee without any decorations
 */
public class SimpleCoffee implements Coffee {
    
    @Override
    public String getDescription() {
        return "Simple Coffee";
    }
    
    @Override
    public double getCost() {
        return 2.00; // Base price for simple coffee
    }
}
