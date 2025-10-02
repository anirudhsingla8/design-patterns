# 🏗️ Creational Design Patterns

Creational patterns deal with object creation mechanisms, trying to create objects in a manner suitable to the situation. They help make a system independent of how its objects are created, composed, and represented.

## Singleton Pattern

### 📝 Definition
Ensures that a class has only one instance and provides a global point of access to that instance.

### 🎯 Problem It Solves
- Need exactly one instance of a class (e.g., database connection, logger, configuration)
- Global access to that instance
- Lazy initialization to save resources

### 🏗️ Structure
```
Singleton
├── private static instance
├── private constructor()
└── public static getInstance()
```

### 💡 Key Components
1. **Private Constructor** - Prevents external instantiation
2. **Static Instance** - Holds the single instance
3. **Static Method** - Provides access to the instance

### 📋 Implementation Details
```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private String connectionString;
    
    private DatabaseConnection() {
        this.connectionString = "Connected to database at localhost:5432";
    }
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

### ✅ Advantages
- Controlled access to sole instance
- Reduced memory footprint
- Global access point
- Lazy initialization possible

### ❌ Disadvantages
- Difficult to unit test
- Violates Single Responsibility Principle
- Can create tight coupling
- Thread safety concerns

### 🔧 When to Use
- Database connections
- Logging services
- Configuration settings
- Cache implementations
- Thread pools

### 🚫 When NOT to Use
- When you need multiple instances
- In multi-threaded environments without proper synchronization
- When testing is a priority

---

## Factory Pattern

### 📝 Definition
Creates objects without specifying the exact class to create. It defines an interface for creating objects, but lets subclasses decide which class to instantiate.

### 🎯 Problem It Solves
- Object creation logic is complex
- Need to decouple object creation from usage
- Want to centralize object creation logic

### 🏗️ Structure
```
Creator (Factory)
├── factoryMethod()
└── ConcreteCreator
    └── factoryMethod() → ConcreteProduct
```

### 💡 Key Components
1. **Creator** - Declares factory method
2. **ConcreteCreator** - Implements factory method
3. **Product** - Interface for created objects
4. **ConcreteProduct** - Specific implementation

### 📋 Implementation Details
```java
public class AnimalFactory {
    public static Animal createAnimal(String type) {
        switch (type.toLowerCase()) {
            case "dog":
                return new Dog("Factory Dog", 2, "Labrador");
            case "cat":
                return new Cat("Factory Cat", 1, true);
            default:
                throw new IllegalArgumentException("Unknown animal type: " + type);
        }
    }
}
```

### ✅ Advantages
- Loose coupling between creator and products
- Single Responsibility Principle
- Open/Closed Principle
- Centralized object creation

### ❌ Disadvantages
- Code complexity increases
- Need to create many subclasses
- Can become over-engineered

### 🔧 When to Use
- Creating objects based on user input
- Database drivers
- UI components based on platform
- Plugin architectures

---

## Builder Pattern

### 📝 Definition
Constructs complex objects step by step. It allows you to produce different types and representations of an object using the same construction code.

### 🎯 Problem It Solves
- Complex object construction with many parameters
- Optional parameters in constructors
- Immutable objects with many fields
- Step-by-step object creation

### 🏗️ Structure
```
Builder
├── buildPartA()
├── buildPartB()
├── getResult()
└── ConcreteBuilder
    └── implements Builder methods
```

### 💡 Key Components
1. **Builder Interface** - Defines construction steps
2. **ConcreteBuilder** - Implements construction steps
3. **Product** - Complex object being built
4. **Director** - Controls construction process (optional)

### 📋 Implementation Details
```java
public class Computer {
    private String cpu;
    private String ram;
    private String storage;
    private String gpu;
    private boolean hasWifi;
    
    public static class Builder {
        private String cpu;
        private String ram;
        private String storage;
        private String gpu;
        private boolean hasWifi;
        
        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }
        
        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }
        
        public Computer build() {
            return new Computer(this);
        }
    }
}
```

### ✅ Advantages
- Clear object construction process
- Immutable objects
- Flexible object creation
- Readable code

### ❌ Disadvantages
- Code duplication
- Increased complexity for simple objects
- More classes to maintain

### 🔧 When to Use
- Objects with many optional parameters
- Immutable objects
- Complex object creation
- Configuration objects

---

## Prototype Pattern

### 📝 Definition
Creates objects by cloning existing instances rather than creating new instances from scratch.

### 🎯 Problem It Solves
- Expensive object creation
- Complex object initialization
- Need to create objects similar to existing ones
- Runtime object creation based on dynamic parameters

### 🏗️ Structure
```
Prototype
├── clone()
└── ConcretePrototype
    └── clone() → new ConcretePrototype
```

### 💡 Key Components
1. **Prototype Interface** - Declares clone method
2. **ConcretePrototype** - Implements cloning
3. **Client** - Creates objects by cloning

### 📋 Implementation Details
```java
public class GameCharacter implements Cloneable {
    private String name;
    private int level;
    private List<String> skills;
    private Equipment equipment;
    
    @Override
    public GameCharacter clone() {
        try {
            GameCharacter cloned = (GameCharacter) super.clone();
            // Deep copy for mutable fields
            cloned.skills = new ArrayList<>(this.skills);
            cloned.equipment = this.equipment.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
}
```

### ✅ Advantages
- Avoids expensive object creation
- Runtime object creation
- Reduces subclassing
- Dynamic object creation

### ❌ Disadvantages
- Complex cloning for objects with circular references
- Deep vs shallow copy decisions
- Clone method implementation complexity

### 🔧 When to Use
- Expensive object creation
- Objects with similar configurations
- Runtime object creation
- Avoiding complex inheritance hierarchies

### 🚫 When NOT to Use
- Simple object creation
- Objects with complex circular references
- When object creation is not expensive

---

## 🎓 Study Questions

1. **Singleton**: How would you make Singleton thread-safe? What are the different approaches?

2. **Factory**: What's the difference between Factory Method and Abstract Factory patterns?

3. **Builder**: When would you choose Builder over a constructor with many parameters?

4. **Prototype**: What's the difference between shallow and deep copying? When would you use each?

## 🔗 Pattern Relationships

- **Singleton + Factory**: Factory can be implemented as Singleton
- **Builder + Prototype**: Builder can use Prototype for creating base objects
- **Factory + Prototype**: Factory can use Prototype to create objects

## 🧪 Testing Your Knowledge

Try implementing these patterns in the Spring Boot application and test them using the provided endpoints:

```bash
curl http://localhost:8080/api/learning/patterns/singleton
curl http://localhost:8080/api/learning/patterns/factory
curl http://localhost:8080/api/learning/patterns/builder
curl http://localhost:8080/api/learning/patterns/prototype
