package com.learning.patterns.strategy;

/**
 * STRATEGY DESIGN PATTERN - Interface
 * 
 * Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
 * Strategy lets the algorithm vary independently from clients that use it.
 * 
 * This interface defines the contract for all payment strategies.
 */
public interface PaymentStrategy {
    
    /**
     * Process payment using the specific strategy
     * @param amount The amount to be paid
     * @return true if payment is successful, false otherwise
     */
    boolean processPayment(double amount);
    
    /**
     * Get the payment method name
     * @return String representation of the payment method
     */
    String getPaymentMethodName();
    
    /**
     * Validate payment details
     * @return true if payment details are valid, false otherwise
     */
    boolean validatePaymentDetails();
}
