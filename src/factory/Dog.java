package factory;

/**
 * Represents a Dog.
 * This is a concrete implementation of the Animal interface.
 * @author stephan knappstein
 * @version 1.0
 */
public class Dog  implements Animal {
    /**
     * Prints the sound a dog makes to the console.
     */
    @Override
    public void speak() {
        System.out.println("Woof! Woof");
    }
}
