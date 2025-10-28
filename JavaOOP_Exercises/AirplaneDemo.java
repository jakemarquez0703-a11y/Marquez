import java.time.LocalTime;

class Airplane {
    private String flightNumber;
    private String destination;
    private LocalTime departureTime;
    private boolean delayed;

    // Constructor
    public Airplane(String flightNumber, String destination, LocalTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;
    }

    // Getters
    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }
    public LocalTime getDepartureTime() { return departureTime; }

    // Method to check flight status
    public String getFlightStatus() {
        if (delayed) {
            return "Delayed";
        } else if (LocalTime.now().isBefore(departureTime)) {
            return "On Time";
        } else {
            return "Departed";
        }
    }

    // Method to delay the flight
    public void delayFlight(int minutes) {
        this.departureTime = this.departureTime.plusMinutes(minutes);
        this.delayed = true;
        System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes.");
    }

    // Method to reset delay status
    public void resetDelay() {
        this.delayed = false;
    }

    // Display airplane info
    public void displayInfo() {
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Status: " + getFlightStatus());
    }
}

public class AirplaneDemo {
    public static void main(String[] args) {
        // Set a departure time (e.g., 2 hours from now)
        LocalTime departure = LocalTime.now().plusHours(2);
        Airplane plane = new Airplane("AA123", "New York", departure);

        // Display initial info
        plane.displayInfo();

        // Delay the flight by 30 minutes
        plane.delayFlight(30);

        // Display updated info
        plane.displayInfo();

        // Reset delay status and display info again
        plane.resetDelay();
        plane.displayInfo();
    }
}