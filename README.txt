# Toy Store Company Inventory Management System

**Course:** COMP 1502

## Authors

- Mohamed El Hassen Taleb Navae
- Pushkar Kwatra
- Nathan Ayalew

## Description

Toy Store Company Inventory Management System is a JavaFX application used to manage a toy store inventory.

The application allows users to search for toys, purchase toys, add new toys, and remove toys from the inventory. It also validates user input and handles errors such as negative toy prices and invalid player ranges for board games.

The application contains three main GUI sections:

### Home
Allows users to search for toys by serial number, toy name, or toy type and purchase available toys.

### Add Toy
Allows users to add a new Figure, Animal, Puzzle, or Board Game to the inventory. The application validates all required information before adding and saving the toy.

### Remove Toys
Displays the current toy inventory and allows users to remove a toy using its serial number.

## Main Class

`mru.tsc.application.App`

## Inventory File

`res/toys.txt`

## Project Structure

- `src/` - Contains the Java source code.
- `test/` - Contains the JUnit test classes.
- `res/` - Contains the toy inventory file and other resources.
- `lib/` - Contains external libraries.
- `doc/` - Contains generated JavaDoc documentation.
- `bin/` - Contains compiled Java files.

## How to Run in Eclipse

1. Import the project into Eclipse.
2. Make sure `res/toys.txt` is located inside the project's `res` folder.
3. Make sure JavaFX is configured correctly.
4. Run `mru.tsc.application.App` as a Java Application.
5. Make sure the project root is being used as the working directory.

## Error Handling

The application includes custom exceptions for:

- Negative toy prices using `InvalidPriceException`.
- Board games where the minimum number of players is greater than the maximum number using `InvalidPlayersException`.

The Add Toy interface also validates serial numbers, duplicate serial numbers, required fields, available count, appropriate age, toy category information, and board-game player information.

## Testing

JUnit tests are included in the `test` folder.

The tests cover:

- Toy model classes.
- Serial number validation.
- Price validation.
- Board-game player validation.
- Custom exceptions.
- Adding Figures.
- Adding Animals.
- Adding Puzzles.
- Adding Board Games.
- Adding multiple toy types to the inventory.
- Duplicate serial-number detection.
- Toy removal.
- Inventory count after removal.
- Search and purchase functionality.

## Documentation

Generated JavaDoc documentation is available at:

`doc/index.html`

## Team Contributions

### Mohamed El Hassen Taleb Navae
- Implemented assigned GUI and project functionality.
- Contributed to integration, testing, and documentation.

### Pushkar Kwatra
- Implemented the Add Toy GUI.
- Added support for Figure, Animal, Puzzle, and Board Game creation.
- Implemented Add Toy input validation.
- Integrated `InvalidPriceException` and `InvalidPlayersException` handling into the Add Toy interface.
- Connected the Add Toy interface to `ToyStoreController`.
- Implemented saving newly added toys to the inventory.
- Added additional JUnit tests for Add Toy functionality and validation.

### Nathan Ayalew
- Implemented assigned GUI and project functionality.
- Contributed to integration, testing, and documentation.
