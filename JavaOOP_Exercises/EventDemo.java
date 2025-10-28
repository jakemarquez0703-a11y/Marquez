import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

class Event {
    private String eventName;
    private LocalDateTime dateTime;
    private String location;

    public Event(String eventName, LocalDateTime dateTime, String location) {
        this.eventName = eventName;
        this.dateTime = dateTime;
        this.location = location;
    }

    public String getEventName() { return eventName; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getLocation() { return location; }

    public void displayDetails() {
        System.out.println("Event: " + eventName);
        System.out.println("Date & Time: " + dateTime);
        System.out.println("Location: " + location);
    }

    // Check for conflict: same date/time and location
    public boolean conflictsWith(Event other) {
        return this.dateTime.equals(other.dateTime) && this.location.equalsIgnoreCase(other.location);
    }
}

class Seminar extends Event {
    private int numberOfSpeakers;

    public Seminar(String eventName, LocalDateTime dateTime, String location, int numberOfSpeakers) {
        super(eventName, dateTime, location);
        this.numberOfSpeakers = numberOfSpeakers;
    }

    public int getNumberOfSpeakers() { return numberOfSpeakers; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Speakers: " + numberOfSpeakers);
    }
}

class MusicalPerformance extends Event {
    private List<String> performerList;

    public MusicalPerformance(String eventName, LocalDateTime dateTime, String location, List<String> performerList) {
        super(eventName, dateTime, location);
        this.performerList = performerList;
    }

    public List<String> getPerformerList() { return performerList; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Performers: " + String.join(", ", performerList));
    }
}

public class EventDemo {
    public static void main(String[] args) {
        LocalDateTime seminarTime = LocalDateTime.of(2025, 11, 10, 10, 0);
        LocalDateTime concertTime = LocalDateTime.of(2025, 11, 10, 19, 30);

        Seminar seminar = new Seminar("Tech Innovations Seminar", seminarTime, "Hall A", 5);

        List<String> performers = new ArrayList<>();
        performers.add("Band Alpha");
        performers.add("Singer Beta");
        MusicalPerformance concert = new MusicalPerformance("Autumn Concert", concertTime, "Hall A", performers);

        System.out.println("Seminar Details:");
        seminar.displayDetails();
        System.out.println();

        System.out.println("Musical Performance Details:");
        concert.displayDetails();
        System.out.println();

        // Add another event at the same time and location to test conflict
        Seminar seminar2 = new Seminar("Startup Pitch", seminarTime, "Hall A", 3);

        System.out.println("Does Seminar 1 conflict with Seminar 2?");
        System.out.println(seminar.conflictsWith(seminar2) ? "Conflict detected!" : "No conflict.");

        System.out.println("Does Seminar 1 conflict with Musical Performance?");
        System.out.println(seminar.conflictsWith(concert) ? "Conflict detected!" : "No conflict.");
    }
}