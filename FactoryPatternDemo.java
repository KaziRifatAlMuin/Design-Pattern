public class FactoryPatternDemo {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("RECTANGLE");
        shape1.draw();

        Shape shape2 = factory.getShape("SQUARE");
        shape2.draw();

        Shape shape3 = factory.getShape("CIRCLE");
        shape3.draw();

        // Easily add new shapes:
        Shape shape4 = factory.getShape("TRIANGLE"); // returns null, but you can add Triangle class without changing client code
        if (shape4 != null) shape4.draw();

        // How to add a new shape:
        // 1. Create a new class that implements Shape interface (e.g., Triangle.java)
        // 2. Update ShapeFactory to include the new shape type in getShape method
        // 3. No changes needed in client code (FactoryPatternDemo)
        
    }
}
