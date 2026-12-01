package vehicle;

public class Bike extends Vehicle {
    private int mileage;

    public Bike(String brand, String model, int mileage) {
        super(brand, model);
        this.mileage = mileage;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Mileage: " + mileage + " km/l");
    }
}
