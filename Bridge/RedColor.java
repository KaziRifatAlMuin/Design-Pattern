package Bridge;

/**
 * Concrete Implementor: RedColor
 * Implements the Color interface and provides red color.
 */
public class RedColor implements Color {
    @Override
    public String applyColor() {
        return "Red";
    }
}
