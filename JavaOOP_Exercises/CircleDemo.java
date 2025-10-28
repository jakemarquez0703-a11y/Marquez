class Circle {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}

public class CircleDemo {
    public static void main(String[] args) {
        // Create a Circle instance
        Circle circle = new Circle(4.0);

        // Print area and circumference
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());

        // Modify the radius
        circle.setRadius(7.5);

        // Print updated area and circumference
        System.out.println("\nUpdated Radius: " + circle.getRadius());
        System.out.println("Updated Area: " + circle.getArea());
        System.out.println("Updated Circumference: " + circle.getCircumference());
    }
}