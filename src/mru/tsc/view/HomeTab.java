package mru.tsc.view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;




import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import mru.tsc.controller.ToyStoreController;
import mru.tsc.model.Toy;

/**
 * Represents the Home tab of the Toy Store Company application.
 * Allows users to search inventory and purchase toys.
 *
 * @author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 * @version 2
 */
public class HomeTab {

    /** Controller used to manage the toy inventory. */
    private ToyStoreController controller;

    /** ListView used to display search results. */
    @FXML
    private ListView<Toy> toyList;

    /** Input field for searching by serial number. */
    @FXML
    private TextField searchFieldSerialNumber;

    /** Input field for searching by toy name. */
    @FXML
    private TextField searchFieldName;

    /** ComboBox used to select a toy type. */
    @FXML
    private ComboBox<String> combobox;

    /** Radio button for searching by serial number. */
    @FXML
    private RadioButton searchBySerialNumber;

    /** Radio button for searching by toy name. */
    @FXML
    private RadioButton searchByName;

    /** Radio button for searching by toy type. */
    @FXML
    private RadioButton searchByType;

    /** Search button from the FXML layout. */
    @FXML
    private Button searchButton;

    /** Clear button from the FXML layout. */
    @FXML
    private Button clearButton;

    /** Buy button from the FXML layout. */
    @FXML
    private Button buyButton;

    /**
     * Constructs the Home tab with the specified controller.
     *
     * @param controller the controller used to manage toy inventory
     */
    public HomeTab(ToyStoreController controller) {
        this.controller = controller;
    }

    /**
     * Creates the Home tab by loading its FXML layout.
     *
     * @return the completed Home tab
     */
    public Tab createdTab() {
        Tab tab = new Tab("Home");

        try {
            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("HomeTab.fxml"));

            // Use this object as the controller for the FXML file.
            loader.setController(this);

            Parent layout = loader.load();
            tab.setContent(layout);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not load HomeTab.fxml", e);
        }

        tab.setClosable(false);
        return tab;
    }

    /**
     * Initializes the controls after the FXML file has been loaded.
     * Sets up the search options, category choices, and button actions.
     */
    @FXML
    private void initialize() {

        // Make the radio buttons work as one group.
        ToggleGroup searchBy = new ToggleGroup();

        searchBySerialNumber.setToggleGroup(searchBy);
        searchByName.setToggleGroup(searchBy);
        searchByType.setToggleGroup(searchBy);

        searchBySerialNumber.setSelected(true);

        // Add the available toy categories to the ComboBox.
        combobox.getItems().addAll(
                "Figure", "Animal", "Puzzle", "Board Game");

        // Connect the buttons to their existing methods.
        searchButton.setOnAction(e -> handleSearch());
        clearButton.setOnAction(e -> handleClear());
        buyButton.setOnAction(e -> handleBuy());
    }

    /**
     * Clears the search fields and search results and resets
     * the search option to serial number.
     */
    public void handleClear() {
        searchFieldSerialNumber.clear();
        searchFieldName.clear();
        combobox.getSelectionModel().clearSelection();
        toyList.getItems().clear();

        searchBySerialNumber.setSelected(true);
    }

    /**
     * Validates user input and searches the inventory by
     * serial number, name or toy type.
     * Displays matching toys in the ListView.
     */
    public void handleSearch() {

        toyList.getItems().clear();

        if (searchBySerialNumber.isSelected()) {

            String serial = searchFieldSerialNumber.getText();

            if (!controller.isValidSerialNumber(serial)) {

                Alert alertInvalidSerialNumber =
                        new Alert(Alert.AlertType.WARNING);

                alertInvalidSerialNumber.setTitle("Invalid Serial Number");
                alertInvalidSerialNumber.setContentText(
                        "The serial number is invalid. Please try again!");

                searchFieldSerialNumber.clear();
                alertInvalidSerialNumber.showAndWait();
                return;
            }

            Toy result = controller.searchBySerialNumber(serial);

            if (result != null) {
                toyList.getItems().add(result);
            } else {
                Alert alertNoResults =
                        new Alert(Alert.AlertType.INFORMATION);

                alertNoResults.setTitle("No Results");
                alertNoResults.setContentText(
                        "No toy was found with that serial number.");

                alertNoResults.showAndWait();
            }

        } else if (searchByName.isSelected()) {

            String name = searchFieldName.getText().trim();

            if (!name.isEmpty()) {

                toyList.getItems().addAll(controller.searchByName(name));

                if (toyList.getItems().isEmpty()) {
                    Alert alertNoResults =
                            new Alert(Alert.AlertType.INFORMATION);

                    alertNoResults.setTitle("No Results");
                    alertNoResults.setContentText(
                            "No toys were found with that name.");

                    alertNoResults.showAndWait();
                }

            } else {
                Alert alertEmptyName =
                        new Alert(Alert.AlertType.WARNING);

                alertEmptyName.setContentText("Please enter a toy name.");
                alertEmptyName.showAndWait();
            }

        } else if (searchByType.isSelected()) {

            int index = combobox.getSelectionModel().getSelectedIndex();

            if (index != -1) {

                int type = index + 1;

                toyList.getItems().addAll(controller.searchByType(type));

                if (toyList.getItems().isEmpty()) {
                    Alert alertNoResults =
                            new Alert(Alert.AlertType.INFORMATION);

                    alertNoResults.setTitle("No Results");
                    alertNoResults.setContentText(
                            "No toys were found with that type.");

                    alertNoResults.showAndWait();
                }

            } else {
                Alert alertNoTypeSelected =
                        new Alert(Alert.AlertType.WARNING);

                alertNoTypeSelected.setContentText(
                        "Please select a toy type.");

                alertNoTypeSelected.showAndWait();
            }
        }
    }

    /**
     * Purchases the selected toy if it is available.
     * Updates the displayed inventory and saves the changes
     * after a successful purchase.
     */
    public void handleBuy() {

        Toy selectedToy = toyList.getSelectionModel().getSelectedItem();

        if (selectedToy == null) {
            Alert alertNoToySelected =
                    new Alert(Alert.AlertType.WARNING);

            alertNoToySelected.setTitle("No Toy Selected");
            alertNoToySelected.setContentText(
                    "Please select a toy first.");

            alertNoToySelected.showAndWait();
            return;
        }

        if (selectedToy.getAvailableCount() <= 0) {
            Alert alertOfStock =
                    new Alert(Alert.AlertType.WARNING);

            alertOfStock.setTitle("Out of Stock");
            alertOfStock.setContentText("This item is out of stock!");

            alertOfStock.showAndWait();
            return;
        }

        boolean purchased = controller.purchaseToy(selectedToy);

        if (purchased) {
            toyList.refresh();
            controller.saveInventory();

            Alert alertPurchasedSuccessfully =
                    new Alert(Alert.AlertType.INFORMATION);

            alertPurchasedSuccessfully.setTitle("Purchase Successful");
            alertPurchasedSuccessfully.setContentText(
                    "Toy purchased successfully!");

            alertPurchasedSuccessfully.showAndWait();
        }
    }
}