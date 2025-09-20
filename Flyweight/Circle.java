package Flyweight;

/**
 * Circle class implements Shape and represents a circle with a color.
 * Used as a flyweight object.
 */
public class Circle implements Shape {
    private final String color;
    public Circle(String color) {
        this.color = color;
        // Simulate a resource-intensive object creation
    }
    @Override
    public void draw() {
        System.out.println("Drawing Circle with color: " + color);
    }
}
