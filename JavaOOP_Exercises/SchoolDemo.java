import java.util.ArrayList;

class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }
}

class Teacher {
    private String name;
    private int id;

    public Teacher(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }
}

class SchoolClass {
    private String className;
    private Teacher teacher;

    public SchoolClass(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public String getClassName() { return className; }
    public Teacher getTeacher() { return teacher; }

    @Override
    public String toString() {
        return className + " (Teacher: " + teacher.getName() + ")";
    }
}

class School {
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Teacher> teachers = new ArrayList<>();
    private ArrayList<SchoolClass> classes = new ArrayList<>();

    // Add a student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Added student: " + student);
    }

    // Remove a student by ID
    public void removeStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                System.out.println("Removed student: " + students.get(i));
                students.remove(i);
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    // Add a teacher
    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
        System.out.println("Added teacher: " + teacher);
    }

    // Remove a teacher by ID
    public void removeTeacher(int id) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getId() == id) {
                System.out.println("Removed teacher: " + teachers.get(i));
                teachers.remove(i);
                return;
            }
        }
        System.out.println("Teacher with ID " + id + " not found.");
    }

    // Create a class
    public void createClass(String className, Teacher teacher) {
        SchoolClass schoolClass = new SchoolClass(className, teacher);
        classes.add(schoolClass);
        System.out.println("Created class: " + schoolClass);
    }

    // Display all students
    public void displayStudents() {
        System.out.println("Students:");
        for (Student s : students) {
            System.out.println("  - " + s);
        }
        if (students.isEmpty()) {
            System.out.println("  (No students)");
        }
    }

    // Display all teachers
    public void displayTeachers() {
        System.out.println("Teachers:");
        for (Teacher t : teachers) {
            System.out.println("  - " + t);
        }
        if (teachers.isEmpty()) {
            System.out.println("  (No teachers)");
        }
    }

    // Display all classes
    public void displayClasses() {
        System.out.println("Classes:");
        for (SchoolClass c : classes) {
            System.out.println("  - " + c);
        }
        if (classes.isEmpty()) {
            System.out.println("  (No classes)");
        }
    }
}

public class SchoolDemo {
    public static void main(String[] args) {
        School school = new School();

        Student s1 = new Student("Alice", 1);
        Student s2 = new Student("Bob", 2);
        Teacher t1 = new Teacher("Mrs. Smith", 101);
        Teacher t2 = new Teacher("Mr. Brown", 102);

        // Add students and teachers
        school.addStudent(s1);
        school.addStudent(s2);
        school.addTeacher(t1);
        school.addTeacher(t2);

        // Create classes
        school.createClass("Math", t1);
        school.createClass("History", t2);

        // Display all
        school.displayStudents();
        school.displayTeachers();
        school.displayClasses();

        // Remove a student and a teacher
        school.removeStudent(1);
        school.removeTeacher(102);

        // Display again
        school.displayStudents();
        school.displayTeachers();
    }
}