package com.learning.patterns.observer;

/**
 * OBSERVER DESIGN PATTERN - Concrete Observer
 * 
 * A concrete implementation of Observer representing a website
 * that displays news updates.
 */
public class Website implements Observer {
    
    private String websiteName;
    private String latestNews;
    
    public Website(String websiteName) {
        this.websiteName = websiteName;
    }
    
    @Override
    public void update(String message) {
        this.latestNews = message;
        System.out.println("🌐 [" + websiteName + "] Website updated with: " + message);
        // Simulate website-specific behavior
        updateHomepage(message);
    }
    
    @Override
    public String getName() {
        return websiteName;
    }
    
    private void updateHomepage(String message) {
        System.out.println("   🔄 Homepage refreshed with breaking news");
        System.out.println("   📊 Analytics tracking news view");
    }
    
    public String getLatestNews() {
        return latestNews;
    }
    
    public void displayNews() {
        if (latestNews != null) {
            System.out.println("🌐 " + websiteName + " displaying: " + latestNews);
        } else {
            System.out.println("🌐 " + websiteName + " has no news to display");
        }
    }
}
