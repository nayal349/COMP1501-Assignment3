package mru.tsc.application;

import mru.tsc.controller.ToyStoreController;
import mru.tsc.view.ToyStoreMenu;
import javafx.application.*;
import mru.tsc.view.*;
/**
* Main class of the Toy Store Company.
* Runs the application.
*/
public class App {

/**
* Main method that starts the program.
* @param args command-line arguments
*/
	public static void main(String[] args) {
		startApplication();
	}

/**
* Starts the application by lunching the ToyStoreGui
* and displaying the menu.
*/
	public static void startApplication() {

		 Application.launch(ToyStoreGUI.class);
	}
}
