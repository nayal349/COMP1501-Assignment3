package mru.tsc.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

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

    private ComboBox<String> categoryBox;

    private TextField serialField;
    private TextField nameField;
    private TextField brandField;
    private TextField priceField;
    private TextField countField;
    private TextField ageField;

    private ComboBox<String> classificationBox;

    private TextField materialField;
    private ComboBox<String> sizeBox;

    private ComboBox<String> puzzleTypeBox;

    private TextField minPlayersField;
    private TextField maxPlayersField;
    private TextField designersField;

    private TitledPane figurePane;
    private TitledPane animalPane;
    private TitledPane puzzlePane;
    private TitledPane boardGamePane;

    /**
     * Creates the tab using the existing inventory controller.
     *
     * @param controller controller used to manage toys
     */
    public AddToyTab(ToyStoreController controller) {
        this.controller = controller;
    }

    /**
     * Creates the Add Toy tab.
     *
     * @return completed Add Toy tab
     */
    public Tab createdTab() {

        Tab tab = new Tab("Add Toy");
        tab.setClosable(false);

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(18));

        Label header = new Label("Add New Toy");
        header.setStyle(
                "-fx-font-size: 20px; -fx-font-weight: bold;");

        HBox headerBox = new HBox(header);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(
                new Insets(0, 0, 15, 0));

        root.setTop(headerBox);

        /*
         * Common toy information.
         */

        categoryBox = new ComboBox<String>();

        categoryBox.getItems().addAll(
                "Figure",
                "Animal",
                "Puzzle",
                "Board Game");

        categoryBox.setPromptText(
                "Select Category");

        categoryBox.setOnAction(
                e -> updateCategorySections());

        serialField = new TextField();

        serialField.setPromptText(
                "10-digit serial number");

        nameField = new TextField();

        nameField.setPromptText(
                "Toy name");

        brandField = new TextField();

        brandField.setPromptText(
                "Brand");

        priceField = new TextField();

        priceField.setPromptText(
                "Price");

        countField = new TextField();

        countField.setPromptText(
                "Available count");

        ageField = new TextField();

        ageField.setPromptText(
                "Appropriate age");

        GridPane commonGrid =
                new GridPane();

        commonGrid.setHgap(8);
        commonGrid.setVgap(10);

        commonGrid.add(
                new Label("Category:"),
                0, 0);

        commonGrid.add(
                categoryBox,
                1, 0);

        commonGrid.add(
                new Label("Serial Number:"),
                0, 1);

        commonGrid.add(
                serialField,
                1, 1);

        commonGrid.add(
                new Label("Name:"),
                0, 2);

        commonGrid.add(
                nameField,
                1, 2);

        commonGrid.add(
                new Label("Brand:"),
                0, 3);

        commonGrid.add(
                brandField,
                1, 3);

        commonGrid.add(
                new Label("Price:"),
                0, 4);

        commonGrid.add(
                priceField,
                1, 4);

        commonGrid.add(
                new Label("Available Count:"),
                0, 5);

        commonGrid.add(
                countField,
                1, 5);

        commonGrid.add(
                new Label("Appropriate Age:"),
                0, 6);

        commonGrid.add(
                ageField,
                1, 6);

        Label commonTitle =
                new Label(
                        "Enter New Toy Information");

        commonTitle.setStyle(
                "-fx-font-weight: bold;");

        VBox commonBox =
                new VBox(
                        15,
                        commonTitle,
                        commonGrid);

        commonBox.setPrefWidth(275);

        commonBox.setPadding(
                new Insets(
                        10, 15, 10, 0));

        root.setLeft(commonBox);

        /*
         * Figure section.
         */

        classificationBox =
                new ComboBox<String>();

        classificationBox.getItems().addAll(
                "A",
                "D",
                "H");

        classificationBox.setPromptText(
                "A / D / H");

        GridPane figureGrid =
                new GridPane();

        figureGrid.setHgap(8);

        figureGrid.setPadding(
                new Insets(12));

        figureGrid.add(
                new Label("Classification:"),
                0, 0);

        figureGrid.add(
                classificationBox,
                1, 0);

        figurePane =
                new TitledPane(
                        "Figure",
                        figureGrid);

        figurePane.setCollapsible(false);
        figurePane.setPrefWidth(235);

        /*
         * Animal section.
         */

        materialField =
                new TextField();

        materialField.setPromptText(
                "Material");

        sizeBox =
                new ComboBox<String>();

        sizeBox.getItems().addAll(
                "S",
                "M",
                "L");

        sizeBox.setPromptText(
                "S / M / L");

        GridPane animalGrid =
                new GridPane();

        animalGrid.setHgap(8);
        animalGrid.setVgap(8);

        animalGrid.setPadding(
                new Insets(12));

        animalGrid.add(
                new Label("Material:"),
                0, 0);

        animalGrid.add(
                materialField,
                1, 0);

        animalGrid.add(
                new Label("Size:"),
                0, 1);

        animalGrid.add(
                sizeBox,
                1, 1);

        animalPane =
                new TitledPane(
                        "Animal",
                        animalGrid);

        animalPane.setCollapsible(false);
        animalPane.setPrefWidth(235);

        /*
         * Puzzle section.
         */

        puzzleTypeBox =
                new ComboBox<String>();

        puzzleTypeBox.getItems().addAll(
                "M",
                "C",
                "L",
                "T",
                "R");

        puzzleTypeBox.setPromptText(
                "M / C / L / T / R");

        GridPane puzzleGrid =
                new GridPane();

        puzzleGrid.setHgap(8);

        puzzleGrid.setPadding(
                new Insets(12));

        puzzleGrid.add(
                new Label("Type:"),
                0, 0);

        puzzleGrid.add(
                puzzleTypeBox,
                1, 0);

        puzzlePane =
                new TitledPane(
                        "Puzzle",
                        puzzleGrid);

        puzzlePane.setCollapsible(false);
        puzzlePane.setPrefWidth(235);

        /*
         * Board Game section.
         */

        minPlayersField =
                new TextField();

        minPlayersField.setPromptText(
                "Minimum");

        maxPlayersField =
                new TextField();

        maxPlayersField.setPromptText(
                "Maximum");

        designersField =
                new TextField();

        designersField.setPromptText(
                "Designer names");

        GridPane boardGrid =
                new GridPane();

        boardGrid.setHgap(8);
        boardGrid.setVgap(8);

        boardGrid.setPadding(
                new Insets(12));

        boardGrid.add(
                new Label(
                        "Minimum Players:"),
                0, 0);

        boardGrid.add(
                minPlayersField,
                1, 0);

        boardGrid.add(
                new Label(
                        "Maximum Players:"),
                0, 1);

        boardGrid.add(
                maxPlayersField,
                1, 1);

        boardGrid.add(
                new Label("Designers:"),
                0, 2);

        boardGrid.add(
                designersField,
                1, 2);

        boardGamePane =
                new TitledPane(
                        "Board Game",
                        boardGrid);

        boardGamePane.setCollapsible(false);
        boardGamePane.setPrefWidth(255);

        /*
         * Put all four category sections
         * on the right side of the tab.
         */

        GridPane categoryGrid =
                new GridPane();

        categoryGrid.setHgap(12);
        categoryGrid.setVgap(12);

        categoryGrid.setPadding(
                new Insets(10));

        categoryGrid.add(
                figurePane,
                0, 0);

        categoryGrid.add(
                animalPane,
                1, 0);

        categoryGrid.add(
                puzzlePane,
                0, 1);

        categoryGrid.add(
                boardGamePane,
                1, 1);

        root.setCenter(categoryGrid);

        /*
         * Save and Clear buttons.
         */

        Button saveButton =
                new Button("Save Toy");

        saveButton.setPrefWidth(140);

        saveButton.setOnAction(
                e -> handleSave());

        Button clearButton =
                new Button("Clear");

        clearButton.setPrefWidth(100);

        clearButton.setOnAction(
                e -> clearForm());

        HBox buttons =
                new HBox(
                        15,
                        saveButton,
                        clearButton);

        buttons.setAlignment(Pos.CENTER);

        buttons.setPadding(
                new Insets(
                        15, 0, 0, 0));

        root.setBottom(buttons);

        updateCategorySections();

        tab.setContent(root);

        return tab;
    }

    /**
     * Enables only the section for the
     * selected toy category.
     */
    private void updateCategorySections() {

        String category =
                categoryBox.getValue();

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

        String category =
                categoryBox.getValue();

        String serial =
                serialField
                .getText()
                .trim();

        String name =
                nameField
                .getText()
                .trim();

        String brand =
                brandField
                .getText()
                .trim();

        String priceText =
                priceField
                .getText()
                .trim();

        String countText =
                countField
                .getText()
                .trim();

        String ageText =
                ageField
                .getText()
                .trim();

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

        if (!controller
                .isValidSerialNumber(
                        serial)) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Invalid Serial Number",
                    "The serial number must contain exactly 10 digits.");

            return;
        }

        /*
         * Prevent duplicate serial numbers.
         */

        if (controller
                .serialNumberExists(
                        serial)) {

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

        if (!categoryMatchesSerial(
                category,
                serial)) {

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

            price =
                    Double.parseDouble(
                            priceText);

            controller.validatePrice(
                    price);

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

            count =
                    Integer.parseInt(
                            countText);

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

            int age =
                    Integer.parseInt(
                            ageText);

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

        if (category.equals(
                "Figure")) {

            String classification =
                    classificationBox
                    .getValue();

            if (classification == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Classification",
                        "Please select A, D, or H.");

                return;
            }

            newToy =
                    new Figure(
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

        } else if (category.equals(
                "Animal")) {

            String material =
                    materialField
                    .getText()
                    .trim();

            String size =
                    sizeBox
                    .getValue();

            if (material.isEmpty()
                    || size == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Animal Information",
                        "Please enter material and select size.");

                return;
            }

            newToy =
                    new Animal(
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

        } else if (category.equals(
                "Puzzle")) {

            String puzzleType =
                    puzzleTypeBox
                    .getValue();

            if (puzzleType == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Puzzle Type",
                        "Please select M, C, L, T, or R.");

                return;
            }

            newToy =
                    new Puzzle(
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

            String minText =
                    minPlayersField
                    .getText()
                    .trim();

            String maxText =
                    maxPlayersField
                    .getText()
                    .trim();

            String designers =
                    designersField
                    .getText()
                    .trim();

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

                minPlayers =
                        Integer.parseInt(
                                minText);

                maxPlayers =
                        Integer.parseInt(
                                maxText);

                if (minPlayers <= 0
                        || maxPlayers <= 0) {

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

            newToy =
                    new BoardGame(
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

        controller.addToy(
                newToy);

        /*
         * Save the updated inventory.
         */

        controller.saveInventory();

        showAlert(
                Alert.AlertType.INFORMATION,
                "Toy Added",
                "The new "
                + category
                + " was added successfully.");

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

        char first =
                serial.charAt(0);

        if (category.equals(
                "Figure")) {

            return first == '0'
                    || first == '1';

        } else if (category.equals(
                "Animal")) {

            return first == '2'
                    || first == '3';

        } else if (category.equals(
                "Puzzle")) {

            return first == '4'
                    || first == '5'
                    || first == '6';

        } else if (category.equals(
                "Board Game")) {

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

        categoryBox
                .getSelectionModel()
                .clearSelection();

        serialField.clear();
        nameField.clear();
        brandField.clear();
        priceField.clear();
        countField.clear();
        ageField.clear();

        classificationBox
                .getSelectionModel()
                .clearSelection();

        materialField.clear();

        sizeBox
                .getSelectionModel()
                .clearSelection();

        puzzleTypeBox
                .getSelectionModel()
                .clearSelection();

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

        Alert alert =
                new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
