public class ShapeFactory {
    public Shape getShape(String shapeType) {
        if (shapeType == null) return null;
        return switch (shapeType.toUpperCase()) {
            case "RECTANGLE" -> new Rectangle();
            case "SQUARE" -> new Square();
            case "CIRCLE" -> new Circle();
            default -> null;
        };
    }
}
