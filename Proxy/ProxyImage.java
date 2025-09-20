package Proxy;

/**
 * ProxyImage: The proxy object that controls access to RealImage.
 * Loads the image only when needed.
 */
public class ProxyImage implements Image {
    private RealImage realImage;
    private final String fileName;
    public ProxyImage(String fileName) {
        this.fileName = fileName;
        // this.fileName; initializes the fileName attribute of the ProxyImage class
        // It does not load the RealImage at this point
        // This is the key aspect of the Proxy pattern: delaying the creation of the RealImage until it's actually needed
        // The RealImage will only be created when the display method is called
    }
    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
            // realImage is created only when display is called for the first time
        }
        // Delegating the display call to the realImage
        realImage.display();
    }
}
