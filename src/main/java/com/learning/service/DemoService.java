package com.learning.service;

import com.learning.oop.*;
import com.learning.patterns.adapter.*;
import com.learning.patterns.builder.Computer;
import com.learning.patterns.command.*;
import com.learning.patterns.decorator.*;
import com.learning.patterns.facade.*;
import com.learning.patterns.factory.AnimalFactory;
import com.learning.patterns.observer.*;
import com.learning.patterns.proxy.*;
import com.learning.patterns.singleton.DatabaseConnection;
import com.learning.patterns.strategy.*;
import com.learning.patterns.template.*;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Service class to demonstrate all OOP concepts and design patterns
 */
@Service
public class DemoService {
    
    /**
     * Demonstrate OOP concepts
     */
    public Map<String, String> demonstrateOOP() {
        Map<String, String> results = new LinkedHashMap<>();
        
        // Encapsulation & Inheritance
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, true);
        
        results.put("Dog Info", String.format("Name: %s, Age: %d, Breed: %s", 
            dog.getName(), dog.getAge(), dog.getBreed()));
        results.put("Dog Sound", "Woof! Woof!");
        results.put("Cat Info", String.format("Name: %s, Age: %d, Indoor: %s", 
            cat.getName(), cat.getAge(), cat.isIndoor()));
        results.put("Cat Sound", "Meow!");
        
        // Polymorphism
        results.put("Polymorphism", "Both Dog and Cat are treated as Animal type");
        
        // Abstraction
        results.put("Abstraction", "Animal is an abstract class with abstract method makeSound()");
        
        return results;
    }
    
    /**
     * Demonstrate Singleton Pattern
     */
    public Map<String, String> demonstrateSingleton() {
        Map<String, String> results = new LinkedHashMap<>();
        
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();
        
        results.put("Connection 1", conn1.toString());
        results.put("Connection 2", conn2.toString());
        results.put("Same Instance?", String.valueOf(conn1 == conn2));
        results.put("Connection Info", "Connected to database at localhost:5432");
        
        return results;
    }
    
    /**
     * Demonstrate Factory Pattern
     */
    public Map<String, String> demonstrateFactory() {
        Map<String, String> results = new LinkedHashMap<>();
        
        Animal factoryDog = AnimalFactory.createAnimal(AnimalFactory.AnimalType.DOG, "Max", 4, "Labrador");
        Animal factoryCat = AnimalFactory.createAnimal(AnimalFactory.AnimalType.CAT, "Luna", 1, "false");
        
        Dog dog = (Dog) factoryDog;
        Cat cat = (Cat) factoryCat;
        
        results.put("Factory Dog", String.format("Name: %s, Age: %d, Breed: %s", 
            dog.getName(), dog.getAge(), dog.getBreed()));
        results.put("Factory Cat", String.format("Name: %s, Age: %d, Indoor: %s", 
            cat.getName(), cat.getAge(), cat.isIndoor()));
        
        return results;
    }
    
    /**
     * Demonstrate Strategy Pattern
     */
    public Map<String, String> demonstrateStrategy() {
        Map<String, String> results = new LinkedHashMap<>();
        
        PaymentContext paymentContext = new PaymentContext();
        
        // Use Credit Card strategy
        paymentContext.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456", "John Doe", "123", "12/25"));
        boolean ccResult = paymentContext.executePayment(100.00);
        results.put("Credit Card Payment", "Payment of $100.00 " + (ccResult ? "successful" : "failed"));
        
        // Switch to PayPal strategy
        paymentContext.setPaymentStrategy(new PayPalPayment("user@example.com", "password123"));
        boolean ppResult = paymentContext.executePayment(50.00);
        results.put("PayPal Payment", "Payment of $50.00 " + (ppResult ? "successful" : "failed"));
        
        return results;
    }
    
    /**
     * Demonstrate Observer Pattern
     */
    public Map<String, String> demonstrateObserver() {
        Map<String, String> results = new LinkedHashMap<>();
        
        NewsAgency newsAgency = new NewsAgency();
        
        MobileApp mobileApp = new MobileApp("NewsApp");
        Website website = new Website("www.news.com");
        EmailNotificationService emailService = new EmailNotificationService("news@example.com");
        
        newsAgency.attach(mobileApp);
        newsAgency.attach(website);
        newsAgency.attach(emailService);
        
        results.put("Initial Setup", "3 observers attached");
        
        newsAgency.notifyObservers("Breaking: Design Patterns are awesome!");
        results.put("News Published", "Breaking: Design Patterns are awesome!");
        
        newsAgency.detach(website);
        results.put("Website Detached", "Website unsubscribed");
        
        newsAgency.notifyObservers("Update: Spring Boot makes Java development fun!");
        results.put("Second News", "Update: Spring Boot makes Java development fun!");
        
        return results;
    }
    
    /**
     * Demonstrate Builder Pattern
     */
    public Map<String, String> demonstrateBuilder() {
        Map<String, String> results = new LinkedHashMap<>();
        
        Computer gamingPC = new Computer.ComputerBuilder("Intel i9", "32GB")
                .gpu("RTX 4090")
                .storage("2TB SSD")
                .hasWifi(true)
                .hasBluetooth(true)
                .build();
        
        Computer officePC = new Computer.ComputerBuilder("Intel i5", "16GB")
                .storage("512GB SSD")
                .hasWifi(true)
                .build();
        
        results.put("Gaming PC", gamingPC.toString());
        results.put("Office PC", officePC.toString());
        
        return results;
    }
    
    /**
     * Demonstrate Decorator Pattern
     */
    public Map<String, String> demonstrateDecorator() {
        Map<String, String> results = new LinkedHashMap<>();
        
        Coffee simpleCoffee = new SimpleCoffee();
        results.put("Simple Coffee", simpleCoffee.getDescription() + " - $" + simpleCoffee.getCost());
        
        Coffee milkCoffee = new MilkDecorator(simpleCoffee);
        results.put("Coffee with Milk", milkCoffee.getDescription() + " - $" + milkCoffee.getCost());
        
        Coffee fancyCoffee = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));
        results.put("Fancy Coffee", fancyCoffee.getDescription() + " - $" + fancyCoffee.getCost());
        
        return results;
    }
    
    /**
     * Demonstrate Adapter Pattern
     */
    public Map<String, String> demonstrateAdapter() {
        Map<String, String> results = new LinkedHashMap<>();
        
        AudioPlayer audioPlayer = new AudioPlayer();
        
        audioPlayer.play("mp3", "song.mp3");
        results.put("MP3 Play", "Playing mp3 file: song.mp3");
        
        audioPlayer.play("mp4", "video.mp4");
        results.put("MP4 Play", "Playing mp4 file: video.mp4");
        
        audioPlayer.play("vlc", "movie.vlc");
        results.put("VLC Play", "Playing vlc file: movie.vlc");
        
        audioPlayer.play("avi", "file.avi");
        results.put("Invalid Format", "Invalid media. avi format not supported");
        
        return results;
    }
    
    /**
     * Demonstrate Template Method Pattern
     */
    public Map<String, String> demonstrateTemplate() {
        Map<String, String> results = new LinkedHashMap<>();
        
        DataProcessor csvProcessor = new CSVDataProcessor();
        DataProcessor xmlProcessor = new XMLDataProcessor();
        
        csvProcessor.process();
        results.put("CSV Processing", "CSV data processed successfully");
        
        xmlProcessor.process();
        results.put("XML Processing", "XML data processed successfully");
        
        return results;
    }
    
    /**
     * Demonstrate Command Pattern
     */
    public Map<String, String> demonstrateCommand() {
        Map<String, String> results = new LinkedHashMap<>();
        
        RemoteControl remote = new RemoteControl();
        Light livingRoomLight = new Light("Living Room");
        Light bedroomLight = new Light("Bedroom");
        
        LightOnCommand livingRoomOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomOff = new LightOffCommand(livingRoomLight);
        LightOnCommand bedroomOn = new LightOnCommand(bedroomLight);
        LightOffCommand bedroomOff = new LightOffCommand(bedroomLight);
        
        remote.setCommand(0, livingRoomOn, livingRoomOff);
        remote.setCommand(1, bedroomOn, bedroomOff);
        
        results.put("Remote Setup", remote.toString());
        
        remote.onButtonPressed(0);
        results.put("Living Room On", "Living Room light turned on");
        
        remote.onButtonPressed(1);
        results.put("Bedroom On", "Bedroom light turned on");
        
        remote.undoButtonPressed();
        results.put("Undo Last", "Last command undone");
        
        remote.offButtonPressed(0);
        results.put("Living Room Off", "Living Room light turned off");
        
        return results;
    }
    
    /**
     * Demonstrate Proxy Pattern
     */
    public Map<String, String> demonstrateProxy() {
        Map<String, String> results = new LinkedHashMap<>();
        
        // Create proxy images (lightweight)
        ProxyImage image1 = new ProxyImage("photo1.jpg");
        ProxyImage image2 = new ProxyImage("photo2.jpg");
        
        results.put("Proxy Created", "Two proxy images created (not loaded yet)");
        results.put("Image1 Info", image1.getInfo());
        results.put("Image2 Info", image2.getInfo());
        
        // First display - will load the real image
        results.put("First Display", "Displaying image1 for the first time...");
        image1.display();
        
        // Second display - will use cached image
        results.put("Second Display", "Displaying image1 again (from cache)...");
        image1.display();
        
        results.put("Image1 Info After Load", image1.getInfo());
        results.put("Image2 Still Not Loaded", image2.getInfo());
        
        return results;
    }
    
    /**
     * Demonstrate Facade Pattern
     */
    public Map<String, String> demonstrateFacade() {
        Map<String, String> results = new LinkedHashMap<>();
        
        HomeTheaterFacade homeTheater = new HomeTheaterFacade();
        
        results.put("Starting Movie", "Initializing home theater system...");
        homeTheater.watchMovie("The Matrix");
        results.put("Movie Started", "Watching: The Matrix");
        
        results.put("Ending Movie", "Shutting down home theater system...");
        homeTheater.endMovie();
        results.put("System Off", "Home theater system shut down");
        
        return results;
    }
    
    /**
     * Get all available patterns for demonstration
     */
    public Map<String, String> getAvailablePatterns() {
        Map<String, String> patterns = new LinkedHashMap<>();
        
        patterns.put("OOP", "Object-Oriented Programming concepts");
        patterns.put("Singleton", "Ensures only one instance exists");
        patterns.put("Factory", "Creates objects without specifying exact classes");
        patterns.put("Strategy", "Defines family of algorithms and makes them interchangeable");
        patterns.put("Observer", "Defines one-to-many dependency between objects");
        patterns.put("Builder", "Constructs complex objects step by step");
        patterns.put("Decorator", "Adds new functionality to objects dynamically");
        patterns.put("Adapter", "Allows incompatible interfaces to work together");
        patterns.put("Template", "Defines skeleton of algorithm in base class");
        patterns.put("Command", "Encapsulates requests as objects");
        patterns.put("Proxy", "Provides placeholder/surrogate for another object");
        patterns.put("Facade", "Provides simplified interface to complex subsystem");
        
        return patterns;
    }
}
