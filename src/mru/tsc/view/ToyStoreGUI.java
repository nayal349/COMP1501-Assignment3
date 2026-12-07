package mru.tsc.view;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tab;
import mru.tsc.controller.*;

/*
 *@author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 *@version 1

 */
public class ToyStoreGUI extends Application{
	private ToyStoreController controller;
	public static void main(String []args) {
		launch(args);
	}
	
	public void start(Stage primaryStage) {
		controller = new ToyStoreController();
		controller.loadInventory();
		
		primaryStage.setTitle("Toy Store Company");
		
		TabPane tabpane = new TabPane();
		
		HomeTab home = new HomeTab(controller);
		Tab homeTab = home.createdTab();
		
		AddToyTab addToy = new AddToyTab(controller);
		Tab addToyTab = addToy.createdTab();
		
		RemoveToyTab removeToy = new RemoveToyTab(controller);
		Tab removeToyTab = removeToy.createdtab();
		
		
		
		//Prevent users from closing the tabs.
		homeTab.setClosable(false);
		
		tabpane.getTabs().addAll(homeTab,addToyTab,removeToyTab);
		
		
		Scene scene = new Scene(tabpane, 900, 600);
		/*
		 * loaded custom css,
		 */
		scene.getStylesheets().add(
			    getClass().getResource("toystore.css").toExternalForm() );
		
		primaryStage.setScene(scene);
		primaryStage.show();
	}

    
}