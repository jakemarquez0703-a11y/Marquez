import java.util.ArrayList;

class Flight {
    private String flightNumber;
    private String destination;

    public Flight(String flightNumber, String destination) {
        this.flightNumber = flightNumber;
        this.destination = destination;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }

    @Override
    public String toString() {
        return "Flight " + flightNumber + " to " + destination;
    }
}

class Hotel {
    private String name;
    private String location;

    public Hotel(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }

    @Override
    public String toString() {
        return name + " in " + location;
    }
}

class Reservation {
    private String type; // "Flight" or "Hotel"
    private String details;

    public Reservation(String type, String details) {
        this.type = type;
        this.details = details;
    }

    public String getType() { return type; }
    public String getDetails() { return details; }

    @Override
    public String toString() {
        return type + " Reservation: " + details;
    }
}

class TravelService {
    private ArrayList<Flight> flights = new ArrayList<>();
    private ArrayList<Hotel> hotels = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public TravelService() {
        // Example flights
        flights.add(new Flight("AA123", "New York"));
        flights.add(new Flight("BA456", "London"));
        flights.add(new Flight("CA789", "Tokyo"));
        // Example hotels
        hotels.add(new Hotel("Grand Hotel", "New York"));
        hotels.add(new Hotel("Royal Palace", "London"));
        hotels.add(new Hotel("Sakura Inn", "Tokyo"));
    }

    // Search for flights by destination
    public ArrayList<Flight> searchFlights(String destination) {
        ArrayList<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(destination)) {
                result.add(f);
            }
        }
        return result;
    }

    // Search for hotels by location
    public ArrayList<Hotel> searchHotels(String location) {
        ArrayList<Hotel> result = new ArrayList<>();
        for (Hotel h : hotels) {
            if (h.getLocation().equalsIgnoreCase(location)) {
                result.add(h);
            }
        }
        return result;
    }

    // Book a flight reservation
    public void bookFlight(String flightNumber) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                reservations.add(new Reservation("Flight", f.toString()));
                System.out.println("Booked: " + f);
                return;
            }
        }
        System.out.println("Flight not found: " + flightNumber);
    }

    // Book a hotel reservation
    public void bookHotel(String hotelName) {
        for (Hotel h : hotels) {
            if (h.getName().equalsIgnoreCase(hotelName)) {
                reservations.add(new Reservation("Hotel", h.toString()));
                System.out.println("Booked: " + h);
                return;
            }
        }
        System.out.println("Hotel not found: " + hotelName);
    }

    // Cancel a reservation by details
    public void cancelReservation(String details) {
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getDetails().equals(details)) {
                System.out.println("Cancelled: " + reservations.get(i));
                reservations.remove(i);
                return;
            }
        }
        System.out.println("Reservation not found: " + details);
    }

    // Display all reservations
    public void displayReservations() {
        System.out.println("Current Reservations:");
        for (Reservation r : reservations) {
            System.out.println("  - " + r);
        }
        if (reservations.isEmpty()) {
            System.out.println("  (No reservations)");
        }
    }
}

public class TravelServiceDemo {
    public static void main(String[] args) {
        TravelService service = new TravelService();

        // Search for flights to London
        System.out.println("Flights to London:");
        for (Flight f : service.searchFlights("London")) {
            System.out.println("  - " + f);
        }

        // Search for hotels in Tokyo
        System.out.println("\nHotels in Tokyo:");
        for (Hotel h : service.searchHotels("Tokyo")) {
            System.out.println("  - " + h);
        }

        // Book a flight and a hotel
        service.bookFlight("BA456");
        service.bookHotel("Sakura Inn");

        // Display reservations
        service.displayReservations();

        // Cancel a reservation
        service.cancelReservation("Flight BA456 to London");

        // Display reservations again
        service.displayReservations();
    }
}