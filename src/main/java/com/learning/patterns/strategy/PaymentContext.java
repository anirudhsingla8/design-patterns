package com.learning.patterns.strategy;

/**
 * STRATEGY DESIGN PATTERN - Context Class
 * 
 * The context class that uses a PaymentStrategy.
 * This class demonstrates how the Strategy pattern allows algorithms to be selected at runtime.
 */
public class PaymentContext {
    
    private PaymentStrategy paymentStrategy;
    
    public PaymentContext() {
        // Default constructor - strategy can be set later
    }
    
    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    /**
     * Set the payment strategy at runtime
     * This demonstrates the flexibility of the Strategy pattern
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    /**
     * Execute payment using the current strategy
     */
    public boolean executePayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("❌ No payment strategy set!");
            return false;
        }
        
        System.out.println("💰 Initiating payment using " + paymentStrategy.getPaymentMethodName());
        return paymentStrategy.processPayment(amount);
    }
    
    /**
     * Get current payment method name
     */
    public String getCurrentPaymentMethod() {
        return paymentStrategy != null ? paymentStrategy.getPaymentMethodName() : "None";
    }
    
    /**
     * Demonstrate the Strategy pattern
     */
    public static void demonstrateStrategy() {
        System.out.println("💳 STRATEGY PATTERN DEMONSTRATION");
        System.out.println("=================================");
        
        PaymentContext context = new PaymentContext();
        
        // Create different payment strategies
        PaymentStrategy creditCard = new CreditCardPayment("1234567890123456", "John Doe", "12/25", "123");
        PaymentStrategy paypal = new PayPalPayment("john.doe@example.com", "securepassword");
        
        // Test Credit Card payment
        System.out.println("\n--- Testing Credit Card Payment ---");
        context.setPaymentStrategy(creditCard);
        context.executePayment(99.99);
        
        // Switch to PayPal payment at runtime
        System.out.println("\n--- Switching to PayPal Payment ---");
        context.setPaymentStrategy(paypal);
        context.executePayment(149.99);
        
        // Demonstrate polymorphism - same interface, different behavior
        System.out.println("\n--- Demonstrating Polymorphism ---");
        PaymentStrategy[] strategies = {creditCard, paypal};
        
        for (PaymentStrategy strategy : strategies) {
            System.out.println("Payment Method: " + strategy.getPaymentMethodName());
            System.out.println("Valid Details: " + strategy.validatePaymentDetails());
        }
    }
}
