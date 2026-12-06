package mru.tsc.view;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;

import mru.tsc.controller.ToyStoreController;
import mru.tsc.model.Toy;

/**
 * Creates the Remove Toys tab for the Toy Store application.
 * This tab allows users to view the current toy inventory and
 * remove a toy by entering its serial number.
 * @author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 * @version 2.5
 */
public class RemoveToyTab {

    // Controller used to access the existing toy inventory and methods.
    private ToyStoreController controller;

    // Connects the Java fields to the components created in SceneBuilder.
    @FXML
    private TextField serialField;

    @FXML
    private Button removeButton;

    @FXML
    private ListView<Toy> toyList;
    
    
    
    
    
    
    
    
    
    

    /**
     * Creates a RemoveToyTab using the existing ToyStoreController.
     * @param controller the controller used to manage the toy inventory
     */
    public RemoveToyTab(ToyStoreController controller) {
        this.controller = controller;
    }

    /**
     * Creates and returns the Remove Toys tab.
     * Loads the layout designed in SceneBuilder.
     *
     * @return the completed Remove Toys tab
     */
    public Tab createdtab() {

        // Create the tab and its title.
        Tab tab = new Tab("Remove Toys");

        try {
            // Load the FXML file created in SceneBuilder.
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("RemoveToyTab.fxml"));

            // Use this class as the FXML controller.
            loader.setControllerFactory(type -> this);

            Parent layout = loader.load();

            // Set the FXML layout as the tab's content.
            tab.setContent(layout);

        } catch (IOException e) {

            // Report an error if the FXML file cannot be loaded.
            throw new IllegalStateException(
                    "Could not load RemoveToyTab.fxml", e);
        }

        // Prevent users from closing the tab.
        tab.setClosable(false);

        return tab;
    }

    
    
    
    
    
    
    
    
    /**
     * Runs after the FXML components have been connected.
     * Loads the current toy inventory into the ListView.
     */
    @FXML
    public void initialize() {

        // Loads the existing inventory from the controller.
        toyList.setItems(
                FXCollections.observableArrayList(controller.getToys())
        );

        // Customize how each toy appears in the ListView.
        toyList.setCellFactory(list -> new ListCell<Toy>() {

            @Override
            protected void updateItem(Toy toy, boolean empty) {
                super.updateItem(toy, empty);

                // Clear the cell if there is no toy to display.
                if (empty || toy == null) {
                    setText(null);
                } else {
                    // Display the toy's serial number, name, and brand.
                    setText(toy.getSerialNumber() + " - "
                            + toy.getName() + " (" + toy.getBrand() + ")");
                }
            }
        });
    }

    
    
    
    
    
    
    
    
    
    /**
     * Handles the Remove Toy button.
     * Uses the existing Assignment 2 controller methods
     * to validate, search, remove, and save the toy inventory.
     */
    @FXML
private void handleRemove() {

    // Check whether the user selected a toy from the ListView.
    Toy toy = toyList.getSelectionModel().getSelectedItem();

    // If no toy was selected, try using the entered serial number.
    if (toy == null) {

        String serialNumber = serialField.getText().trim();

        // Check whether a serial number was entered.
        if (serialNumber.isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Toy Selected",
                    "Please select a toy from the list or enter a serial number.");

            return;
        }

        // Validate the entered serial number.
        if (!controller.isValidSerialNumber(serialNumber)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Serial Number",
                    "The serial number must contain exactly 10 digits.");

            return;
        }

        // Search for the toy using the entered serial number.
        toy = controller.searchBySerialNumber(serialNumber);

        // Display a message if the toy does not exist.
        if (toy == null) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Toy Not Found",
                    "No toy was found with that serial number.");

            return;
        }
    }

    // Remove the selected or searched toy.
    boolean removed = controller.removeToy(toy);

    if (removed) {

        // Save the updated inventory.
        controller.saveInventory();

        // Refresh the ListView.
        toyList.getItems().setAll(
                controller.getToys());

        // Clear the serial number field.
        serialField.clear();

        // Inform the user.
        showAlert(
                Alert.AlertType.INFORMATION,
                "Removal Successful",
                "The toy was successfully removed.");

    } else {

        showAlert(
                Alert.AlertType.ERROR,
                "Removal Failed",
                "The toy could not be removed.");
    }
}

    
    
    
    
    
    
    /**
     * Displays an alert message to the user.
     *
     * @param type the type of alert to display
     * @param title the title of the alert window
     * @param message the message displayed to the user
     */
    private void showAlert(Alert.AlertType type, String title, String message) {

        // Create and configure the alert window.
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        // Display the alert and wait until the user closes it.
        alert.showAndWait();
    }
}
