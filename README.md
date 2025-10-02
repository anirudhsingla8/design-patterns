# Java Spring Boot Learning Project

A comprehensive Spring Boot application demonstrating **Object-Oriented Programming (OOP) concepts** and **Design Patterns** to help learn Java effectively.

## 🎯 Project Overview

This project serves as an educational resource for understanding:
- **OOP Principles**: Encapsulation, Inheritance, Polymorphism, and Abstraction
- **Design Patterns**: Singleton, Factory, Strategy, Observer, and Builder patterns
- **Spring Boot**: REST APIs, dependency injection, and application structure

## 🏗️ Project Structure

```
java-spring-boot-learning/
├── src/main/java/com/learning/
│   ├── JavaSpringBootLearningApplication.java  # Main application class
│   ├── controller/
│   │   └── LearningController.java              # REST API endpoints
│   ├── oop/                                     # OOP concept demonstrations
│   │   ├── Animal.java                          # Abstract base class
│   │   ├── Dog.java                             # Concrete implementation
│   │   └── Cat.java                             # Concrete implementation
│   └── patterns/                                # Design pattern implementations
│       ├── singleton/
│       │   └── DatabaseConnection.java         # Singleton pattern
│       ├── factory/
│       │   └── AnimalFactory.java               # Factory pattern
│       ├── strategy/
│       │   ├── PaymentStrategy.java             # Strategy interface
│       │   ├── CreditCardPayment.java           # Concrete strategy
│       │   ├── PayPalPayment.java               # Concrete strategy
│       │   └── PaymentContext.java              # Strategy context
│       ├── observer/
│       │   ├── Observer.java                    # Observer interface
│       │   ├── Subject.java                     # Subject interface
│       │   ├── NewsAgency.java                  # Concrete subject
│       │   ├── MobileApp.java                   # Concrete observer
│       │   ├── Website.java                     # Concrete observer
│       │   └── EmailNotificationService.java   # Concrete observer
│       └── builder/
│           └── Computer.java                    # Builder pattern
├── src/main/resources/
│   └── application.yml                          # Application configuration
├── pom.xml                                      # Maven dependencies
└── README.md                                    # This file
```

## 🔧 Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Getting Started

### 1. Clone or Download the Project
```bash
# If using git
git clone <repository-url>
cd java-spring-boot-learning

# Or simply navigate to the project directory
cd java-spring-boot-learning
```

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

### 4. Access the Application
- **Main API**: http://localhost:8080/api/learning/
- **H2 Database Console**: http://localhost:8080/h2-console

## 📚 Learning Concepts

### 🎭 Object-Oriented Programming (OOP)

#### 1. **Encapsulation**
- **Location**: `Animal.java`, `Dog.java`, `Cat.java`
- **Demonstration**: Private fields with public getters/setters
- **Example**: Animal's `name`, `age`, and `species` fields are private

#### 2. **Inheritance**
- **Location**: `Dog.java` and `Cat.java` extend `Animal.java`
- **Demonstration**: Child classes inherit parent properties and methods
- **Example**: Both Dog and Cat inherit `sleep()`, `eat()`, and `getInfo()` methods

#### 3. **Polymorphism**
- **Location**: `makeSound()` and `move()` methods
- **Demonstration**: Same method name, different implementations
- **Example**: Dog says "Woof!" while Cat says "Meow!"

#### 4. **Abstraction**
- **Location**: `Animal.java` abstract class
- **Demonstration**: Abstract methods that must be implemented by subclasses
- **Example**: `makeSound()` and `move()` are abstract in Animal class

### 🎨 Design Patterns

#### 1. **Singleton Pattern**
- **Location**: `patterns/singleton/DatabaseConnection.java`
- **Purpose**: Ensures only one instance of a class exists
- **Use Case**: Database connections, loggers, configuration objects
- **Key Features**:
  - Thread-safe implementation
  - Double-checked locking
  - Private constructor

#### 2. **Factory Pattern**
- **Location**: `patterns/factory/AnimalFactory.java`
- **Purpose**: Creates objects without specifying exact classes
- **Use Case**: Object creation based on parameters
- **Key Features**:
  - Encapsulates object creation logic
  - Supports multiple creation methods
  - Easy to extend with new types

#### 3. **Strategy Pattern**
- **Location**: `patterns/strategy/` package
- **Purpose**: Allows algorithms to be selected at runtime
- **Use Case**: Payment processing with different methods
- **Key Features**:
  - Interchangeable algorithms
  - Runtime strategy selection
  - Follows Open/Closed Principle

#### 4. **Observer Pattern**
- **Location**: `patterns/observer/` package
- **Purpose**: Defines one-to-many dependency between objects
- **Use Case**: News agency notifying multiple subscribers
- **Key Features**:
  - Loose coupling between subject and observers
  - Dynamic subscription/unsubscription
  - Broadcast communication

#### 5. **Builder Pattern**
- **Location**: `patterns/builder/Computer.java`
- **Purpose**: Constructs complex objects step by step
- **Use Case**: Building computers with optional components
- **Key Features**:
  - Method chaining for readability
  - Handles optional parameters elegantly
  - Immutable objects

## 🌐 API Endpoints

### Base URL: `http://localhost:8080/api/learning`

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/` | GET | Welcome message and available endpoints |
| `/oop` | GET | Demonstrate OOP concepts |
| `/patterns/singleton` | GET | Demonstrate Singleton pattern |
| `/patterns/factory` | GET | Demonstrate Factory pattern |
| `/patterns/strategy` | GET | Demonstrate Strategy pattern |
| `/patterns/observer` | GET | Demonstrate Observer pattern |
| `/patterns/builder` | GET | Demonstrate Builder pattern |
| `/demo/all` | GET | Run all demonstrations (check console output) |

### Example API Calls

```bash
# Welcome endpoint
curl http://localhost:8080/api/learning/

# Demonstrate OOP concepts
curl http://localhost:8080/api/learning/oop

# Demonstrate Factory pattern
curl http://localhost:8080/api/learning/patterns/factory

# Run all demonstrations
curl http://localhost:8080/api/learning/demo/all
```

## 🎓 Learning Path

### For Beginners:
1. Start with **OOP concepts** (`/api/learning/oop`)
2. Understand **Inheritance** by examining Animal, Dog, and Cat classes
3. Learn **Encapsulation** through private fields and public methods
4. Explore **Polymorphism** with different animal behaviors

### For Intermediate Learners:
1. Study **Singleton pattern** for resource management
2. Learn **Factory pattern** for flexible object creation
3. Understand **Strategy pattern** for algorithm selection
4. Explore **Builder pattern** for complex object construction

### For Advanced Learners:
1. Analyze **Observer pattern** for event-driven programming
2. Study the **Spring Boot architecture** and dependency injection
3. Examine **REST API design** in the controller
4. Understand **configuration management** with application.yml

## 🔍 Code Examples

### Creating Animals (Factory Pattern)
```java
// Using Factory to create animals
Animal dog = AnimalFactory.createAnimal(AnimalFactory.AnimalType.DOG, "Buddy", 3);
Animal cat = AnimalFactory.createAnimal(AnimalFactory.AnimalType.CAT, "Whiskers", 2);

// Polymorphism in action
dog.makeSound(); // Output: Buddy says: Woof! Woof!
cat.makeSound(); // Output: Whiskers says: Meow! Purr...
```

### Building Computers (Builder Pattern)
```java
Computer gamingPC = new Computer.ComputerBuilder("Intel i9", "32GB DDR4")
    .storage("1TB NVMe SSD")
    .gpu("NVIDIA RTX 4080")
    .hasWifi(true)
    .hasBluetooth(true)
    .build();
```

### Payment Processing (Strategy Pattern)
```java
PaymentContext context = new PaymentContext();
context.setPaymentStrategy(new CreditCardPayment("1234567890123456", "John Doe", "12/25", "123"));
context.executePayment(99.99);

// Switch strategy at runtime
context.setPaymentStrategy(new PayPalPayment("john@example.com", "password"));
context.executePayment(149.99);
```

## 🛠️ Technologies Used

- **Java 17**: Modern Java features and syntax
- **Spring Boot 3.2.0**: Framework for building production-ready applications
- **Maven**: Dependency management and build tool
- **H2 Database**: In-memory database for demonstrations
- **Spring Web**: REST API development
- **Spring Data JPA**: Data persistence layer

## 📖 Additional Resources

### Books:
- "Effective Java" by Joshua Bloch
- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Spring Boot in Action" by Craig Walls

### Online Resources:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Java OOP Tutorial](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [Design Patterns Tutorial](https://refactoring.guru/design-patterns)

## 🤝 Contributing

This is an educational project. Feel free to:
- Add more design patterns
- Implement additional OOP examples
- Improve documentation
- Add unit tests
- Create more API endpoints

## 📝 License

This project is created for educational purposes. Feel free to use and modify as needed for learning.

## 🎉 Conclusion

This project provides a hands-on approach to learning Java OOP concepts and design patterns through practical examples. Each pattern is implemented with real-world scenarios to make learning more effective and engaging.

Happy Learning! 🚀
