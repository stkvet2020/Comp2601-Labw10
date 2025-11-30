package factory;

/**
 * Represents a generic animal.
 * This interface defines the common behaviors that all animal types should implement.
 * It is part of a factory pattern demonstration.
 * @author stephan knappstein
 * @version 1.0
 */
public interface Animal {
    /**
     * Makes the animal produce a sound.
     * The specific sound will be implemented by the concrete animal classes.
     */
    void speak();
}
