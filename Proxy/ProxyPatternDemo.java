package Proxy;

/**
 * ProxyPatternDemo: Demonstrates the Proxy Design Pattern.
 * The proxy controls access to the real image and loads it only when needed.
 */
public class ProxyPatternDemo {
    public static void main(String[] args) {
        Image image = new ProxyImage("test_10mb.jpg"); // ProxyImage is created
        // image will be loaded from disk
        image.display();
        System.out.println("");
        // image will not be loaded from disk
        image.display();
        // Here, the second call to display does not trigger a load from disk
        image.display();
        // The RealImage is already loaded, so it will be displayed directly
    }
}
