package Flyweight;
import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory for creating and managing Circle objects.
 * Ensures that circles with the same color are shared.
 */
public class ShapeFactory {
    private static final Map<String, Shape> circleMap = new HashMap<>();
    public static Shape getCircle(String color) {
        Circle circle = (Circle) circleMap.get(color);
        if (circle == null) {
            circle = new Circle(color);
            circleMap.put(color, circle);
            System.out.println("Creating new Circle with color: " + color);
        } else {
            System.out.println("Returning the already existing circle of color: " + color);
        }
        return circle;
    }
}
