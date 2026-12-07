package mru.tsc.view;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.control.Tab;

import mru.tsc.controller.ToyStoreController;
import mru.tsc.exceptions.InvalidPlayersException;
import mru.tsc.exceptions.InvalidPriceException;
import mru.tsc.model.Animal;
import mru.tsc.model.BoardGame;
import mru.tsc.model.Figure;
import mru.tsc.model.Puzzle;
import mru.tsc.model.Toy;

/**
 * Creates the Add Toy tab and handles adding new toys to inventory.
 *
 * @author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 * @version 2.0
 */
public class AddToyTab {

    private ToyStoreController controller;

    @FXML
    private ComboBox<String> categoryBox;

    @FXML
    private TextField serialField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField brandField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField countField;

    @FXML
    private TextField ageField;

    @FXML
    private ComboBox<String> classificationBox;

    @FXML
    private TextField materialField;

    @FXML
    private ComboBox<String> sizeBox;

    @FXML
    private ComboBox<String> puzzleTypeBox;

    @FXML
    private TextField minPlayersField;

    @FXML
    private TextField maxPlayersField;

    @FXML
    private TextField designersField;

    @FXML
    private TitledPane figurePane;

    @FXML
    private TitledPane animalPane;

    @FXML
    private TitledPane puzzlePane;

    @FXML
    private TitledPane boardGamePane;

    @FXML
    private Button saveButton;

    @FXML
    private Button clearButton;

    /**
     * Creates the tab using the existing inventory controller.
     *
     * @param controller controller used to manage toys
     */
    public AddToyTab(ToyStoreController controller) {
        this.controller = controller;
    }

    /**
     * Creates the Add Toy tab by loading the FXML layout.
     *
     * @return completed Add Toy tab
     */
    public Tab createdTab() {

        Tab tab = new Tab("Add Toy");

        try {
            FXMLLoader loader =
                    new FXMLLoader(getClass().getResource("AddToyTab.fxml"));

            // Connect this class to the FXML file.
            loader.setController(this);

            Parent root = loader.load();

            tab.setContent(root);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not load AddToyTab.fxml", e);
        }

        tab.setClosable(false);

        return tab;
    }

    /**
     * Initializes the controls after the FXML file is loaded.
     * Sets up the ComboBoxes and button actions.
     */
    @FXML
    private void initialize() {

        categoryBox.getItems().addAll(
                "Figure",
                "Animal",
                "Puzzle",
                "Board Game");

        classificationBox.getItems().addAll(
                "A",
                "D",
                "H");

        sizeBox.getItems().addAll(
                "S",
                "M",
                "L");

        puzzleTypeBox.getItems().addAll(
                "M",
                "C",
                "L",
                "T",
                "R");

        categoryBox.setOnAction(
                e -> updateCategorySections());

        saveButton.setOnAction(
                e -> handleSave());

        clearButton.setOnAction(
                e -> clearForm());

        updateCategorySections();
    }

    /**
     * Enables only the section for the
     * selected toy category.
     */
    private void updateCategorySections() {

        String category = categoryBox.getValue();

        figurePane.setDisable(
                !"Figure".equals(category));

        animalPane.setDisable(
                !"Animal".equals(category));

        puzzlePane.setDisable(
                !"Puzzle".equals(category));

        boardGamePane.setDisable(
                !"Board Game".equals(category));
    }

    /**
     * Validates the form and saves a new toy.
     */
    private void handleSave() {

        String category = categoryBox.getValue();

        String serial = serialField.getText().trim();

        String name = nameField.getText().trim();

        String brand = brandField.getText().trim();

        String priceText = priceField.getText().trim();

        String countText = countField.getText().trim();

        String ageText = ageField.getText().trim();

        /*
         * Validate category.
         */

        if (category == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Category",
                    "Please select a toy category.");

            return;
        }

        /*
         * Validate common fields.
         */

        if (serial.isEmpty()
                || name.isEmpty()
                || brand.isEmpty()
                || priceText.isEmpty()
                || countText.isEmpty()
                || ageText.isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please complete all common toy information fields.");

            return;
        }

        /*
         * Validate serial number.
         */

        if (!controller.isValidSerialNumber(serial)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Serial Number",
                    "The serial number must contain exactly 10 digits.");

            return;
        }

        /*
         * Prevent duplicate serial numbers.
         */

        if (controller.serialNumberExists(serial)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Duplicate Serial Number",
                    "A toy with this serial number already exists.");

            return;
        }

        /*
         * Make sure the serial number
         * belongs to the selected category.
         */

        if (!categoryMatchesSerial(category, serial)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Category Does Not Match Serial Number",
                    "Figure: 0-1, Animal: 2-3, "
                    + "Puzzle: 4-6, Board Game: 7-9.");

            return;
        }

        /*
         * Validate price.
         */

        double price;

        try {

            price = Double.parseDouble(priceText);

            controller.validatePrice(price);

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Price",
                    "Price must be a valid number.");

            return;

        } catch (InvalidPriceException e) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Price",
                    e.getMessage());

            return;
        }

        /*
         * Validate available count.
         */

        int count;

        try {

            count = Integer.parseInt(countText);

            if (count < 0) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Available Count",
                        "Available count cannot be negative.");

                return;
            }

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Available Count",
                    "Available count must be a whole number.");

            return;
        }

        /*
         * Validate appropriate age.
         */

        try {

            int age = Integer.parseInt(ageText);

            if (age < 0) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Age",
                        "Appropriate age cannot be negative.");

                return;
            }

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Age",
                    "Appropriate age must be a whole number.");

            return;
        }

        Toy newToy;

        /*
         * Create Figure.
         */

        if (category.equals("Figure")) {

            String classification = classificationBox.getValue();

            if (classification == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Classification",
                        "Please select A, D, or H.");

                return;
            }

            newToy = new Figure(
                    serial,
                    name,
                    brand,
                    price,
                    count,
                    ageText,
                    classification);

        /*
         * Create Animal.
         */

        } else if (category.equals("Animal")) {

            String material = materialField.getText().trim();

            String size = sizeBox.getValue();

            if (material.isEmpty() || size == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Animal Information",
                        "Please enter material and select size.");

                return;
            }

            newToy = new Animal(
                    serial,
                    name,
                    brand,
                    price,
                    count,
                    ageText,
                    material,
                    size);

        /*
         * Create Puzzle.
         */

        } else if (category.equals("Puzzle")) {

            String puzzleType = puzzleTypeBox.getValue();

            if (puzzleType == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Puzzle Type",
                        "Please select M, C, L, T, or R.");

                return;
            }

            newToy = new Puzzle(
                    serial,
                    name,
                    brand,
                    price,
                    count,
                    ageText,
                    puzzleType);

        /*
         * Create Board Game.
         */

        } else {

            String minText = minPlayersField.getText().trim();

            String maxText = maxPlayersField.getText().trim();

            String designers = designersField.getText().trim();

            if (minText.isEmpty()
                    || maxText.isEmpty()
                    || designers.isEmpty()) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Board Game Information",
                        "Please enter player counts and designers.");

                return;
            }

            int minPlayers;
            int maxPlayers;

            try {

                minPlayers = Integer.parseInt(minText);

                maxPlayers = Integer.parseInt(maxText);

                if (minPlayers <= 0 || maxPlayers <= 0) {

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Invalid Player Count",
                            "Player counts must be greater than zero.");

                    return;
                }

                controller.validatePlayers(
                        minPlayers,
                        maxPlayers);

            } catch (NumberFormatException e) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Player Count",
                        "Player counts must be whole numbers.");

                return;

            } catch (InvalidPlayersException e) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Player Count",
                        e.getMessage());

                return;
            }

            newToy = new BoardGame(
                    serial,
                    name,
                    brand,
                    price,
                    count,
                    ageText,
                    minPlayers,
                    maxPlayers,
                    designers);
        }

        /*
         * Add the new toy to the inventory.
         */

        controller.addToy(newToy);

        /*
         * Save the updated inventory.
         */

        controller.saveInventory();

        showAlert(
                Alert.AlertType.INFORMATION,
                "Toy Added",
                "The new " + category + " was added successfully.");

        clearForm();
    }

    /**
     * Checks whether the selected category matches
     * the first digit of the serial number.
     *
     * @param category selected toy category
     * @param serial serial number
     * @return true if the category and serial number match
     */
    private boolean categoryMatchesSerial(
            String category,
            String serial) {

        char first = serial.charAt(0);

        if (category.equals("Figure")) {

            return first == '0' || first == '1';

        } else if (category.equals("Animal")) {

            return first == '2' || first == '3';

        } else if (category.equals("Puzzle")) {

            return first == '4'
                    || first == '5'
                    || first == '6';

        } else if (category.equals("Board Game")) {

            return first == '7'
                    || first == '8'
                    || first == '9';
        }

        return false;
    }

    /**
     * Clears all Add Toy fields.
     */
    private void clearForm() {

        categoryBox.getSelectionModel().clearSelection();

        serialField.clear();
        nameField.clear();
        brandField.clear();
        priceField.clear();
        countField.clear();
        ageField.clear();

        classificationBox.getSelectionModel().clearSelection();

        materialField.clear();

        sizeBox.getSelectionModel().clearSelection();

        puzzleTypeBox.getSelectionModel().clearSelection();

        minPlayersField.clear();
        maxPlayersField.clear();
        designersField.clear();

        updateCategorySections();
    }

    /**
     * Displays an alert message.
     *
     * @param type alert type
     * @param title alert title
     * @param message alert message
     */
    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
