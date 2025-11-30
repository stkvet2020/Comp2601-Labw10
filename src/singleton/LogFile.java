package singleton;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Objects;

/**
 * Represents a singleton log file.
 * This class is intended to demonstrate the singleton pattern, where only one
 * instance of the class can be created.
 *
 * NOTE: This current implementation is NOT thread-safe. In a multi-threaded
 * environment, multiple threads could potentially create multiple instances of
 * the LogFile, violating the singleton principle. See the comments in the
 * getInstance() method for a more detailed explanation.
 * @author stephan knappstein
 * @version 1.0
 */
public class LogFile {
    private static LogFile instance;
    private PrintWriter writer;

    /**
     * Private constructor to prevent instantiation from outside the class.
     * This is a core part of the singleton pattern.
     *
     * @param logFileName The name of the file to write logs to.
     * @param header      A header message to write at the top of the log file when it's created.
     */
    private LogFile(final String logFileName, final String header) {
        try {
            writer = new PrintWriter(new FileWriter(logFileName, true));
            if (header != null && !header.isEmpty()) {
                writer.println("--- " + header + " ---");
                writer.flush();
            }
        } catch (IOException e) {
            // A real application should have a better error handling strategy
            e.printStackTrace();
        }
    }

    /**
     * Gets the single instance of the LogFile.
     *
     * Note: The parameters are only used on the first call to create the instance.
     * Subsequent calls will return the existing instance, ignoring the parameters.
     *
     * @param logFileName the name of the log file (used only on the first call)
     * @param header      the header to write at the beginning of the log (used only on the first call)
     * @return the singleton instance of LogFile
     */
    public static LogFile getInstance(final String logFileName, final String header) {
        if (instance == null) {
            instance = new LogFile(logFileName, header);
        }
        return instance;
    }

    public void log(final String message) {
        if (writer != null) {
            writer.println(message);
            writer.flush();
            System.out.println(message + "  \n==> Succesfully logged");
        }
    }

    /**
     * Compares this LogFile instance with another object for equality.
     * For a singleton, true equality means the objects are the exact same instance.
     *
     * @param o The object to compare with.
     * @return true if the other object is the same instance as this one, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        // For a singleton, we only care about reference equality.
        // There should only ever be one instance.
        return this == o;
    }

    /**
     * Returns the hash code value for the object.
     * For a singleton, the hash code can be based on the default
     * implementation from Object, which is typically derived from the object's
     * memory address. This is consistent with the equals() method.
     *
     * @return a hash code value for this object.
     */
    @Override
    public int hashCode() {
        // Since equals() is based on reference equality, hashCode() should also be.
        // The default Object.hashCode() provides this behavior.
        return super.hashCode();
    }
}
