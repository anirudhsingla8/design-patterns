package com.learning.patterns.proxy;

/**
 * PROXY PATTERN - Subject Interface
 * 
 * The Proxy pattern provides a placeholder or surrogate for another object
 * to control access to it. It's useful for lazy initialization, access control,
 * logging, caching, etc.
 * 
 * Real-world example: Image Loading System
 * - Virtual Proxy: Delays expensive object creation until needed
 * - Protection Proxy: Controls access based on permissions
 * - Caching Proxy: Caches results for performance
 */
public interface Image {
    /**
     * Display the image
     */
    void display();
    
    /**
     * Get image information
     */
    String getInfo();
}
