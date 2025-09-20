package Adapter;

// Client Code
// Demonstrates the use of the Adapter to make a Car compatible with the Railroad interface
public class AdapterPatternExample {
    public static void main(String[] args) {
        Car car = new Car();
        Railroad railroad = new Adapter(car);
        railroad.vehicleMoving();
        // Using the additional method in Adapter
        if (railroad instanceof Adapter adapter) {
            adapter.stopVehicle();
        }

    }
}
