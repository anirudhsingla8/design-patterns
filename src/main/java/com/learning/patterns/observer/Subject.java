package com.learning.patterns.observer;

/**
 * OBSERVER DESIGN PATTERN - Subject Interface
 * 
 * Defines the interface for objects that can be observed.
 * Subjects maintain a list of observers and notify them of state changes.
 */
public interface Subject {
    
    /**
     * Attach an observer to the subject
     * @param observer The observer to attach
     */
    void attach(Observer observer);
    
    /**
     * Detach an observer from the subject
     * @param observer The observer to detach
     */
    void detach(Observer observer);
    
    /**
     * Notify all attached observers of a change
     * @param message The notification message
     */
    void notifyObservers(String message);
}
