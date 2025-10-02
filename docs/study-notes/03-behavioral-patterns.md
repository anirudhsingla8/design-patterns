# Behavioral Design Patterns Study Guide

Behavioral patterns are concerned with algorithms and the assignment of responsibilities between objects. They help define how objects interact and communicate with each other.

## 📚 Overview

Behavioral patterns focus on:
- **Communication** between objects
- **Responsibility assignment**
- **Algorithm encapsulation**
- **Object collaboration**

## 🎯 Patterns Covered

### 1. Observer Pattern ⭐
**Location**: `patterns/observer/`

**Purpose**: Define a one-to-many dependency between objects so that when one object changes state, all dependents are notified automatically.

**Real-world Example**: News agency notifying subscribers (mobile apps, websites, email services)

**Key Components**:
- `Observer`: Interface for objects that should be notified
- `Subject`: Interface for objects being observed
- `NewsAgency`: Concrete subject that maintains state
- `MobileApp`, `Website`, `EmailNotificationService`: Concrete observers

**When to Use**:
- When changes to one object require changing many others
- When an object should notify other objects without knowing who they are
- When you want loose coupling between interacting objects

**Benefits**:
- Loose coupling between subject and observers
- Dynamic relationships (can add/remove observers at runtime)
- Broadcast communication

### 2. Strategy Pattern ⭐
**Location**: `patterns/strategy/`

**Purpose**: Define a family of algorithms, encapsulate each one, and make them interchangeable at runtime.

**Real-world Example**: Payment processing with different methods (Credit Card, PayPal)

**Key Components**:
- `PaymentStrategy`: Strategy interface
- `CreditCardPayment`, `PayPalPayment`: Concrete strategies
- `PaymentContext`: Context that uses strategies

**When to Use**:
- When you have multiple ways to perform a task
- When you want to avoid conditional statements for algorithm selection
- When algorithms should be interchangeable at runtime

**Benefits**:
- Eliminates conditional statements
- Easy to add new algorithms
- Algorithms can be tested independently

### 3. Command Pattern ⭐
**Location**: `patterns/command/`

**Purpose**: Encapsulate a request as an object, allowing you to parameterize clients with different requests, queue operations, and support undo operations.

**Real-world Example**: Remote control for lights with on/off commands

**Key Components**:
- `Command`: Command interface
- `LightOnCommand`, `LightOffCommand`: Concrete commands
- `Light`: Receiver that performs the actual work
- `RemoteControl`: Invoker that calls commands

**When to Use**:
- When you want to parameterize objects with operations
- When you need to queue, log, or undo operations
- When you want to decouple the object that invokes the operation from the one that performs it

**Benefits**:
- Decouples invoker from receiver
- Easy to add new commands
- Supports undo/redo operations
- Can be used for logging and queuing

### 4. Template Method Pattern ⭐
**Location**: `patterns/template/`

**Purpose**: Define the skeleton of an algorithm in a base class, letting subclasses override specific steps without changing the algorithm's structure.

**Real-world Example**: Data processing with different formats (CSV, XML)

**Key Components**:
- `DataProcessor`: Abstract class with template method
- `CSVDataProcessor`, `XMLDataProcessor`: Concrete implementations

**When to Use**:
- When you have an algorithm with common steps but some variations
- When you want to avoid code duplication in similar algorithms
- When you want to control which parts of an algorithm can be overridden

**Benefits**:
- Code reuse through inheritance
- Controls algorithm structure
- Easy to add new variations

### 5. State Pattern ⭐
**Location**: `patterns/state/`

**Purpose**: Allow an object to alter its behavior when its internal state changes. The object will appear to change its class.

**Real-world Example**: Vending machine with different states (idle, has money, dispensing)

**When to Use**:
- When an object's behavior depends on its state
- When you have complex conditional statements based on object state
- When state transitions are well-defined

**Benefits**:
- Eliminates complex conditional statements
- Makes state transitions explicit
- Easy to add new states

### 6. Chain of Responsibility Pattern ⭐
**Location**: `patterns/chainofresponsibility/`

**Purpose**: Pass requests along a chain of handlers until one handles it.

**Real-world Example**: Support ticket system with different levels (L1, L2, L3)

**Key Components**:
- `SupportHandler`: Abstract handler
- `Level1Support`, `Level2Support`, `Level3Support`: Concrete handlers
- `SupportTicket`: Request object

**When to Use**:
- When multiple objects can handle a request
- When you want to decouple sender from receiver
- When the set of handlers should be specified dynamically

**Benefits**:
- Decouples sender from receiver
- Flexible chain configuration
- Easy to add new handlers

### 7. Iterator Pattern ⭐
**Location**: `patterns/iterator/`

**Purpose**: Provide a way to access elements of a collection sequentially without exposing its underlying representation.

**Real-world Example**: Book collection with custom iteration

**When to Use**:
- When you want to access collection elements without exposing internal structure
- When you need multiple traversal methods for a collection
- When you want a uniform interface for traversing different collections

**Benefits**:
- Hides internal collection structure
- Supports multiple simultaneous traversals
- Uniform interface for different collections

### 8. Mediator Pattern ⭐
**Location**: `patterns/mediator/`

**Purpose**: Define how objects interact with each other through a mediator object instead of directly.

**Real-world Example**: Chat room where users communicate through a mediator

**When to Use**:
- When objects communicate in complex ways
- When you want to reduce dependencies between communicating objects
- When behavior distributed between classes should be customizable

**Benefits**:
- Reduces dependencies between objects
- Centralizes complex communications
- Easy to understand object interactions

### 9. Memento Pattern ⭐
**Location**: `patterns/memento/`

**Purpose**: Capture and restore an object's internal state without violating encapsulation.

**Real-world Example**: Text editor with undo functionality

**When to Use**:
- When you need to save/restore object state
- When you want to implement undo functionality
- When direct access to object state would violate encapsulation

**Benefits**:
- Preserves encapsulation
- Simplifies originator class
- Easy to implement undo/redo

### 10. Visitor Pattern ⭐
**Location**: `patterns/visitor/`

**Purpose**: Define new operations on objects without changing their classes.

**Real-world Example**: Shape calculations (area, perimeter) using visitors

**When to Use**:
- When you need to perform operations on objects of different types
- When you want to add new operations without changing existing classes
- When operations are not related to the objects they operate on

**Benefits**:
- Easy to add new operations
- Groups related operations
- Can work with objects from different hierarchies

### 11. Interpreter Pattern ⭐
**Location**: `patterns/interpreter/`

**Purpose**: Define a grammar for a language and provide an interpreter to process sentences in that language.

**Real-world Example**: Mathematical expression evaluator

**When to Use**:
- When you have a simple grammar to interpret
- When efficiency is not a primary concern
- When you want to represent grammar rules as classes

**Benefits**:
- Easy to change and extend grammar
- Grammar rules are explicit in code
- Can build complex interpreters from simple ones

## 🎓 Learning Path

### Beginner Level:
1. **Observer Pattern** - Start with event handling concepts
2. **Strategy Pattern** - Learn algorithm encapsulation
3. **Command Pattern** - Understand request encapsulation

### Intermediate Level:
4. **Template Method** - Learn algorithm structure control
5. **State Pattern** - Understand state-dependent behavior
6. **Chain of Responsibility** - Learn request handling chains

### Advanced Level:
7. **Iterator Pattern** - Master collection traversal
8. **Mediator Pattern** - Understand complex object interactions
9. **Memento Pattern** - Learn state preservation
10. **Visitor Pattern** - Master operation separation
11. **Interpreter Pattern** - Understand language processing

## 🔍 Pattern Relationships

### Complementary Patterns:
- **Observer + Command**: Event handling with undoable operations
- **Strategy + State**: Different algorithms for different states
- **Chain of Responsibility + Command**: Request handling with command objects
- **Visitor + Iterator**: Processing collections with operations

### Alternative Patterns:
- **State vs Strategy**: State changes behavior, Strategy changes algorithm
- **Command vs Strategy**: Command encapsulates requests, Strategy encapsulates algorithms
- **Observer vs Mediator**: Observer is one-to-many, Mediator is many-to-many

## 🚀 Best Practices

### Do:
- Choose patterns based on the specific problem
- Consider pattern combinations for complex scenarios
- Keep interfaces simple and focused
- Document pattern usage and intent

### Don't:
- Force patterns where they're not needed
- Mix too many patterns without clear purpose
- Ignore performance implications
- Make patterns overly complex

## 📖 Study Tips

1. **Understand the Problem**: Each pattern solves a specific type of problem
2. **Practice Implementation**: Code each pattern from scratch
3. **Identify Use Cases**: Look for these patterns in real applications
4. **Compare Patterns**: Understand when to use one pattern over another
5. **Combine Patterns**: Learn how patterns work together

## 🎯 Key Takeaways

- **Behavioral patterns focus on object interaction and responsibility**
- **They help create flexible and maintainable communication between objects**
- **Each pattern addresses specific behavioral concerns**
- **Understanding when NOT to use a pattern is as important as knowing when to use it**
- **Patterns often work better in combination than in isolation**

Remember: The goal is not to use as many patterns as possible, but to use the right pattern for the right problem! 🎯
