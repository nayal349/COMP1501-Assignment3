package mru.tsc.view;
import mru.tsc.controller.ToyStoreController;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import javafx.scene.control.RadioButton;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.ToggleGroup;


public class HomeTab {
	
	private  ToyStoreController controller;
	
	public HomeTab (ToyStoreController controller) {
		this.controller = controller;
		
	}
	public Tab createdTab () {
		Tab tab = new Tab("Home");
		
		Label header = new Label ("welcome to Toy Store Company");
		Label searchInventory = new Label ("Search Inevntory");
		BorderPane borderpane = new BorderPane();
		
		
		RadioButton searchBySerialNumber = new RadioButton("Serial Number");
		RadioButton  searchByName = new RadioButton("Name");
		RadioButton  searchByType = new RadioButton("Type");
		
		ToggleGroup searchBy  = new ToggleGroup ();
		
		searchBySerialNumber.setToggleGroup(searchBy);
		searchByName.setToggleGroup(searchBy);
		searchByType.setToggleGroup(searchBy);
		
		searchBySerialNumber.setSelected(true);
		
		
		
		
		//Input fields 
		//Search by Serial Number
		
		Label serialNumberLabel = new Label ("Serial Number");
		
		TextField searchFieldSerialNumber = new TextField();
		
		searchFieldSerialNumber.setPromptText("Enter Serial Number");
		
		//search by Name
		
		
		Label nameLabel = new Label ("Name");
		
		TextField searchFieldName = new TextField();
		
		searchFieldName.setPromptText("Enter Name");
		
		// Search by Type
		
		Label typeLabel = new Label ("Type");
		ComboBox <String> combobox = new ComboBox();
		
		combobox.getItems().addAll("Animal", "Board Game", "Figure", "Puzzle");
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
		
		
		
		
		VBox vbox =new VBox (10, searchInventory, searchBySerialNumber, searchByName, searchByType, inputGrid);
		borderpane.setTop(header);
		borderpane.setLeft(vbox);
		
		
		borderpane.setAlignment(header, Pos.CENTER);
		tab.setContent(borderpane);
		
		
		tab.setClosable(false);
		return tab;
	}

}
