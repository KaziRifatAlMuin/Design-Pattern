package Proxy;

/**
 * Subject interface for Proxy pattern.
 * Declares the display method for images.
 */
public interface Image {
    void display();
    // display method to be implemented by RealImage and ProxyImage
}
