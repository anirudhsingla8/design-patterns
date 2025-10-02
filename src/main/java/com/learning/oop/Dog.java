package com.learning.oop;

/**
 * Concrete class demonstrating INHERITANCE and POLYMORPHISM
 * This class extends Animal and provides specific implementations
 */
public class Dog extends Animal {
    
    private String breed;
    private boolean isTrained;
    
    public Dog(String name, int age, String breed) {
        super(name, age, "Canine"); // Call parent constructor
        this.breed = breed;
        this.isTrained = false;
    }
    
    public Dog(String name, int age, String breed, boolean isTrained) {
        super(name, age, "Canine");
        this.breed = breed;
        this.isTrained = isTrained;
    }
    
    // ENCAPSULATION: Getters and setters for Dog-specific fields
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    public boolean isTrained() {
        return isTrained;
    }
    
    public void setTrained(boolean trained) {
        isTrained = trained;
    }
    
    // POLYMORPHISM: Override abstract methods from Animal
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof! Woof!");
    }
    
    @Override
    public void move() {
        System.out.println(getName() + " is running on four legs!");
    }
    
    // Dog-specific methods
    public void fetch() {
        if (isTrained) {
            System.out.println(getName() + " is fetching the ball!");
        } else {
            System.out.println(getName() + " doesn't know how to fetch yet.");
        }
    }
    
    public void wagTail() {
        System.out.println(getName() + " is wagging its tail happily!");
    }
    
    // POLYMORPHISM: Override parent method to provide Dog-specific information
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", Breed: %s, Trained: %s", breed, isTrained);
    }
}
