package Adapter;

// Adapter Class
// Implements the Target Interface and holds an instance of the Adaptee
public class Adapter implements Railroad {
    private final Car car;
    public Adapter(Car car) {
        this.car = car;
    }
    @Override
    public void vehicleMoving() {
        car.drive();
    }
    // Additional methods can be added here if needed
    public void stopVehicle() {
        System.out.println("Stopping the vehicle");
    }

}
