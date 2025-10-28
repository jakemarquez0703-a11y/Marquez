import java.util.ArrayList;

class Customer {
    private String name;
    private String email;
    private ArrayList<Double> purchaseHistory;

    // Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    // Add a purchase amount to the history
    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.println("Purchase of $" + amount + " added for " + name);
        } else {
            System.out.println("Purchase amount must be positive.");
        }
    }

    // Calculate total expenditure
    public double getTotalExpenditure() {
        double total = 0.0;
        for (double purchase : purchaseHistory) {
            total += purchase;
        }
        return total;
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public ArrayList<Double> getPurchaseHistory() { return purchaseHistory; }
}

// Subclass LoyalCustomer
class LoyalCustomer extends Customer {
    private double discountRate; // As a percentage (e.g., 10 for 10%)

    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

    // Apply discount to total expenditure
    public double getDiscountedExpenditure() {
        double total = getTotalExpenditure();
        double discount = total * (discountRate / 100);
        return total - discount;
    }

    public double getDiscountRate() { return discountRate; }
}

public class CustomerDemo {
    public static void main(String[] args) {
        Customer cust1 = new Customer("Alice", "alice@example.com");
        cust1.addPurchase(120.50);
        cust1.addPurchase(80.00);
        cust1.addPurchase(45.30);

        System.out.println(cust1.getName() + " (" + cust1.getEmail() + ")");
        System.out.println("Total expenditure: $" + cust1.getTotalExpenditure());

        LoyalCustomer cust2 = new LoyalCustomer("Bob", "bob@example.com", 15.0);
        cust2.addPurchase(200.00);
        cust2.addPurchase(150.00);

        System.out.println("\n" + cust2.getName() + " (" + cust2.getEmail() + ")");
        System.out.println("Total expenditure: $" + cust2.getTotalExpenditure());
        System.out.println("Discount Rate: " + cust2.getDiscountRate() + "%");
        System.out.println("Expenditure after discount: $" + cust2.getDiscountedExpenditure());
    }
}