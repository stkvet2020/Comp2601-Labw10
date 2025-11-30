package mvc;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The Model class in the MVC pattern.
 * It is responsible for managing the application's data. In this case,
 * it reads a list of countries from a file.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class CountryModel {

    private List<String> countries;

    /**
     * Constructs the model and initializes the list of countries.
     */
    public CountryModel() {
        countries = new ArrayList<>();
    }

    /**
     * Reads the countries from the specified file and stores them.
     *
     * @param filePath The path to the file to be read.
     */
    public void loadCountries(String filePath) {
        File file = new File(filePath);
        List<String> stringList = new ArrayList<>();
        if (!file.exists()) {
            System.out.println("The file was not found: " + filePath);
            // In a real app, you might throw an exception or handle this more gracefully.
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                stringList.add(fileScanner.nextLine());
            }
            this.countries = stringList;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            // Clear the list if reading fails
            this.countries.clear();
        }
    }

    /**
     * Returns the list of countries.
     *
     * @return A list of strings representing the countries.
     */
    public List<String> getCountries() {
        return countries;
    }
}
