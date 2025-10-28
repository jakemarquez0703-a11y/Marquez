class Vehicle {
    private String make;
    private String model;
    private int year;

    // Constructor
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Getters
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    // Method to display details (to be overridden)
    public void displayDetails() {
        System.out.println("Vehicle: " + year + " " + make + " " + model);
    }
}

class Car extends Vehicle {
    private double trunkSize; // in cubic feet

    public Car(String make, String model, int year, double trunkSize) {
        super(make, model, year);
        this.trunkSize = trunkSize;
    }

    public double getTrunkSize() { return trunkSize; }

    @Override
    public void displayDetails() {
        System.out.println("Car: " + getYear() + " " + getMake() + " " + getModel() +
                           ", Trunk Size: " + trunkSize + " cu ft");
    }
}

class Truck extends Vehicle {
    private double payloadCapacity; // in pounds

    public Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }

    public double getPayloadCapacity() { return payloadCapacity; }

    @Override
    public void displayDetails() {
        System.out.println("Truck: " + getYear() + " " + getMake() + " " + getModel() +
                           ", Payload Capacity: " + payloadCapacity + " lbs");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 2022, 15.1);
        Truck truck = new Truck("Ford", "F-150", 2021, 3000);

        car.displayDetails();
        truck.displayDetails();
    }
}