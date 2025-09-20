package Bridge;

/**
 * Refined Abstraction: Square
 * Implements the draw method and uses the Color implementor.
 */
public class Square extends Shape {
    public Square(Color color) {
        super(color);
        // super(color); calls the constructor of the Shape class to initialize the color attribute
    }
    @Override
    public String draw() {
        return "Drawing a Square with color " + color.applyColor();
    }
}
