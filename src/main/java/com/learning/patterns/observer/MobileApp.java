package com.learning.patterns.observer;

/**
 * OBSERVER DESIGN PATTERN - Concrete Observer
 * 
 * A concrete implementation of Observer representing a mobile application
 * that receives news notifications.
 */
public class MobileApp implements Observer {
    
    private String appName;
    
    public MobileApp(String appName) {
        this.appName = appName;
    }
    
    @Override
    public void update(String message) {
        System.out.println("📱 [" + appName + "] Push notification: " + message);
        // Simulate mobile-specific behavior
        sendPushNotification(message);
    }
    
    @Override
    public String getName() {
        return appName;
    }
    
    private void sendPushNotification(String message) {
        System.out.println("   📲 Sending push notification to mobile devices...");
        System.out.println("   🔔 Notification badge updated");
    }
    
    public void openApp() {
        System.out.println("📱 " + appName + " opened by user");
    }
}
