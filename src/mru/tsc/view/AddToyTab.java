package mru.tsc.view;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import mru.tsc.controller.*;

/*
 *@author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 *@version 1

 */

public class AddToyTab {
	private  ToyStoreController controller;
	
	public AddToyTab (ToyStoreController controller) {
		this.controller = controller;
	}
	
	public Tab createdTab() {
		
		Tab tab = new Tab("Add Toy");
		
		Label label = new Label ("Add toys here to the inventory");
		
		tab.setContent(label);
		tab.setClosable(false);
		
		return tab;
		
	}

}
