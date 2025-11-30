package mvc;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * The Controller class in the MVC pattern.
 * It acts as an intermediary between the Model and the View. It handles
 * user input and updates the model and view as needed.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class CountryController {

    private CountryModel model;
    private CountryView view;
    private String filePath;

    /**
     * Constructs the controller.
     *
     * @param model    The data model.
     * @param view     The user interface view.
     * @param filePath The path to the data file.
     */
    public CountryController(CountryModel model, CountryView view, String filePath) {
        this.model = model;
        this.view = view;
        this.filePath = filePath;

        // Add a listener to the view's button.
        // When the button is clicked, the actionPerformed method in this controller will be executed.
        this.view.addDisplayButtonListener(new DisplayListener());
    }

    /**
     * An inner class that implements ActionListener to handle the button-click event.
     */
    class DisplayListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // 1. Instruct the model to load the data
            model.loadCountries(filePath);

            // 2. Get the data from the model
            List<String> countries = model.getCountries();

            // 3. Instruct the view to display the data
            view.displayCountries(countries);
        }
    }
}
