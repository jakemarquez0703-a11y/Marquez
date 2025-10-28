import java.util.ArrayList;

class Student {
    private String name;
    private int grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for grade
    public int getGrade() {
        return grade;
    }

    // Getter for courses
    public ArrayList<String> getCourses() {
        return courses;
    }

    // Add a course
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println("Course added: " + course);
        } else {
            System.out.println("Course already exists: " + course);
        }
    }

    // Remove a course
    public void removeCourse(String course) {
        if (courses.contains(course)) {
            courses.remove(course);
            System.out.println("Course removed: " + course);
        } else {
            System.out.println("Course not found: " + course);
        }
    }

    // Display student info
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student("Emily", 10);

        student.addCourse("Math");
        student.addCourse("Science");
        student.addCourse("History");

        student.displayInfo();

        student.removeCourse("Science");
        student.removeCourse("Art"); // Not enrolled

        student.displayInfo();
    }
}