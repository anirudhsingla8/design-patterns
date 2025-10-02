package com.learning.patterns.strategy;

/**
 * STRATEGY DESIGN PATTERN - Another Concrete Strategy
 * 
 * Concrete implementation of PaymentStrategy for PayPal payments.
 * This demonstrates how different algorithms can be used interchangeably.
 */
public class PayPalPayment implements PaymentStrategy {
    
    private String email;
    private String password;
    
    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    @Override
    public boolean processPayment(double amount) {
        if (!validatePaymentDetails()) {
            System.out.println("❌ PayPal payment failed: Invalid credentials");
            return false;
        }
        
        // Simulate PayPal payment processing
        System.out.println("🅿️ Processing PayPal payment...");
        System.out.println("   Email: " + email);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Authenticating with PayPal...");
        
        // Simulate processing delay
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ PayPal payment of $" + amount + " processed successfully!");
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
    
    @Override
    public boolean validatePaymentDetails() {
        // Basic email validation and password check
        return email != null && email.contains("@") && email.contains(".") &&
               password != null && password.length() >= 6;
    }
    
    // Getters for encapsulation
    public String getEmail() {
        return email;
    }
    
    // Don't expose password for security
    public boolean hasValidPassword() {
        return password != null && password.length() >= 6;
    }
}
