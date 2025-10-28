class Dog {
    private String name;
    private String breed;

    // Constructor to set name and breed
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for breed
    public void setBreed(String breed) {
        this.breed = breed;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for breed
    public String getBreed() {
        return breed;
    }
}

public class DogDemo {
    public static void main(String[] args) {
        // Create two Dog instances
        Dog dog1 = new Dog("Buddy", "Golden Retriever");
        Dog dog2 = new Dog("Max", "Bulldog");

        // Modify attributes using setter methods
        dog1.setName("Charlie");
        dog1.setBreed("Labrador");
        dog2.setName("Rocky");
        dog2.setBreed("German Shepherd");

        // Print updated name and breed
        System.out.println(dog1.getName() + " is a " + dog1.getBreed());
        System.out.println(dog2.getName() + " is a " + dog2.getBreed());
    }
}