package com.learning.patterns.strategy;

/**
 * STRATEGY DESIGN PATTERN - Concrete Strategy
 * 
 * Concrete implementation of PaymentStrategy for Credit Card payments.
 * This class encapsulates the algorithm for processing credit card payments.
 */
public class CreditCardPayment implements PaymentStrategy {
    
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String cardHolderName, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
    
    @Override
    public boolean processPayment(double amount) {
        if (!validatePaymentDetails()) {
            System.out.println("❌ Credit Card payment failed: Invalid card details");
            return false;
        }
        
        // Simulate payment processing
        System.out.println("💳 Processing Credit Card payment...");
        System.out.println("   Card: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("   Amount: $" + amount);
        System.out.println("   Cardholder: " + cardHolderName);
        
        // Simulate processing delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ Credit Card payment of $" + amount + " processed successfully!");
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }
    
    @Override
    public boolean validatePaymentDetails() {
        // Basic validation
        return cardNumber != null && cardNumber.length() == 16 &&
               cardHolderName != null && !cardHolderName.trim().isEmpty() &&
               expiryDate != null && expiryDate.matches("\\d{2}/\\d{2}") &&
               cvv != null && cvv.length() == 3;
    }
    
    // Getters for encapsulation
    public String getCardNumber() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
    
    public String getCardHolderName() {
        return cardHolderName;
    }
    
    public String getExpiryDate() {
        return expiryDate;
    }
}
