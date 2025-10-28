class GymMembership {
    private String memberName;
    private String membershipType; // e.g., "Standard", "VIP", "Student"
    private int duration; // in months

    public GymMembership(String memberName, String membershipType, int duration) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    public String getMemberName() { return memberName; }
    public String getMembershipType() { return membershipType; }
    public int getDuration() { return duration; }

    // Calculate membership fees based on type and duration
    public double calculateFees() {
        double monthlyFee;
        switch (membershipType.toLowerCase()) {
            case "vip":
                monthlyFee = 80;
                break;
            case "student":
                monthlyFee = 40;
                break;
            case "standard":
            default:
                monthlyFee = 60;
                break;
        }
        return monthlyFee * duration;
    }

    // Check for special offers based on type
    public String checkSpecialOffers() {
        if (membershipType.equalsIgnoreCase("student") && duration >= 6) {
            return "Student offer: 10% off on total fee!";
        } else if (membershipType.equalsIgnoreCase("vip") && duration >= 12) {
            return "VIP offer: 2 free personal training sessions!";
        } else {
            return "No special offers available.";
        }
    }

    public void displayDetails() {
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.printf("Membership Fee: $%.2f\n", calculateFees());
        System.out.println("Special Offer: " + checkSpecialOffers());
    }
}

class PremiumMembership extends GymMembership {
    private boolean personalTrainerAvailable;
    private boolean spaAccess;

    public PremiumMembership(String memberName, int duration, boolean personalTrainerAvailable, boolean spaAccess) {
        super(memberName, "Premium", duration);
        this.personalTrainerAvailable = personalTrainerAvailable;
        this.spaAccess = spaAccess;
    }

    // Override fee calculation for premium membership
    @Override
    public double calculateFees() {
        double baseFee = 100 * getDuration();
        if (personalTrainerAvailable) baseFee += 50 * getDuration();
        if (spaAccess) baseFee += 30 * getDuration();
        return baseFee;
    }

    @Override
    public String checkSpecialOffers() {
        if (getDuration() >= 12 && personalTrainerAvailable && spaAccess) {
            return "Premium offer: 1 free spa package and 3 personal trainer sessions!";
        } else if (getDuration() >= 6 && spaAccess) {
            return "Premium offer: 50% off one spa session!";
        } else {
            return "No special offers available for premium membership.";
        }
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Personal Trainer Available: " + (personalTrainerAvailable ? "Yes" : "No"));
        System.out.println("Spa Access: " + (spaAccess ? "Yes" : "No"));
    }
}

public class GymMembershipDemo {
    public static void main(String[] args) {
        GymMembership member1 = new GymMembership("Alice", "Student", 8);
        GymMembership member2 = new GymMembership("Bob", "VIP", 12);

        PremiumMembership member3 = new PremiumMembership("Charlie", 12, true, true);

        System.out.println("=== Standard Memberships ===");
        member1.displayDetails();
        System.out.println();
        member2.displayDetails();
        System.out.println();

        System.out.println("=== Premium Membership ===");
        member3.displayDetails();
    }
}