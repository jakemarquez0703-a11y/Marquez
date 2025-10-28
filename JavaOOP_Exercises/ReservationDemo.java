import java.time.LocalDate;

class Reservation {
    private String reservationId;
    private String customerName;
    private LocalDate date;
    private boolean isActive;

    public Reservation(String reservationId, String customerName, LocalDate date) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.date = date;
        this.isActive = true;
    }

    public String getReservationId() { return reservationId; }
    public String getCustomerName() { return customerName; }
    public LocalDate getDate() { return date; }
    public boolean isActive() { return isActive; }

    // Check reservation status
    public String getStatus() {
        return isActive ? "Active" : "Cancelled";
    }

    // Cancel reservation
    public void cancelReservation() {
        isActive = false;
        System.out.println("Reservation " + reservationId + " cancelled.");
    }

    // Modify reservation details
    public void modifyReservation(String newCustomerName, LocalDate newDate) {
        this.customerName = newCustomerName;
        this.date = newDate;
        System.out.println("Reservation " + reservationId + " modified.");
    }

    public void displayDetails() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Date: " + date);
        System.out.println("Status: " + getStatus());
    }
}

class ResortReservation extends Reservation {
    private int roomNumber;

    public ResortReservation(String reservationId, String customerName, LocalDate date, int roomNumber) {
        super(reservationId, customerName, date);
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() { return roomNumber; }

    // Modify room number
    public void modifyRoomNumber(int newRoomNumber) {
        this.roomNumber = newRoomNumber;
        System.out.println("Room number modified to " + newRoomNumber + ".");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Room Number: " + roomNumber);
    }
}

class RailwayReservation extends Reservation {
    private String seatNumber;

    public RailwayReservation(String reservationId, String customerName, LocalDate date, String seatNumber) {
        super(reservationId, customerName, date);
        this.seatNumber = seatNumber;
    }

    public String getSeatNumber() { return seatNumber; }

    // Modify seat number
    public void modifySeatNumber(String newSeatNumber) {
        this.seatNumber = newSeatNumber;
        System.out.println("Seat number modified to " + newSeatNumber + ".");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Seat Number: " + seatNumber);
    }
}

public class ReservationDemo {
    public static void main(String[] args) {
        ResortReservation resortRes = new ResortReservation("RR123", "Alice", LocalDate.of(2025, 12, 15), 101);
        RailwayReservation railwayRes = new RailwayReservation("RL456", "Bob", LocalDate.of(2025, 12, 20), "A12");

        System.out.println("Resort Reservation Details:");
        resortRes.displayDetails();
        resortRes.modifyRoomNumber(202);
        resortRes.modifyReservation("Alice Smith", LocalDate.of(2025, 12, 16));
        resortRes.displayDetails();
        resortRes.cancelReservation();
        resortRes.displayDetails();

        System.out.println("\nRailway Reservation Details:");
        railwayRes.displayDetails();
        railwayRes.modifySeatNumber("B23");
        railwayRes.modifyReservation("Bob Brown", LocalDate.of(2025, 12, 21));
        railwayRes.displayDetails();
        railwayRes.cancelReservation();
        railwayRes.displayDetails();
    }
}