import java.time.LocalDate;
import java.time.Period;

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }

    // Getter for hire date
    public LocalDate getHireDate() {
        return hireDate;
    }

    // Method to calculate years of service
    public int getYearsOfService() {
        LocalDate today = LocalDate.now();
        Period period = Period.between(hireDate, today);
        return period.getYears();
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        // Example hire date: October 1, 2018
        Employee emp = new Employee("John Smith", 60000.0, LocalDate.of(2018, 10, 1));

        System.out.println("Employee: " + emp.getName());
        System.out.println("Salary: $" + emp.getSalary());
        System.out.println("Hire Date: " + emp.getHireDate());
        System.out.println("Years of Service: " + emp.getYearsOfService());
    }
}