package Bridge;

/**
 * Abstraction: Shape
 * Holds a reference to a Color implementor and delegates coloring to it.
 * This allows Shape and Color to vary independently.
 */
public abstract class Shape {
    protected Color color;
    public Shape(Color color) {
        this.color = color;
        // This constructor initializes the color attribute with the provided Color implementor.
        // This is the superclass for specific shapes like Circle and Square.
    }
    public abstract String draw();
}
