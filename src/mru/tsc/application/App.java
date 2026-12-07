package mru.tsc.application;

import javafx.application.Application;
import mru.tsc.view.ToyStoreGUI;

/**
 * Main class of the Toy Store Company.
 * Runs the application.
 *
 * @author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 * @version 1
 */
public class App {

    /**
     * Main method that starts the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        startApplication(args);
    }

    /**
     * Starts the application by launching the ToyStoreGUI.
     *
     * @param args command-line arguments
     */
    public static void startApplication(String[] args) {
        Application.launch(ToyStoreGUI.class, args);
    }
}
