package factory;

/**
 * Represents a Cat.
 * This is a concrete implementation of the Animal interface.
 * @author stephan knappstein
 * @version 1.0
 */
public class Cat implements Animal {
    /**
     * Prints the sound a cat makes to the console.
     */
    @Override
    public void speak() {
        System.out.println("Meow! Meow!");
    }

}
