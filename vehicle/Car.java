package vehicle;

public class Car extends Vehicle {
    private int seats;

    public Car(String brand, String model, int seats) {
        super(brand, model);
        this.seats = seats;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Seats: " + seats);
    }
}
