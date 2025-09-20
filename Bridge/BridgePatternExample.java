package Bridge;

/**
 * BridgePatternExample demonstrates the Bridge Design Pattern.
 * The Bridge pattern decouples abstraction (Shape) from implementation (Color),
 * allowing both to vary independently.
 */
public class BridgePatternExample {
    public static void main(String[] args) {
        Color redColor = new RedColor();
        Color blueColor = new BlueColor();
        Shape circle = new Circle(redColor);
        Shape square = new Square(blueColor);
        System.out.println(circle.draw()); // Output: Drawing a Circle with color Red
        System.out.println(square.draw()); // Output: Drawing a Square with color Blue

        // More shape and color combinations can be created easily
        Shape anotherCircle = new Circle(blueColor);
        System.out.println(anotherCircle.draw()); // Output: Drawing a Circle with color Blue
        Shape anotherSquare = new Square(redColor);
        System.out.println(anotherSquare.draw()); // Output: Drawing a Square with color Red

        // More shapes can be added without modifying existing code
    }
}
