package factory;

public class AnimalFactoryDemo {
    public static void main(String[] args) {
        AnimalFactory animalFactory = new AnimalFactory();

        // Get a Dog object and call its speak method
        Animal animal1 = animalFactory.getAnimal("DOG");
        animal1.speak(); // Output: Woof!

        // Get a Cat object and call its speak method
        Animal animal2 = animalFactory.getAnimal("CAT");
        animal2.speak(); // Output: Meow!
    }




}
