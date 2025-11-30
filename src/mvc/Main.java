package mvc;

import javax.swing.SwingUtilities;

/**
 * The main entry point for the MVC application.
 * It creates the Model, View, and Controller and links them together.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        // It's good practice to initialize Swing applications on the Event Dispatch Thread (EDT).
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // The path to the data file
                String filePath = "resources/countries.txt";

                // 1. Create the Model
                CountryModel model = new CountryModel();

                // 2. Create the View
                CountryView view = new CountryView();

                // 3. Create the Controller and link the Model and View
                new CountryController(model, view, filePath);

                // 4. Make the GUI visible
                view.showView();
            }
        });
    }
}
