class ElectronicsProduct {
    private String productID;
    private String name;
    private double price;
    private double discount; // as a percentage, e.g. 10 for 10%

    // Constructor
    public ElectronicsProduct(String productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
        this.discount = 0.0;
    }

    // Getters
    public String getProductID() { return productID; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    // Apply a discount (percentage value)
    public void applyDiscount(double discountPercent) {
        if(discountPercent >= 0 && discountPercent <= 100) {
            this.discount = discountPercent;
            System.out.println("Applied discount of " + discountPercent + "% to " + name);
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }

    // Calculate final price after discount
    public double calculateFinalPrice() {
        return price * (1 - discount / 100);
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.printf("Original Price: $%.2f\n", price);
        System.out.println("Discount: " + discount + "%");
        System.out.printf("Final Price: $%.2f\n", calculateFinalPrice());
    }
}

class WashingMachine extends ElectronicsProduct {
    private int warrantyPeriod; // in months

    public WashingMachine(String productID, String name, double price, int warrantyPeriod) {
        super(productID, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    // Extend warranty by given number of months
    public void extendWarranty(int months) {
        if(months > 0) {
            warrantyPeriod += months;
            System.out.println("Warranty extended by " + months + " months. New warranty: " + warrantyPeriod + " months.");
        } else {
            System.out.println("Invalid warranty extension period.");
        }
    }

    public int getWarrantyPeriod() { return warrantyPeriod; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
    }
}

public class ElectronicsProductDemo {
    public static void main(String[] args) {
        ElectronicsProduct ep = new ElectronicsProduct("E123", "Smartphone", 699.99);
        ep.applyDiscount(10);
        ep.displayDetails();

        System.out.println();

        WashingMachine wm = new WashingMachine("WM456", "LG Washing Machine", 899.99, 24);
        wm.applyDiscount(15);
        wm.displayDetails();
        wm.extendWarranty(12);
        wm.displayDetails();
    }
}