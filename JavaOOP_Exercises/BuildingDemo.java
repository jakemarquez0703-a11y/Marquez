class Building {
    private String address;
    private int numberOfFloors;
    private double totalArea; // in square meters

    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.totalArea = totalArea;
    }

    public String getAddress() { return address; }
    public int getNumberOfFloors() { return numberOfFloors; }
    public double getTotalArea() { return totalArea; }

    public void displayDetails() {
        System.out.println("Address: " + address);
        System.out.println("Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sq m");
    }
}

class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double rentPerApartment;

    public ResidentialBuilding(String address, int numberOfFloors, double totalArea,
                              int numberOfApartments, double rentPerApartment) {
        super(address, numberOfFloors, totalArea);
        this.numberOfApartments = numberOfApartments;
        this.rentPerApartment = rentPerApartment;
    }

    public int getNumberOfApartments() { return numberOfApartments; }
    public double getRentPerApartment() { return rentPerApartment; }

    public double calculateTotalRent() {
        return numberOfApartments * rentPerApartment;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Residential Building:");
        System.out.println("Number of Apartments: " + numberOfApartments);
        System.out.printf("Rent per Apartment: $%.2f\n", rentPerApartment);
        System.out.printf("Total Rent: $%.2f\n", calculateTotalRent());
    }
}

class CommercialBuilding extends Building {
    private double officeSpace; // in square meters
    private double rentPerSqMeter;

    public CommercialBuilding(String address, int numberOfFloors, double totalArea,
                             double officeSpace, double rentPerSqMeter) {
        super(address, numberOfFloors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqMeter = rentPerSqMeter;
    }

    public double getOfficeSpace() { return officeSpace; }
    public double getRentPerSqMeter() { return rentPerSqMeter; }

    public double calculateTotalRent() {
        return officeSpace * rentPerSqMeter;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Commercial Building:");
        System.out.println("Office Space: " + officeSpace + " sq m");
        System.out.printf("Rent per Sq Meter: $%.2f\n", rentPerSqMeter);
        System.out.printf("Total Rent: $%.2f\n", calculateTotalRent());
    }
}

public class BuildingDemo {
    public static void main(String[] args) {
        ResidentialBuilding res = new ResidentialBuilding(
                "123 Main St", 10, 2500.0, 40, 1200.0);

        CommercialBuilding com = new CommercialBuilding(
                "456 Market Ave", 12, 5000.0, 3000.0, 15.0);

        System.out.println("Residential Building Details:");
        res.displayDetails();
        System.out.println();

        System.out.println("Commercial Building Details:");
        com.displayDetails();
    }
}