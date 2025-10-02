package com.learning.patterns.observer;

/**
 * OBSERVER DESIGN PATTERN - Observer Interface
 * 
 * Defines the updating interface for objects that should be notified
 * of changes in a subject. This pattern defines a one-to-many dependency
 * between objects so that when one object changes state, all its dependents
 * are notified and updated automatically.
 */
public interface Observer {
    
    /**
     * This method is called whenever the observed object is changed.
     * @param message The notification message
     */
    void update(String message);
    
    /**
     * Get the observer's name/identifier
     * @return String identifier for this observer
     */
    String getName();
}
