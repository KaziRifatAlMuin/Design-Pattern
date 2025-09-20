package Bridge;

/**
 * Implementor interface for color.
 * Bridge pattern allows abstraction (Shape) and implementation (Color) to vary independently.
 */
public interface Color {
    String applyColor();
    // applyColor method to be implemented by concrete colors like RedColor and BlueColor
}
