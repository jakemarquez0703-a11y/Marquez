import java.util.ArrayList;
import java.util.HashMap;

class MenuItem {
    private String name;
    private double price;
    private ArrayList<Integer> ratings;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
        this.ratings = new ArrayList<>();
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public ArrayList<Integer> getRatings() { return ratings; }

    public void addRating(int rating) {
        ratings.add(rating);
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) return 0.0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }

    @Override
    public String toString() {
        return name + " ($" + price + "), Avg Rating: " + String.format("%.2f", getAverageRating());
    }
}

class Restaurant {
    private HashMap<String, MenuItem> menu = new HashMap<>();

    // Add item to menu
    public void addMenuItem(String name, double price) {
        if (!menu.containsKey(name)) {
            menu.put(name, new MenuItem(name, price));
            System.out.println("Added: " + name + " ($" + price + ")");
        } else {
            System.out.println("Item already exists: " + name);
        }
    }

    // Remove item from menu
    public void removeMenuItem(String name) {
        if (menu.containsKey(name)) {
            menu.remove(name);
            System.out.println("Removed: " + name);
        } else {
            System.out.println("Item not found: " + name);
        }
    }

    // Add rating for a menu item
    public void addRating(String name, int rating) {
        MenuItem item = menu.get(name);
        if (item != null) {
            item.addRating(rating);
            System.out.println("Added rating " + rating + " for " + name);
        } else {
            System.out.println("Item not found: " + name);
        }
    }

    // Calculate average rating for all menu items
    public double getAverageRating() {
        if (menu.isEmpty()) return 0.0;
        double sum = 0.0;
        int count = 0;
        for (MenuItem item : menu.values()) {
            if (!item.getRatings().isEmpty()) {
                sum += item.getAverageRating();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    // Display menu
    public void displayMenu() {
        System.out.println("Menu:");
        for (MenuItem item : menu.values()) {
            System.out.println("  - " + item);
        }
        if (menu.isEmpty()) {
            System.out.println("  (No items on the menu)");
        }
    }
}

public class RestaurantDemo {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.addMenuItem("Pizza", 12.99);
        restaurant.addMenuItem("Burger", 9.99);
        restaurant.addMenuItem("Salad", 7.49);

        restaurant.addRating("Pizza", 5);
        restaurant.addRating("Pizza", 4);
        restaurant.addRating("Burger", 3);
        restaurant.addRating("Salad", 4);
        restaurant.addRating("Salad", 5);

        restaurant.displayMenu();

        System.out.printf("Average rating for all menu items: %.2f%n", restaurant.getAverageRating());

        restaurant.removeMenuItem("Burger");
        restaurant.displayMenu();
    }
}