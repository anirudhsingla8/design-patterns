package com.learning.patterns.observer;

/**
 * OBSERVER DESIGN PATTERN - Concrete Observer
 * 
 * A concrete implementation of Observer representing an email notification service
 * that sends email alerts when news is published.
 */
public class EmailNotificationService implements Observer {
    
    private String serviceName;
    private int emailsSent;
    
    public EmailNotificationService(String serviceName) {
        this.serviceName = serviceName;
        this.emailsSent = 0;
    }
    
    @Override
    public void update(String message) {
        System.out.println("📧 [" + serviceName + "] Sending email notification: " + message);
        // Simulate email-specific behavior
        sendEmailAlert(message);
        emailsSent++;
    }
    
    @Override
    public String getName() {
        return serviceName;
    }
    
    private void sendEmailAlert(String message) {
        System.out.println("   ✉️ Composing email with subject: 'Breaking News Alert'");
        System.out.println("   📮 Email sent to subscriber list");
        System.out.println("   📈 Email delivery tracking initiated");
    }
    
    public int getEmailsSent() {
        return emailsSent;
    }
    
    public void displayStatistics() {
        System.out.println("📧 " + serviceName + " Statistics:");
        System.out.println("   Total emails sent: " + emailsSent);
    }
}
