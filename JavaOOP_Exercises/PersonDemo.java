class Person {
    private String name;
    private int age;

    // Constructor to set name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }
}

public class PersonDemo {
    public static void main(String[] args) {
        // Create two Person instances
        Person person1 = new Person("Alice", 30);
        Person person2 = new Person("Bob", 25);

        // Print their name and age
        System.out.println(person1.getName() + " is " + person1.getAge() + " years old.");
        System.out.println(person2.getName() + " is " + person2.getAge() + " years old.");
    }
}