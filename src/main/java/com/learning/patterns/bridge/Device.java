package com.learning.patterns.bridge;

// Bridge Pattern - Decouples abstraction from implementation
// Implementation interface
public interface Device {
    boolean isEnabled();
    void enable();
    void disable();
    int getVolume();
    void setVolume(int volume);
    int getChannel();
    void setChannel(int channel);
    String getDeviceInfo();
}

// Concrete Implementation 1 - TV
class TV implements Device {
    private boolean on = false;
    private int volume = 30;
    private int channel = 1;
    
    @Override
    public boolean isEnabled() {
        return on;
    }
    
    @Override
    public void enable() {
        on = true;
    }
    
    @Override
    public void disable() {
        on = false;
    }
    
    @Override
    public int getVolume() {
        return volume;
    }
    
    @Override
    public void setVolume(int volume) {
        if (volume > 100) {
            this.volume = 100;
        } else if (volume < 0) {
            this.volume = 0;
        } else {
            this.volume = volume;
        }
    }
    
    @Override
    public int getChannel() {
        return channel;
    }
    
    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }
    
    @Override
    public String getDeviceInfo() {
        return String.format("TV: %s, Volume: %d, Channel: %d", 
                           on ? "ON" : "OFF", volume, channel);
    }
}

// Concrete Implementation 2 - Radio
class Radio implements Device {
    private boolean on = false;
    private int volume = 20;
    private int channel = 1;
    
    @Override
    public boolean isEnabled() {
        return on;
    }
    
    @Override
    public void enable() {
        on = true;
    }
    
    @Override
    public void disable() {
        on = false;
    }
    
    @Override
    public int getVolume() {
        return volume;
    }
    
    @Override
    public void setVolume(int volume) {
        if (volume > 100) {
            this.volume = 100;
        } else if (volume < 0) {
            this.volume = 0;
        } else {
            this.volume = volume;
        }
    }
    
    @Override
    public int getChannel() {
        return channel;
    }
    
    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }
    
    @Override
    public String getDeviceInfo() {
        return String.format("Radio: %s, Volume: %d, Station: %d FM", 
                           on ? "ON" : "OFF", volume, channel);
    }
}

// Abstraction
abstract class RemoteControl {
    protected Device device;
    
    public RemoteControl(Device device) {
        this.device = device;
    }
    
    public void togglePower() {
        if (device.isEnabled()) {
            device.disable();
        } else {
            device.enable();
        }
    }
    
    public void volumeDown() {
        device.setVolume(device.getVolume() - 10);
    }
    
    public void volumeUp() {
        device.setVolume(device.getVolume() + 10);
    }
    
    public void channelDown() {
        device.setChannel(device.getChannel() - 1);
    }
    
    public void channelUp() {
        device.setChannel(device.getChannel() + 1);
    }
    
    public abstract String getStatus();
}

// Refined Abstraction 1 - Basic Remote
class BasicRemote extends RemoteControl {
    
    public BasicRemote(Device device) {
        super(device);
    }
    
    @Override
    public String getStatus() {
        return "Basic Remote controlling: " + device.getDeviceInfo();
    }
}

// Refined Abstraction 2 - Advanced Remote
class AdvancedRemote extends RemoteControl {
    
    public AdvancedRemote(Device device) {
        super(device);
    }
    
    public void mute() {
        device.setVolume(0);
    }
    
    public void setFavoriteChannel(int channel) {
        device.setChannel(channel);
    }
    
    @Override
    public String getStatus() {
        return "Advanced Remote controlling: " + device.getDeviceInfo();
    }
}

// Another Bridge example - Shapes and Colors
// Implementation hierarchy
interface Color {
    String fill();
}

class Red implements Color {
    @Override
    public String fill() {
        return "Red";
    }
}

class Blue implements Color {
    @Override
    public String fill() {
        return "Blue";
    }
}

class Green implements Color {
    @Override
    public String fill() {
        return "Green";
    }
}

// Abstraction hierarchy
abstract class Shape {
    protected Color color;
    
    public Shape(Color color) {
        this.color = color;
    }
    
    public abstract String draw();
}

class CircleShape extends Shape {
    private int radius;
    
    public CircleShape(int radius, Color color) {
        super(color);
        this.radius = radius;
    }
    
    @Override
    public String draw() {
        return String.format("Drawing Circle with radius %d in %s color", 
                           radius, color.fill());
    }
}

class SquareShape extends Shape {
    private int side;
    
    public SquareShape(int side, Color color) {
        super(color);
        this.side = side;
    }
    
    @Override
    public String draw() {
        return String.format("Drawing Square with side %d in %s color", 
                           side, color.fill());
    }
}

class TriangleShape extends Shape {
    private int base;
    private int height;
    
    public TriangleShape(int base, int height, Color color) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    @Override
    public String draw() {
        return String.format("Drawing Triangle with base %d and height %d in %s color", 
                           base, height, color.fill());
    }
}
