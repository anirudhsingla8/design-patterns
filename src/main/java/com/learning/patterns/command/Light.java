package com.learning.patterns.command;

/**
 * Receiver class - The actual device that performs the action
 */
public class Light {
    private String location;
    private boolean isOn;
    private int brightness; // 0-100
    
    public Light(String location) {
        this.location = location;
        this.isOn = false;
        this.brightness = 0;
    }
    
    public void turnOn() {
        isOn = true;
        brightness = 100;
        System.out.println(location + " light is ON at brightness: " + brightness + "%");
    }
    
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println(location + " light is OFF");
    }
    
    public void dim(int level) {
        brightness = level;
        if (level > 0) {
            isOn = true;
        }
        System.out.println(location + " light dimmed to: " + brightness + "%");
    }
    
    public boolean isOn() {
        return isOn;
    }
    
    public int getBrightness() {
        return brightness;
    }
    
    public String getLocation() {
        return location;
    }
}
