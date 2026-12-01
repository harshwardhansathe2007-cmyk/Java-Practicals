package vehicle;

// Abstract base class
public abstract class Vehicle {
    protected String brand;
    protected String model;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Abstract method - every subclass must override it
    public abstract void displayDetails();
}
