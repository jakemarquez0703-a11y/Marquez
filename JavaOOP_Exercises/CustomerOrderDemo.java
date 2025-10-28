import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class CustomerOrder {
    private String orderId;
    private String customer;
    private LocalDate orderDate;

    public CustomerOrder(String orderId, String customer, LocalDate orderDate) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
    }

    public String getOrderId() { return orderId; }
    public String getCustomer() { return customer; }
    public LocalDate getOrderDate() { return orderDate; }

    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer);
        System.out.println("Order Date: " + orderDate);
    }
}

class OnlineOrder extends CustomerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    public OnlineOrder(String orderId, String customer, LocalDate orderDate,
                      String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Order placed";
    }

    public String getDeliveryAddress() { return deliveryAddress; }
    public String getTrackingNumber() { return trackingNumber; }
    public String getTrackingStatus() { return trackingStatus; }

    // Simple delivery time calculation based on address (mock logic)
    public int calculateDeliveryTime() {
        // If address contains "New York", 2 days; "California", 5 days; else 7 days
        if (deliveryAddress.toLowerCase().contains("new york")) {
            return 2;
        } else if (deliveryAddress.toLowerCase().contains("california")) {
            return 5;
        } else {
            return 7;
        }
    }

    public void updateTrackingStatus(String newStatus) {
        this.trackingStatus = newStatus;
        System.out.println("Tracking Status updated to: " + newStatus);
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
        int days = calculateDeliveryTime();
        LocalDate estimatedDelivery = getOrderDate().plusDays(days);
        System.out.println("Estimated Delivery Time: " + days + " days (" + estimatedDelivery + ")");
    }
}

public class CustomerOrderDemo {
    public static void main(String[] args) {
        CustomerOrder order1 = new CustomerOrder("ORD001", "Alice", LocalDate.of(2025, 10, 28));
        OnlineOrder onlineOrder = new OnlineOrder("ORD002", "Bob", LocalDate.of(2025, 10, 28),
                "123 Main St, New York, NY", "TRACK123456");

        System.out.println("Customer Order Details:");
        order1.displayOrderDetails();

        System.out.println("\nOnline Order Details:");
        onlineOrder.displayOrderDetails();

        onlineOrder.updateTrackingStatus("Shipped");
        onlineOrder.displayOrderDetails();
    }
}