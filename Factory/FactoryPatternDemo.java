public class FactoryPatternDemo {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("RECTANGLE");
        shape1.draw();

        Shape shape2 = factory.getShape("SQUARE");
        shape2.draw();

        Shape shape3 = factory.getShape("CIRCLE");
        shape3.draw();

        // Example for a non-existent shape
        Shape shape4 = factory.getShape("TRIANGLE");
        if (shape4 != null) shape4.draw();
    }
}
