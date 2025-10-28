class TrafficLight {
    private String color;
    private int duration; // Duration in seconds

    // Constructor
    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    // Getter for color
    public String getColor() {
        return color;
    }

    // Getter for duration
    public int getDuration() {
        return duration;
    }

    // Method to change the color and set new duration
    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
    }

    // Method to check if the light is red
    public boolean isRed() {
        return color.equalsIgnoreCase("Red");
    }

    // Method to check if the light is green
    public boolean isGreen() {
        return color.equalsIgnoreCase("Green");
    }
}

public class TrafficLightDemo {
    public static void main(String[] args) {
        // Create a TrafficLight instance
        TrafficLight light = new TrafficLight("Red", 30);

        // Print initial state
        System.out.println("Color: " + light.getColor());
        System.out.println("Duration: " + light.getDuration() + " seconds");
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());

        // Change to green
        light.changeColor("Green", 45);

        // Print updated state
        System.out.println("\nAfter change:");
        System.out.println("Color: " + light.getColor());
        System.out.println("Duration: " + light.getDuration() + " seconds");
        System.out.println("Is red? " + light.isRed());
        System.out.println("Is green? " + light.isGreen());
    }
}