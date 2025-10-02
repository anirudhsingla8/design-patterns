package com.learning.patterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER DESIGN PATTERN - Concrete Subject
 * 
 * A concrete implementation of Subject that represents a news agency.
 * This class maintains a list of observers and notifies them when news is published.
 */
public class NewsAgency implements Subject {
    
    private List<Observer> observers;
    private String latestNews;
    
    public NewsAgency() {
        this.observers = new ArrayList<>();
    }
    
    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("📰 " + observer.getName() + " subscribed to news updates");
        }
    }
    
    @Override
    public void detach(Observer observer) {
        if (observers.remove(observer)) {
            System.out.println("📰 " + observer.getName() + " unsubscribed from news updates");
        }
    }
    
    @Override
    public void notifyObservers(String message) {
        System.out.println("📢 Broadcasting news to " + observers.size() + " subscribers...");
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    /**
     * Publish news and notify all observers
     */
    public void publishNews(String news) {
        this.latestNews = news;
        System.out.println("🗞️ NEWS PUBLISHED: " + news);
        notifyObservers(news);
    }
    
    /**
     * Get the latest news
     */
    public String getLatestNews() {
        return latestNews;
    }
    
    /**
     * Get the number of subscribers
     */
    public int getSubscriberCount() {
        return observers.size();
    }
    
    /**
     * Demonstrate the Observer pattern
     */
    public static void demonstrateObserver() {
        System.out.println("👁️ OBSERVER PATTERN DEMONSTRATION");
        System.out.println("==================================");
        
        NewsAgency newsAgency = new NewsAgency();
        
        // Create observers
        Observer mobileApp = new MobileApp("NewsApp Mobile");
        Observer website = new Website("NewsPortal.com");
        Observer emailService = new EmailNotificationService("Email Alerts");
        
        // Subscribe observers
        newsAgency.attach(mobileApp);
        newsAgency.attach(website);
        newsAgency.attach(emailService);
        
        // Publish news
        newsAgency.publishNews("Breaking: New Java Spring Boot Learning Project Released!");
        
        System.out.println("\n--- Unsubscribing Mobile App ---");
        newsAgency.detach(mobileApp);
        
        newsAgency.publishNews("Update: Observer Pattern Successfully Implemented!");
    }
}
