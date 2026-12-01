package vehicle;

public class Truck extends Vehicle {
    private int capacity;

    public Truck(String brand, String model, int capacity) {
        super(brand, model);
        this.capacity = capacity;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity + " tons");
    }
}
