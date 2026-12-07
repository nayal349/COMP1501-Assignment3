package mru.tsc.view;
import mru.tsc.controller.ToyStoreController;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import mru.tsc.model.Toy;

import javafx.scene.control.RadioButton;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ListView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;


/*
 *@author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 *@version 1

 */



/**
 * Represents the Home tab of the Toy Store Company application.
 * Allows users to search inventory and purchase toys.
 */
public class HomeTab {
	
	/** Controller used to manage the toy inventory. */
	private  ToyStoreController controller;
	
	
	/** ListView used to display search results. */
	private ListView <Toy> toyList;

	/** Input field for searching by serial number. */
	private TextField searchFieldSerialNumber;
	
	/** Input field for searching by toy name. */
	private TextField searchFieldName;
	
	/** ComboBox used to select a toy type. */
	private ComboBox <String> combobox;
	
	
	/** Radio button for searching by serial number. */
	private RadioButton searchBySerialNumber;
	
	/** Radio button for searching by toy name. */
	private RadioButton  searchByName;
	
	/** Radio button for searching by toy type. */
	private RadioButton  searchByType;
	
	
	
	
	/**
	 * Constructs the Home tab with the specified controller.
	 *
	 * @param controller the controller used to manage toy inventory
	 */
	public HomeTab (ToyStoreController controller) {
		this.controller = controller;
		
	}
	
	
	/**
	 * Creates the Home tab and initializes its GUI components
	 * and event handlers.
	 *
	 * @return the completed Home tab
	 */
	public Tab createdTab () {
		Tab tab = new Tab("Home");
		
		Label header = new Label ("welcome to Toy Store Company");
		Label searchInventory = new Label ("Search Inevntory");
		BorderPane borderpane = new BorderPane();
		
		
		searchBySerialNumber = new RadioButton("Serial Number");
		searchByName = new RadioButton("Name");
		searchByType = new RadioButton("Type");
		
		ToggleGroup searchBy  = new ToggleGroup ();
		
		searchBySerialNumber.setToggleGroup(searchBy);
		searchByName.setToggleGroup(searchBy);
		searchByType.setToggleGroup(searchBy);
		
		searchBySerialNumber.setSelected(true);
		
		
		
		
		//Input fields 
		//Search by Serial Number
		
		Label serialNumberLabel  = new Label ("Serial Number");
		
		searchFieldSerialNumber = new TextField();
		
		searchFieldSerialNumber.setPromptText("Enter Serial Number");
		
		//search by Name
		
		
		Label nameLabel = new Label ("Name");
		
		searchFieldName = new TextField();
		
		searchFieldName.setPromptText("Enter Name");
		
		// Search by Type
		
		Label typeLabel = new Label ("Type");
		combobox = new ComboBox<>();
		
		
		
		
		combobox.getItems().addAll("Figure", "Animal", "Puzzle", "Board Game");
		combobox.setPromptText("Select Type");
		
		
		
		GridPane inputGrid = new GridPane();

		inputGrid.setHgap(10);
		inputGrid.setVgap(10);

		// Row 0
		inputGrid.add(serialNumberLabel, 0, 0);
		inputGrid.add(searchFieldSerialNumber, 1, 0);

		// Row 1
		inputGrid.add(nameLabel, 0, 1);
		inputGrid.add(searchFieldName, 1, 1);

		// Row 2
		inputGrid.add(typeLabel, 0, 2);
		inputGrid.add(combobox, 1, 2);
		
		//ListView for the Toys
		toyList = new ListView<>();
		toyList.setPrefHeight(400);
		toyList.setPrefWidth(500);
		
		
		//Clear, search and buy button
		Button searchButton = new Button("Search");
		Button clearButton = new Button("Clear");
		Button buyButton = new Button("Buy");
		
		//event handler to setOn when clear is clicked
		clearButton.setOnAction(e -> handleClear());
		
		//event handler to setOn when search is clicked
		searchButton.setOnAction(e -> handleSearch());
		
		//event handler to setOn when buy is clicked
		buyButton.setOnAction(e -> handleBuy());
		
		
		HBox buttonLayout = new HBox(10, searchButton, clearButton);
		
		buttonLayout.setAlignment(Pos.CENTER);
		
		VBox resultLayout = new VBox(10,toyList, buyButton);
		resultLayout.setAlignment(Pos.CENTER);
		
		VBox vbox =new VBox (10, searchInventory, searchBySerialNumber, searchByName, searchByType, inputGrid, buttonLayout);
		borderpane.setTop(header);
		borderpane.setLeft(vbox);
		borderpane.setCenter(resultLayout);
		
		
		borderpane.setAlignment(header, Pos.CENTER);
		tab.setContent(borderpane);
		
		
		tab.setClosable(false);
		return tab;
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

	        String serial =
	                searchFieldSerialNumber.getText();

	        if (!controller.isValidSerialNumber(serial)) {

	            Alert alertInvalidSerialNumber =
	                    new Alert(AlertType.WARNING);

	            alertInvalidSerialNumber.setTitle(
	                    "Invalid Serial Number");

	            alertInvalidSerialNumber.setContentText(
	                    "The serial number is invalid. Please try again!");

	            searchFieldSerialNumber.clear();

	            alertInvalidSerialNumber.showAndWait();

	            return;
	        }

	        Toy result =
	                controller.searchBySerialNumber(serial);

	        if (result != null) {

	            toyList.getItems().add(result);

	        } else {

	            Alert alertNoResults =
	                    new Alert(AlertType.INFORMATION);

	            alertNoResults.setTitle("No Results");

	            alertNoResults.setContentText(
	                    "No toy was found with that serial number.");

	            alertNoResults.showAndWait();
	        }
	    }

	    else if (searchByName.isSelected()) {

	        String name =
	                searchFieldName.getText().trim();

	        if (!name.isEmpty()) {

	            toyList.getItems().addAll(
	                    controller.searchByName(name));

	            if (toyList.getItems().isEmpty()) {

	                Alert alertNoResults =
	                        new Alert(AlertType.INFORMATION);

	                alertNoResults.setTitle("No Results");

	                alertNoResults.setContentText(
	                        "No toys were found with that name.");

	                alertNoResults.showAndWait();
	            }

	        } else {

	            Alert alertEmptyName =
	                    new Alert(AlertType.WARNING);

	            alertEmptyName.setContentText(
	                    "Please enter a toy name.");

	            alertEmptyName.showAndWait();
	        }
	    }

	    else if (searchByType.isSelected()) {

	        int index =
	                combobox.getSelectionModel()
	                        .getSelectedIndex();

	        if (index != -1) {

	            int type = index + 1;

	            toyList.getItems().addAll(
	                    controller.searchByType(type));

	            if (toyList.getItems().isEmpty()) {

	                Alert alertNoResults =
	                        new Alert(AlertType.INFORMATION);

	                alertNoResults.setTitle("No Results");

	                alertNoResults.setContentText(
	                        "No toys were found with that type.");

	                alertNoResults.showAndWait();
	            }

	        } else {

	            Alert alertNoTypeSelected =
	                    new Alert(AlertType.WARNING);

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
		if(selectedToy == null) {
			Alert alertNoToySelected = new Alert(AlertType.WARNING);
			alertNoToySelected.setTitle("No Toy Selected");
			alertNoToySelected.setContentText("Please select a toy first.");
			alertNoToySelected.showAndWait();
	        return;
			
			
		}
		 if (selectedToy.getAvailableCount() <= 0) {
		        Alert alertOfStock = new Alert(AlertType.WARNING);
		        alertOfStock.setTitle("Out of Stock");
		        alertOfStock.setContentText("This item is out of stock!");
		        alertOfStock.showAndWait();
		        return;
		    }
		
		boolean purchased = controller.purchaseToy(selectedToy);
		
		
		
		 if (purchased) {
		        toyList.refresh();
		        controller.saveInventory();

		        Alert alertPurchasedSuccessfully = new Alert(AlertType.INFORMATION);
		        alertPurchasedSuccessfully.setTitle("Purchase Successful");
		        alertPurchasedSuccessfully.setContentText("Toy purchased successfully!");
		        alertPurchasedSuccessfully.showAndWait();
		    }
		
		
	}

}
