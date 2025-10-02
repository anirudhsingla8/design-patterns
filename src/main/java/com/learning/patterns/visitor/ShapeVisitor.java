package com.learning.patterns.visitor;

// Visitor Pattern - Separates algorithms from objects on which they operate
public interface ShapeVisitor {
    String visit(Circle circle);
    String visit(Rectangle rectangle);
    String visit(Triangle triangle);
}

// Concrete Visitor - Area Calculator
class AreaCalculator implements ShapeVisitor {
    @Override
    public String visit(Circle circle) {
        double area = Math.PI * circle.getRadius() * circle.getRadius();
        return String.format("Circle area: %.2f", area);
    }
    
    @Override
    public String visit(Rectangle rectangle) {
        double area = rectangle.getWidth() * rectangle.getHeight();
        return String.format("Rectangle area: %.2f", area);
    }
    
    @Override
    public String visit(Triangle triangle) {
        double area = 0.5 * triangle.getBase() * triangle.getHeight();
        return String.format("Triangle area: %.2f", area);
    }
}

// Concrete Visitor - Perimeter Calculator
class PerimeterCalculator implements ShapeVisitor {
    @Override
    public String visit(Circle circle) {
        double perimeter = 2 * Math.PI * circle.getRadius();
        return String.format("Circle perimeter: %.2f", perimeter);
    }
    
    @Override
    public String visit(Rectangle rectangle) {
        double perimeter = 2 * (rectangle.getWidth() + rectangle.getHeight());
        return String.format("Rectangle perimeter: %.2f", perimeter);
    }
    
    @Override
    public String visit(Triangle triangle) {
        // Assuming equilateral triangle for simplicity
        double side = Math.sqrt((triangle.getBase() * triangle.getBase()) + 
                               (triangle.getHeight() * triangle.getHeight()));
        double perimeter = triangle.getBase() + (2 * side);
        return String.format("Triangle perimeter: %.2f", perimeter);
    }
}

// Element interface
interface Shape {
    String accept(ShapeVisitor visitor);
}

// Concrete Element - Circle
class Circle implements Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    @Override
    public String accept(ShapeVisitor visitor) {
        return visitor.visit(this);
    }
}

// Concrete Element - Rectangle
class Rectangle implements Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public String accept(ShapeVisitor visitor) {
        return visitor.visit(this);
    }
}

// Concrete Element - Triangle
class Triangle implements Shape {
    private double base;
    private double height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    public double getBase() {
        return base;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public String accept(ShapeVisitor visitor) {
        return visitor.visit(this);
    }
}

// Drawing Visitor
class DrawingVisitor implements ShapeVisitor {
    @Override
    public String visit(Circle circle) {
        return "Drawing a circle with radius " + circle.getRadius();
    }
    
    @Override
    public String visit(Rectangle rectangle) {
        return "Drawing a rectangle " + rectangle.getWidth() + "x" + rectangle.getHeight();
    }
    
    @Override
    public String visit(Triangle triangle) {
        return "Drawing a triangle with base " + triangle.getBase() + " and height " + triangle.getHeight();
    }
}
