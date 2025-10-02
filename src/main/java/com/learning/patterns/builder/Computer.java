package com.learning.patterns.builder;

/**
 * BUILDER DESIGN PATTERN - Product Class
 * 
 * The Computer class represents a complex object that can be built step by step.
 * This class demonstrates the product in the Builder pattern.
 */
public class Computer {
    
    // Required parameters
    private final String cpu;
    private final String ram;
    
    // Optional parameters
    private final String storage;
    private final String gpu;
    private final String motherboard;
    private final String powerSupply;
    private final String computerCase;
    private final boolean hasWifi;
    private final boolean hasBluetooth;
    
    // Private constructor - only accessible through Builder
    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.motherboard = builder.motherboard;
        this.powerSupply = builder.powerSupply;
        this.computerCase = builder.computerCase;
        this.hasWifi = builder.hasWifi;
        this.hasBluetooth = builder.hasBluetooth;
    }
    
    // Getters for all fields
    public String getCpu() { return cpu; }
    public String getRam() { return ram; }
    public String getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public String getMotherboard() { return motherboard; }
    public String getPowerSupply() { return powerSupply; }
    public String getComputerCase() { return computerCase; }
    public boolean hasWifi() { return hasWifi; }
    public boolean hasBluetooth() { return hasBluetooth; }
    
    @Override
    public String toString() {
        return "Computer Specifications:\n" +
               "CPU: " + cpu + "\n" +
               "RAM: " + ram + "\n" +
               "Storage: " + (storage != null ? storage : "Not specified") + "\n" +
               "GPU: " + (gpu != null ? gpu : "Integrated") + "\n" +
               "Motherboard: " + (motherboard != null ? motherboard : "Standard") + "\n" +
               "Power Supply: " + (powerSupply != null ? powerSupply : "Standard") + "\n" +
               "Case: " + (computerCase != null ? computerCase : "Standard") + "\n" +
               "WiFi: " + (hasWifi ? "Yes" : "No") + "\n" +
               "Bluetooth: " + (hasBluetooth ? "Yes" : "No");
    }
    
    /**
     * BUILDER DESIGN PATTERN - Builder Class
     * 
     * Static nested builder class that constructs Computer objects step by step.
     * This demonstrates the Builder pattern which is useful for creating complex objects
     * with many optional parameters.
     */
    public static class ComputerBuilder {
        // Required parameters
        private final String cpu;
        private final String ram;
        
        // Optional parameters - initialized to default values
        private String storage;
        private String gpu;
        private String motherboard;
        private String powerSupply;
        private String computerCase;
        private boolean hasWifi = false;
        private boolean hasBluetooth = false;
        
        // Constructor with required parameters
        public ComputerBuilder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }
        
        // Methods for optional parameters - return builder for method chaining
        public ComputerBuilder storage(String storage) {
            this.storage = storage;
            return this;
        }
        
        public ComputerBuilder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
        
        public ComputerBuilder motherboard(String motherboard) {
            this.motherboard = motherboard;
            return this;
        }
        
        public ComputerBuilder powerSupply(String powerSupply) {
            this.powerSupply = powerSupply;
            return this;
        }
        
        public ComputerBuilder computerCase(String computerCase) {
            this.computerCase = computerCase;
            return this;
        }
        
        public ComputerBuilder hasWifi(boolean hasWifi) {
            this.hasWifi = hasWifi;
            return this;
        }
        
        public ComputerBuilder hasBluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }
        
        // Build method to create the final Computer object
        public Computer build() {
            return new Computer(this);
        }
    }
    
    /**
     * Demonstrate the Builder pattern
     */
    public static void demonstrateBuilder() {
        System.out.println("🔧 BUILDER PATTERN DEMONSTRATION");
        System.out.println("=================================");
        
        // Build a basic computer with only required parameters
        Computer basicComputer = new Computer.ComputerBuilder("Intel i5", "8GB DDR4")
                .build();
        
        System.out.println("Basic Computer:");
        System.out.println(basicComputer);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Build a gaming computer with many optional parameters
        Computer gamingComputer = new Computer.ComputerBuilder("Intel i9", "32GB DDR4")
                .storage("1TB NVMe SSD")
                .gpu("NVIDIA RTX 4080")
                .motherboard("ASUS ROG Strix")
                .powerSupply("850W Gold")
                .computerCase("RGB Gaming Case")
                .hasWifi(true)
                .hasBluetooth(true)
                .build();
        
        System.out.println("Gaming Computer:");
        System.out.println(gamingComputer);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Build a workstation computer
        Computer workstation = new Computer.ComputerBuilder("AMD Ryzen 9", "64GB DDR4")
                .storage("2TB NVMe SSD")
                .gpu("NVIDIA Quadro RTX")
                .motherboard("Professional Workstation Board")
                .powerSupply("1000W Platinum")
                .hasWifi(true)
                .build();
        
        System.out.println("Workstation Computer:");
        System.out.println(workstation);
    }
}
