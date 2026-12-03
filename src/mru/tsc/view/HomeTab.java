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
/*
 *@author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 *@version 1

 */
public class HomeTab {
	
	
	private  ToyStoreController controller;
	
	private ListView <Toy> toyList;

	private TextField searchFieldSerialNumber;
	private TextField searchFieldName;
	
	private ComboBox <String> combobox;
	
	private RadioButton searchBySerialNumber;
	private RadioButton  searchByName;
	private RadioButton  searchByType;
	
	
	public HomeTab (ToyStoreController controller) {
		this.controller = controller;
		
	}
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
		combobox = new ComboBox();
		
		
		
		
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
		
		toyList.getItems().addAll(controller.getToys());
		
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
	public void handleClear() {
		searchFieldSerialNumber.clear();
		searchFieldName.clear();
		combobox.getSelectionModel().clearSelection();
		toyList.getItems().clear();
		
		searchBySerialNumber.setSelected(true);
		
	}
	public void handleSearch() {
		
		toyList.getItems().clear();
		if (searchBySerialNumber.isSelected()) {
			
				String serial = searchFieldSerialNumber.getText();
					
				Toy result = controller.searchBySerialNumber(serial);
					
				if (result != null) {
						toyList.getItems().add(result);
					}
				else if(!controller.isValidSerialNumber(serial)) {
					System.out.println("Invalid serial Number");
				}
				
				
			
		}
			
		else if(searchByName.isSelected()) {
			
			String name = searchFieldName.getText().trim();
			
			if (!name.isEmpty()) {
				toyList.getItems().addAll(controller.searchByName(name));
			}
		
			
			
		}
		else if(searchByType.isSelected()) {
			int index = combobox.getSelectionModel().getSelectedIndex();
			if(index != -1) {
				int type = index + 1;
				
				toyList.getItems().addAll(controller.searchByType(type));
				
			}
		}
	}
	
	public void handleBuy() {
		
		Toy selectedToy = toyList.getSelectionModel().getSelectedItem();
		boolean purchased = controller.purchaseToy(selectedToy);
		if(selectedToy == null) {
			return;
		}
		
		if (purchased) {
			toyList.refresh();
			
			controller.saveInventory();
		}
		else {
			
			//Still need to find a way to display this message to user using popups or alerts 
			System.out.println("Out of Stock");
		}
		
		
	}

}
