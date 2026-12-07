Toy Store Company Inventory Management System

Course: COMP 1502
Assignment: Assignment 3
Authors: Mohammed El Hassen Taleb Navae, Pushkar Kwatra, Nathan Ayalew

Project Description

The Toy Store Company Inventory Management System is a Java and JavaFX application used to manage a toy store inventory.

Assignment 3 extends the previous console-based Toy Store application by providing a graphical user interface using JavaFX while continuing to use the existing controller, model classes, custom exceptions, file handling, and inventory system.

The application allows users to search for toys, purchase toys, add new toys, remove toys, save inventory changes, and record application activity in a log file.

Main Features

The JavaFX application contains three main tabs:

Home Tab

The Home tab allows the user to:

* Search for toys by serial number
* Search for toys by name
* Search for toys by toy type
* View matching toys in a ListView
* Select and purchase a toy
* Receive warning messages for invalid input
* Receive a “No Results” message when no matching toys are found
* Receive an out-of-stock warning when necessary
* Automatically save the inventory after a successful purchase

Add Toy Tab

The Add Toy tab allows the user to add four different toy categories:

* Figure
* Animal
* Puzzle
* Board Game

The form collects the common toy information as well as category-specific information.

The application validates:

* 10-digit serial numbers
* Duplicate serial numbers
* Serial number and toy category compatibility
* Required fields
* Price values
* Available count
* Appropriate age
* Figure classification
* Animal material and size
* Puzzle type
* Board Game minimum and maximum players
* Board Game designers

The application handles InvalidPriceException when a negative price is entered and InvalidPlayersException when the minimum number of players is greater than the maximum number of players.

After a toy is successfully added, the updated inventory is saved to the inventory file.

Remove Toy Tab

The Remove Toy tab displays the current inventory in a ListView.

A user can remove a toy by either selecting a toy directly from the ListView or entering its 10-digit serial number.

The application validates the serial number, checks whether the toy exists, removes the toy, refreshes the displayed inventory, saves the updated inventory, and displays appropriate success or error messages.

Toy Categories

The system supports four toy categories.

Figure
Contains a classification.

Animal
Contains material and size information.

Puzzle
Contains a puzzle type.

Board Game
Contains minimum players, maximum players, and designer information.

All toy categories inherit the common attributes defined in the abstract Toy class.

Error Handling

The application includes two custom exceptions:

InvalidPriceException
Thrown when a toy is given a negative price.

InvalidPlayersException
Thrown when the minimum number of players for a Board Game is greater than the maximum number of players.

JavaFX Alert windows are also used throughout the GUI to notify users about invalid input, unsuccessful searches, missing selections, out-of-stock toys, and successful operations.

Logging

The application creates and updates:

res/toystore.log

while the program is running.

The log records important application activity including:

* Inventory loading
* Adding a toy
* Purchasing a toy
* Removing a toy
* Saving the inventory

Each log entry includes the date and time of the activity.

Inventory File

Toy inventory data is loaded from and saved to:

res/toys.txt

Changes caused by adding, purchasing, or removing toys are saved back to the inventory file.

Project Structure

The project contains the following main folders:

src/mru/tsc/application
Contains the application entry point.

src/mru/tsc/controller
Contains ToyStoreController, which manages inventory operations, validation, searching, purchasing, adding, removing, saving, and logging.

src/mru/tsc/model
Contains Toy, Figure, Animal, Puzzle, and BoardGame.

src/mru/tsc/view
Contains the JavaFX GUI classes, FXML file, and the previous console menu.

src/mru/tsc/exceptions
Contains the custom exception classes.

test/mru/tsc
Contains the JUnit test classes.

res
Contains the toy inventory file and application log file.

doc
Contains generated Javadoc documentation.

bin
Contains compiled application files.

Testing

JUnit tests are included for the controller, model classes, custom exceptions, and console menu.

Testing includes serial number validation, price validation, player validation, toy creation, adding all four toy types, duplicate checking, removing toys, inherited model attributes, setters, getters, toString() methods, and exception constructors.

The application was also manually tested through the JavaFX interface for searching, purchasing, adding, removing, validation, inventory saving, and logging.

Running the Application

The main application class is:

mru.tsc.application.App

JavaFX must be configured in the development environment before running the application.

Run App.java as a Java Application to launch the JavaFX Toy Store interface.

Team Contributions

Mohammed El Hassen Taleb Navae

Implemented and worked on the Home/Search functionality, including inventory searching, purchasing functionality, JavaFX interface components, and integration with the Toy Store controller.

Pushkar Kwatra

Implemented the Add Toy JavaFX interface and support for adding Figure, Animal, Puzzle, and Board Game objects. Added input validation, duplicate serial-number checking, category-specific validation, InvalidPriceException and InvalidPlayersException handling, controller integration, inventory saving, and additional JUnit tests for adding toys.

Also completed final project integration work including application logging, no-result search alerts, ListView-based toy removal support, JavaFX/FXML cleanup, and final application testing.

Nathan Ayalew

Implemented and worked on the Remove Toy functionality, including the Remove Toy JavaFX interface, inventory ListView, serial-number based removal, controller integration, inventory saving, and removal success/error handling.

Documentation

Javadoc documentation is included for the application classes, controller, models, views, exceptions, and methods.

The final Javadoc is stored in the doc folder.

Repository

The complete project source code, tests, documentation, resources, and Git history are maintained in the team’s GitHub repository.
