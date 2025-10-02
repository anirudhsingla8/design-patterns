package com.learning.patterns.factory;

import com.learning.oop.Animal;
import com.learning.oop.Dog;
import com.learning.oop.Cat;

/**
 * FACTORY DESIGN PATTERN
 * 
 * Creates objects without specifying the exact class to create.
 * This pattern provides an interface for creating objects in a superclass,
 * but allows subclasses to alter the type of objects that will be created.
 * 
 * Benefits:
 * 1. Encapsulates object creation logic
 * 2. Makes code more flexible and maintainable
 * 3. Follows the Open/Closed Principle
 */
public class AnimalFactory {
    
    public enum AnimalType {
        DOG, CAT
    }
    
    /**
     * Factory method to create animals based on type
     * This method encapsulates the object creation logic
     */
    public static Animal createAnimal(AnimalType type, String name, int age) {
        switch (type) {
            case DOG:
                return new Dog(name, age, "Mixed Breed");
            case CAT:
                return new Cat(name, age);
            default:
                throw new IllegalArgumentException("Unknown animal type: " + type);
        }
    }
    
    /**
     * Overloaded factory method with additional parameters
     */
    public static Animal createAnimal(AnimalType type, String name, int age, String... additionalParams) {
        switch (type) {
            case DOG:
                String breed = additionalParams.length > 0 ? additionalParams[0] : "Mixed Breed";
                boolean isTrained = additionalParams.length > 1 ? Boolean.parseBoolean(additionalParams[1]) : false;
                return new Dog(name, age, breed, isTrained);
            case CAT:
                boolean isIndoor = additionalParams.length > 0 ? Boolean.parseBoolean(additionalParams[0]) : true;
                return new Cat(name, age, isIndoor);
            default:
                throw new IllegalArgumentException("Unknown animal type: " + type);
        }
    }
    
    /**
     * Factory method that creates a random animal
     */
    public static Animal createRandomAnimal() {
        AnimalType[] types = AnimalType.values();
        AnimalType randomType = types[(int) (Math.random() * types.length)];
        
        String[] names = {"Buddy", "Luna", "Max", "Bella", "Charlie", "Lucy", "Cooper", "Daisy"};
        String randomName = names[(int) (Math.random() * names.length)];
        
        int randomAge = (int) (Math.random() * 15) + 1;
        
        return createAnimal(randomType, randomName, randomAge);
    }
    
    /**
     * Demonstrates the factory pattern usage
     */
    public static void demonstrateFactory() {
        System.out.println("🏭 FACTORY PATTERN DEMONSTRATION");
        System.out.println("================================");
        
        // Create animals using factory
        Animal dog = createAnimal(AnimalType.DOG, "Buddy", 3, "Golden Retriever", "true");
        Animal cat = createAnimal(AnimalType.CAT, "Whiskers", 2, "false");
        Animal randomAnimal = createRandomAnimal();
        
        // Demonstrate polymorphism with factory-created objects
        Animal[] animals = {dog, cat, randomAnimal};
        
        for (Animal animal : animals) {
            System.out.println("\n" + animal.getInfo());
            animal.makeSound();
            animal.move();
        }
    }
}
