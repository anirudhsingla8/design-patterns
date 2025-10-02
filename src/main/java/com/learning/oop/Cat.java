package com.learning.oop;

/**
 * Another concrete class demonstrating INHERITANCE and POLYMORPHISM
 * Shows how different classes can extend the same parent but behave differently
 */
public class Cat extends Animal {
    
    private boolean isIndoor;
    private int livesRemaining;
    
    public Cat(String name, int age) {
        super(name, age, "Feline");
        this.isIndoor = true;
        this.livesRemaining = 9; // Cats have 9 lives!
    }
    
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Feline");
        this.isIndoor = isIndoor;
        this.livesRemaining = 9;
    }
    
    // ENCAPSULATION: Getters and setters
    public boolean isIndoor() {
        return isIndoor;
    }
    
    public void setIndoor(boolean indoor) {
        isIndoor = indoor;
    }
    
    public int getLivesRemaining() {
        return livesRemaining;
    }
    
    public void setLivesRemaining(int livesRemaining) {
        if (livesRemaining >= 0 && livesRemaining <= 9) {
            this.livesRemaining = livesRemaining;
        }
    }
    
    // POLYMORPHISM: Override abstract methods from Animal with Cat-specific behavior
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow! Purr...");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " is gracefully walking and can climb!");
    }
    
    // Cat-specific methods
    public void purr() {
        System.out.println(getName() + " is purring contentedly...");
    }
    
    public void scratch() {
        System.out.println(getName() + " is scratching the furniture!");
    }
    
    public void hunt() {
        if (!isIndoor) {
            System.out.println(getName() + " is hunting mice outside!");
        } else {
            System.out.println(getName() + " is hunting dust bunnies indoors!");
        }
    }
    
    public void useLive() {
        if (livesRemaining > 0) {
            livesRemaining--;
            System.out.println(getName() + " used a life! Lives remaining: " + livesRemaining);
        } else {
            System.out.println(getName() + " has no lives left!");
        }
    }
    
    // POLYMORPHISM: Override parent method to provide Cat-specific information
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", Indoor: %s, Lives: %d", isIndoor, livesRemaining);
    }
}
