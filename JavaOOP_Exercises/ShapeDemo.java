abstract class Shape {
    // Abstract methods for area and perimeter
    public abstract double getArea();
    public abstract double getPerimeter();
}

// Rectangle subclass
class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return 2 * (width + height);
    }
}

// Circle subclass
class Circle extends Shape {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

// Triangle subclass (for a general triangle given 3 sides)
class Triangle extends Shape {
    private double a, b, c;
    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double getArea() {
        // Heron's formula
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    public double getPerimeter() {
        return a + b + c;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5, 4);
        Shape circ = new Circle(3);
        Shape tri = new Triangle(3, 4, 5);

        System.out.println("Rectangle: Area = " + rect.getArea() + ", Perimeter = " + rect.getPerimeter());
        System.out.println("Circle: Area = " + circ.getArea() + ", Perimeter = " + circ.getPerimeter());
        System.out.println("Triangle: Area = " + tri.getArea() + ", Perimeter = " + tri.getPerimeter());
    }
}