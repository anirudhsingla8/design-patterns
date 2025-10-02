package com.learning.patterns.proxy;

/**
 * Proxy class - Virtual Proxy implementation
 * Delays the creation of expensive RealImage object until it's actually needed
 * Also provides caching functionality
 */
public class ProxyImage implements Image {
    private String fileName;
    private RealImage realImage;
    private boolean isLoaded = false;
    
    public ProxyImage(String fileName) {
        this.fileName = fileName;
        System.out.println("ProxyImage created for: " + fileName + " (not loaded yet)");
    }
    
    /**
     * Lazy initialization - load real image only when needed
     */
    private void loadRealImage() {
        if (realImage == null) {
            System.out.println("ProxyImage: First time access, loading real image...");
            realImage = new RealImage(fileName);
            isLoaded = true;
        }
    }
    
    @Override
    public void display() {
        System.out.println("ProxyImage: display() called");
        loadRealImage(); // Load only when actually displaying
        realImage.display();
    }
    
    @Override
    public String getInfo() {
        if (!isLoaded) {
            return "ProxyImage: " + fileName + " (not loaded yet - lightweight proxy)";
        } else {
            return "ProxyImage: " + fileName + " (loaded - delegating to real image)";
        }
    }
    
    /**
     * Check if the real image is loaded
     */
    public boolean isLoaded() {
        return isLoaded;
    }
}
