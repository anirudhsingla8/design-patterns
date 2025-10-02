package com.learning.oop;

/**
 * Abstract Base Class demonstrating OOP Concepts:
 * 1. ABSTRACTION - This class cannot be instantiated directly
 * 2. ENCAPSULATION - Private fields with public getters/setters
 * 3. INHERITANCE - Other classes can extend this class
 * 4. POLYMORPHISM - Abstract methods can be overridden differently
 */
public abstract class Animal {
    
    // ENCAPSULATION: Private fields
    private String name;
    private int age;
    private String species;
    
    // Constructor
    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }
    
    // ENCAPSULATION: Public getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }
    
    public String getSpecies() {
        return species;
    }
    
    public void setSpecies(String species) {
        this.species = species;
    }
    
    // Concrete method that can be inherited
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
    
    public void eat() {
        System.out.println(name + " is eating...");
    }
    
    // ABSTRACTION: Abstract methods that must be implemented by subclasses
    public abstract void makeSound();
    
    public abstract void move();
    
    // Method demonstrating polymorphism
    public String getInfo() {
        return String.format("Name: %s, Age: %d, Species: %s", name, age, species);
    }
    
    @Override
    public String toString() {
        return getInfo();
    }
}
