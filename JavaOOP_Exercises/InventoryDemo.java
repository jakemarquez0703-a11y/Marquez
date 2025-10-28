import java.util.ArrayList;

class Product {
    private String name;
    private int quantity;
    private int lowThreshold;

    // Constructor
    public Product(String name, int quantity, int lowThreshold) {
        this.name = name;
        this.quantity = quantity;
        this.lowThreshold = lowThreshold;
    }

    // Getters
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getLowThreshold() { return lowThreshold; }

    // Set quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Check if product is low in inventory
    public boolean isLowInventory() {
        return quantity <= lowThreshold;
    }

    @Override
    public String toString() {
        return name + " (Qty: " + quantity + ")";
    }
}

class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    // Add a product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Added: " + product);
    }

    // Remove a product by name
    public void removeProduct(String name) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().equalsIgnoreCase(name)) {
                System.out.println("Removed: " + products.get(i));
                products.remove(i);
                return;
            }
        }
        System.out.println("Product not found: " + name);
    }

    // Check for low inventory products
    public void checkLowInventory() {
        System.out.println("Low Inventory Products:");
        boolean found = false;
        for (Product p : products) {
            if (p.isLowInventory()) {
                System.out.println("  - " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (No products with low inventory)");
        }
    }

    // Display all products
    public void displayProducts() {
        System.out.println("Inventory:");
        for (Product p : products) {
            System.out.println("  - " + p);
        }
        if (products.isEmpty()) {
            System.out.println("  (No products in inventory)");
        }
    }
}

public class InventoryDemo {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        Product prod1 = new Product("Laptop", 5, 3);
        Product prod2 = new Product("Mouse", 20, 5);
        Product prod3 = new Product("Keyboard", 2, 4);

        // Add products
        inventory.addProduct(prod1);
        inventory.addProduct(prod2);
        inventory.addProduct(prod3);

        // Display all products
        inventory.displayProducts();

        // Check for low inventory
        inventory.checkLowInventory();

        // Remove a product
        inventory.removeProduct("Mouse");

        // Display all products again
        inventory.displayProducts();
    }
}