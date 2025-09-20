package Flyweight;

/**
 * FlyweightPatternExample demonstrates the Flyweight Design Pattern.
 * The factory shares Circle objects with the same color to save memory.
 */
public class FlyweightPatternExample {
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        // Using the flyweight factory to get circles with different colors
        Shape redCircle = ShapeFactory.getCircle("Red");
        Shape greenCircle = ShapeFactory.getCircle("Green");
        Shape blueCircle = ShapeFactory.getCircle("Blue");

        redCircle.draw();
        greenCircle.draw();
        blueCircle.draw();


        System.out.println();
        System.out.println("Reusing existing circles: ");
        
        // Reusing existing circles
        Shape redCircleAgain = ShapeFactory.getCircle("Red"); // Reusing
        Shape greenCircleAgain = ShapeFactory.getCircle("Green"); // Reusing
        Shape blueCircleAgain = ShapeFactory.getCircle("Blue"); // Reusing

        redCircleAgain.draw();
        greenCircleAgain.draw();
        blueCircleAgain.draw();
    }
}
