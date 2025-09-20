package Bridge;

/**
 * Refined Abstraction: Circle
 * Implements the draw method and uses the Color implementor.
 */
public class Circle extends Shape {
    public Circle(Color color) {
        super(color);
        // super(color); calls the constructor of the Shape class to initialize the color attribute
    }
    @Override
    public String draw() {
        return "Drawing a Circle with color " + color.applyColor();
    }
}
