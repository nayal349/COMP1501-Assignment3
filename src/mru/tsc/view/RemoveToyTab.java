package mru.tsc.view;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import mru.tsc.controller.ToyStoreController;

public class RemoveToyTab {
	private  ToyStoreController controller;
	public RemoveToyTab ( ToyStoreController controller) {
		this.controller = controller;
	}
	
	public Tab createdtab() {
		Tab tab = new Tab ("Remove Toys");
		
		Label label = new Label ("Remove Toys here");
		
		tab.setContent(label);
		tab.setClosable(false);
		
		return tab;
	}
}
