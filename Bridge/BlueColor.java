package Bridge;

/**
 * Concrete Implementor: BlueColor
 * Implements the Color interface and provides blue color.
 */
public class BlueColor implements Color {
    @Override
    public String applyColor() {
        return "Blue";
    }
}
