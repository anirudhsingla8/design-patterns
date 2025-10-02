package com.learning.patterns.proxy;

/**
 * Real Subject - The actual heavy object that we want to proxy
 * This simulates an expensive operation like loading an image from disk
 */
public class RealImage implements Image {
    private String fileName;
    private String imageData;
    private long loadTime;
    
    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }
    
    /**
     * Simulate expensive loading operation
     */
    private void loadFromDisk() {
        System.out.println("Loading image: " + fileName);
        long startTime = System.currentTimeMillis();
        
        // Simulate time-consuming loading process
        try {
            Thread.sleep(2000); // Simulate 2 second load time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Simulate loaded image data
        this.imageData = "Image data for " + fileName + " (Size: 5MB)";
        this.loadTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Image loaded: " + fileName + " (took " + loadTime + "ms)");
    }
    
    @Override
    public void display() {
        System.out.println("Displaying: " + fileName);
        System.out.println("Data: " + imageData);
    }
    
    @Override
    public String getInfo() {
        return "RealImage: " + fileName + " - " + imageData;
    }
}
