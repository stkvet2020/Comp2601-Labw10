package mvc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * The View class in the MVC pattern.
 * It is responsible for the presentation layer (the user interface).
 * It displays the data and delegates user actions to the controller.
 * @author stephan knappstein A01208242
 * @version 1.0
 */
public class CountryView extends JFrame {

    private JLabel label;
    private JButton displayButton;
    private JList<String> countryList;
    private DefaultListModel<String> listModel;

    /**
     * Constructs the view, initializing all GUI components.
     */
    public CountryView() {
        // Frame setup
        setTitle("Country File Reader (MVC)");
        setSize(400, 400);
        setLocation(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // UI Components
        label = new JLabel("Click the button to display the file contents");
        displayButton = new JButton("Display File Contents");
        listModel = new DefaultListModel<>();
        countryList = new JList<>(listModel);

        // Layout
        JPanel topPanel = new JPanel();
        topPanel.add(label);

        JPanel centerPanel = new JPanel();
        centerPanel.add(displayButton);

        // Add components to the frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(new JScrollPane(countryList), BorderLayout.SOUTH); // Added JScrollPane for better viewing
    }

    /**
     * Adds a listener to the display button. The controller will use this
     * to receive notifications when the button is clicked.
     *
     * @param listener The ActionListener to be added.
     */
    public void addDisplayButtonListener(ActionListener listener) {
        displayButton.addActionListener(listener);
    }

    /**
     * Updates the list with the provided data.
     *
     * @param countries The list of country names to display.
     */
    public void displayCountries(List<String> countries) {
        listModel.clear();
        for (String country : countries) {
            listModel.addElement(country);
        }
    }

    /**
     * Makes the view visible.
     */
    public void showView() {
        setVisible(true);
    }
}
