# 🔧 Structural Design Patterns

Structural patterns deal with object composition. They help ensure that if one part of a system changes, the entire structure doesn't need to change. These patterns help you compose objects and classes into larger structures while keeping these structures flexible and efficient.

## Adapter Pattern

### 📝 Definition
Allows incompatible interfaces to work together. It acts as a bridge between two incompatible interfaces by wrapping an existing class with a new interface.

### 🎯 Problem It Solves
- Need to use an existing class with an incompatible interface
- Want to create a reusable class that cooperates with unrelated classes
- Legacy code integration with new systems

### 🏗️ Structure
```
Target Interface
├── request()
└── Adapter
    ├── implements Target
    └── uses Adaptee
        └── specificRequest()
```

### 💡 Key Components
1. **Target** - Interface that client expects
2. **Adapter** - Converts interface of Adaptee to Target
3. **Adaptee** - Existing interface that needs adapting
4. **Client** - Uses Target interface

### 📋 Implementation Details
```java
// Target interface
public interface MediaPlayer {
    void play(String audioType, String fileName);
}

// Adaptee
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}

// Adapter
public class MediaAdapter implements MediaPlayer {
    AdvancedMediaPlayer advancedMusicPlayer;
    
    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMusicPlayer = new VlcPlayer();
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMusicPlayer = new Mp4Player();
        }
    }
    
    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMusicPlayer.playVlc(fileName);
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMusicPlayer.playMp4(fileName);
        }
    }
}
```

### ✅ Advantages
- Allows incompatible classes to work together
- Promotes code reusability
- Separates interface conversion from business logic
- Follows Open/Closed Principle

### ❌ Disadvantages
- Increases code complexity
- Additional layer of abstraction
- May impact performance slightly

### 🔧 When to Use
- Legacy system integration
- Third-party library integration
- Different data format conversions
- API compatibility layers

---

## Decorator Pattern

### 📝 Definition
Allows behavior to be added to objects dynamically without altering their structure. It provides a flexible alternative to subclassing for extending functionality.

### 🎯 Problem It Solves
- Need to add responsibilities to objects dynamically
- Extension by subclassing is impractical
- Want to add features without modifying existing code

### 🏗️ Structure
```
Component Interface
├── operation()
├── ConcreteComponent
│   └── operation()
└── Decorator
    ├── implements Component
    ├── has Component
    └── ConcreteDecorator
        └── operation() + additional behavior
```

### 💡 Key Components
1. **Component** - Interface for objects that can have responsibilities added
2. **ConcreteComponent** - Object to which additional responsibilities can be attached
3. **Decorator** - Maintains reference to Component and defines interface
4. **ConcreteDecorator** - Adds responsibilities to the component

### 📋 Implementation Details
```java
// Component
public interface Coffee {
    String getDescription();
    double getCost();
}

// ConcreteComponent
public class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Simple Coffee";
    }
    
    @Override
    public double getCost() {
        return 2.0;
    }
}

// Decorator
public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// ConcreteDecorator
public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }
    
    @Override
    public double getCost() {
        return coffee.getCost() + 0.5;
    }
}
```

### ✅ Advantages
- More flexible than inheritance
- Responsibilities can be added/removed at runtime
- Follows Single Responsibility Principle
- Allows for multiple decorations

### ❌ Disadvantages
- Can result in many small objects
- Can be complex to understand
- Debugging can be difficult

### 🔧 When to Use
- Adding features to objects dynamically
- When subclassing would result in explosion of classes
- GUI component enhancement
- Stream processing (Java I/O streams)

---

## Facade Pattern

### 📝 Definition
Provides a simplified interface to a complex subsystem. It defines a higher-level interface that makes the subsystem easier to use.

### 🎯 Problem It Solves
- Complex subsystem with many interfaces
- Need to provide simple interface to complex functionality
- Want to decouple clients from subsystem components

### 🏗️ Structure
```
Facade
├── operation()
└── uses multiple subsystem classes
    ├── SubsystemA
    ├── SubsystemB
    └── SubsystemC
```

### 💡 Key Components
1. **Facade** - Provides simple interface to complex subsystem
2. **Subsystem Classes** - Implement subsystem functionality
3. **Client** - Uses Facade instead of subsystem directly

### 📋 Implementation Details
```java
public class HomeTheaterFacade {
    private Amplifier amp;
    private Tuner tuner;
    private DvdPlayer dvd;
    private CdPlayer cd;
    private Projector projector;
    private Screen screen;
    private TheaterLights lights;
    private PopcornPopper popper;
    
    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        popper.on();
        popper.pop();
        lights.dim(10);
        screen.down();
        projector.on();
        projector.setInput(dvd);
        amp.on();
        amp.setDvd(dvd);
        amp.setSurroundSound();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }
    
    public void endMovie() {
        System.out.println("Shutting movie theater down...");
        popper.off();
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        dvd.stop();
        dvd.eject();
        dvd.off();
    }
}
```

### ✅ Advantages
- Simplifies complex interfaces
- Decouples client from subsystem
- Promotes loose coupling
- Easy to use and understand

### ❌ Disadvantages
- Can become a god object
- May limit access to advanced features
- Additional layer of abstraction

### 🔧 When to Use
- Complex subsystem simplification
- API wrappers
- Legacy system integration
- Layered architecture

---

## Proxy Pattern

### 📝 Definition
Provides a placeholder or surrogate for another object to control access to it. The proxy acts as an intermediary between the client and the real object.

### 🎯 Problem It Solves
- Control access to an object
- Add functionality without changing the object
- Lazy initialization of expensive objects
- Remote object access

### 🏗️ Structure
```
Subject Interface
├── request()
├── RealSubject
│   └── request()
└── Proxy
    ├── implements Subject
    ├── has RealSubject
    └── request() → controls access to RealSubject
```

### 💡 Key Components
1. **Subject** - Interface implemented by both RealSubject and Proxy
2. **RealSubject** - The actual object that proxy represents
3. **Proxy** - Controls access to RealSubject

### 📋 Implementation Details
```java
public interface Image {
    void display();
}

public class RealImage implements Image {
    private String fileName;
    
    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName);
    }
    
    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
    
    private void loadFromDisk(String fileName) {
        System.out.println("Loading " + fileName);
    }
}

public class ProxyImage implements Image {
    private RealImage realImage;
    private String fileName;
    
    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }
    
    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
```

### ✅ Advantages
- Controls access to the object
- Lazy initialization
- Additional functionality without changing object
- Security and access control

### ❌ Disadvantages
- Additional complexity
- Potential performance overhead
- May introduce delays

### 🔧 When to Use
- Virtual proxies (lazy loading)
- Protection proxies (access control)
- Remote proxies (network objects)
- Caching proxies

---

## Bridge Pattern

### 📝 Definition
Separates an abstraction from its implementation so that both can vary independently. It's used when you want to avoid permanent binding between an abstraction and its implementation.

### 🎯 Problem It Solves
- Avoid permanent binding between abstraction and implementation
- Share implementation among multiple objects
- Extend abstractions and implementations independently

### 🏗️ Structure
```
Abstraction
├── implementor
└── RefinedAbstraction
    └── uses Implementor
        ├── ConcreteImplementorA
        └── ConcreteImplementorB
```

### 💡 Key Components
1. **Abstraction** - Defines abstraction interface
2. **RefinedAbstraction** - Extends abstraction
3. **Implementor** - Interface for implementation classes
4. **ConcreteImplementor** - Concrete implementation

### 📋 Implementation Details
```java
// Implementor
public interface Device {
    boolean isEnabled();
    void enable();
    void disable();
    int getVolume();
    void setVolume(int volume);
}

// Abstraction
public class RemoteControl {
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
    
    public void volumeUp() {
        device.setVolume(device.getVolume() + 10);
    }
}

// RefinedAbstraction
public class AdvancedRemoteControl extends RemoteControl {
    public AdvancedRemoteControl(Device device) {
        super(device);
    }
    
    public void mute() {
        device.setVolume(0);
    }
}
```

### ✅ Advantages
- Decouples abstraction from implementation
- Both can vary independently
- Improved extensibility
- Hides implementation details from client

### ❌ Disadvantages
- Increased complexity
- More classes to maintain
- Indirection may impact performance

### 🔧 When to Use
- Platform-independent applications
- Database drivers
- Graphics and windowing systems
- Device drivers

---

## Composite Pattern

### 📝 Definition
Composes objects into tree structures to represent part-whole hierarchies. It lets clients treat individual objects and compositions uniformly.

### 🎯 Problem It Solves
- Represent part-whole hierarchies
- Treat individual and composite objects uniformly
- Build complex structures from simple components

### 🏗️ Structure
```
Component
├── operation()
├── Leaf
│   └── operation()
└── Composite
    ├── children: List<Component>
    ├── add(Component)
    ├── remove(Component)
    └── operation() → calls operation() on children
```

### 💡 Key Components
1. **Component** - Interface for all objects in composition
2. **Leaf** - Represents leaf objects with no children
3. **Composite** - Stores child components and implements child-related operations

### 📋 Implementation Details
```java
public abstract class FileSystemComponent {
    protected String name;
    
    public FileSystemComponent(String name) {
        this.name = name;
    }
    
    public abstract void display(int depth);
    public abstract long getSize();
    
    // Default implementations for composite operations
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException();
    }
    
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException();
    }
}

public class File extends FileSystemComponent {
    private long size;
    
    public File(String name, long size) {
        super(name);
        this.size = size;
    }
    
    @Override
    public void display(int depth) {
        System.out.println("-".repeat(depth) + name + " (" + size + " bytes)");
    }
    
    @Override
    public long getSize() {
        return size;
    }
}

public class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();
    
    public Directory(String name) {
        super(name);
    }
    
    @Override
    public void add(FileSystemComponent component) {
        children.add(component);
    }
    
    @Override
    public void display(int depth) {
        System.out.println("-".repeat(depth) + name + "/");
        for (FileSystemComponent child : children) {
            child.display(depth + 1);
        }
    }
    
    @Override
    public long getSize() {
        return children.stream().mapToLong(FileSystemComponent::getSize).sum();
    }
}
```

### ✅ Advantages
- Uniform treatment of individual and composite objects
- Easy to add new component types
- Simplifies client code
- Flexible structure

### ❌ Disadvantages
- Can make design overly general
- Difficult to restrict component types
- May impact performance for deep hierarchies

### 🔧 When to Use
- File systems
- GUI component hierarchies
- Organization structures
- Mathematical expressions

---

## Flyweight Pattern

### 📝 Definition
Minimizes memory usage by sharing efficiently among multiple objects that contain duplicate data. It separates intrinsic (shared) state from extrinsic (context-specific) state.

### 🎯 Problem It Solves
- Large number of similar objects consuming memory
- Need to reduce memory footprint
- Objects contain duplicate data

### 🏗️ Structure
```
Flyweight Interface
├── operation(extrinsicState)
├── ConcreteFlyweight
│   ├── intrinsicState
│   └── operation(extrinsicState)
└── FlyweightFactory
    ├── flyweights: Map
    └── getFlyweight(key) → returns shared flyweight
```

### 💡 Key Components
1. **Flyweight** - Interface for flyweights to receive extrinsic state
2. **ConcreteFlyweight** - Implements flyweight and stores intrinsic state
3. **FlyweightFactory** - Creates and manages flyweight instances
4. **Context** - Maintains extrinsic state

### 📋 Implementation Details
```java
public interface Character {
    void display(int row, int column, int fontSize, String color);
}

public class ConcreteCharacter implements Character {
    private char symbol; // Intrinsic state
    
    public ConcreteCharacter(char symbol) {
        this.symbol = symbol;
    }
    
    @Override
    public void display(int row, int column, int fontSize, String color) {
        System.out.println("Character: " + symbol + 
                          " at (" + row + "," + column + ")" +
                          " size: " + fontSize + " color: " + color);
    }
}

public class CharacterFactory {
    private static Map<java.lang.Character, Character> characters = new HashMap<>();
    
    public static Character getCharacter(char symbol) {
        Character character = characters.get(symbol);
        if (character == null) {
            character = new ConcreteCharacter(symbol);
            characters.put(symbol, character);
            System.out.println("Creating character: " + symbol);
        }
        return character;
    }
    
    public static int getCreatedCharactersCount() {
        return characters.size();
    }
}
```

### ✅ Advantages
- Reduces memory consumption
- Improves performance for large numbers of objects
- Centralizes state management
- Supports sharing

### ❌ Disadvantages
- Increased complexity
- May introduce computation overhead
- Difficult to maintain extrinsic state

### 🔧 When to Use
- Text editors (character objects)
- Game development (particle systems)
- Web browsers (DOM elements)
- Large datasets with repeated elements

---

## 🎓 Study Questions

1. **Adapter**: What's the difference between Object Adapter and Class Adapter?

2. **Decorator**: How does Decorator differ from Inheritance for extending functionality?

3. **Facade**: When might a Facade become an anti-pattern?

4. **Proxy**: What are the different types of proxies and their use cases?

5. **Bridge**: How does Bridge pattern differ from Adapter pattern?

6. **Composite**: How do you handle operations that don't make sense for leaf nodes?

7. **Flyweight**: What's the difference between intrinsic and extrinsic state?

## 🔗 Pattern Relationships

- **Adapter + Facade**: Adapter changes interface, Facade simplifies interface
- **Decorator + Composite**: Both use recursive composition
- **Proxy + Decorator**: Both add behavior, but Proxy controls access
- **Bridge + Strategy**: Both separate abstraction from implementation

## 🧪 Testing Your Knowledge

Test these patterns using the Spring Boot application:

```bash
curl http://localhost:8080/api/learning/patterns/adapter
curl http://localhost:8080/api/learning/patterns/decorator
curl http://localhost:8080/api/learning/patterns/facade
curl http://localhost:8080/api/learning/patterns/proxy
curl http://localhost:8080/api/learning/patterns/bridge
curl http://localhost:8080/api/learning/patterns/composite
curl http://localhost:8080/api/learning/patterns/flyweight
