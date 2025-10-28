class Course {
    private String courseName;
    private String instructor;
    private int credits;

    // Constructor
    public Course(String courseName, String instructor, int credits) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
    }

    // Method to display course details
    public void displayDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
    }

    // Getters
    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public int getCredits() { return credits; }
}

class OnlineCourse extends Course {
    private String platform;
    private int duration; // in hours

    // Constructor
    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    // Override to display online course details
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration + " hours");
    }

    // Method to check eligibility for certificate
    public boolean isEligibleForCertificate() {
        // Eligible if duration >= 10 hours
        return duration >= 10;
    }

    // Getters
    public String getPlatform() { return platform; }
    public int getDuration() { return duration; }
}

public class CourseDemo {
    public static void main(String[] args) {
        Course course = new Course("Introduction to Biology", "Dr. Green", 3);
        OnlineCourse onlineCourse = new OnlineCourse("Java Programming", "Prof. Smith", 4, "Coursera", 12);

        System.out.println("Regular Course Details:");
        course.displayDetails();

        System.out.println("\nOnline Course Details:");
        onlineCourse.displayDetails();

        System.out.println("\nIs the online course eligible for certificate?");
        if (onlineCourse.isEligibleForCertificate()) {
            System.out.println("Yes, eligible for certificate.");
        } else {
            System.out.println("No, not eligible for certificate.");
        }
    }
}