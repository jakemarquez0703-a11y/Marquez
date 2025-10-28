class Pet {
    private String name;
    private String species;
    private int age; // in years

    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    // Getters
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }

    // Method to display pet details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
    }

    // Method to calculate pet's age in human years (general, can be overridden)
    public int getAgeInHumanYears() {
        return age;
    }
}

class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    public String getFavoriteToy() { return favoriteToy; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
    }

    @Override
    public int getAgeInHumanYears() {
        // Typical formula: First 2 years = 12.5 human years each, each additional year = 4.5 human years
        if (getAge() <= 2) {
            return (int)(getAge() * 12.5);
        } else {
            return (int)(2 * 12.5 + (getAge() - 2) * 4.5);
        }
    }
}

class Bird extends Pet {
    private double wingspan; // in centimeters

    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    public double getWingspan() { return wingspan; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
    }

    @Override
    public int getAgeInHumanYears() {
        // For birds, let's use a simple multiplier, e.g., 5 human years per bird year (varies by species)
        return getAge() * 5;
    }
}

public class PetDemo {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy", 4, "Rubber Ball");
        Bird bird = new Bird("Tweety", 3, 25.0);

        System.out.println("Dog Details:");
        dog.displayDetails();
        System.out.println("Dog's Age in Human Years: " + dog.getAgeInHumanYears());

        System.out.println();

        System.out.println("Bird Details:");
        bird.displayDetails();
        System.out.println("Bird's Age in Human Years: " + bird.getAgeInHumanYears());
    }
}