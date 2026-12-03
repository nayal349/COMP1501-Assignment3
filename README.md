# Toy Store Company - Assignment 3


Course: COMP 1502  
Group: 5  
Authors: Mohamed El Hassen, Nathan, Pushkar

## Overview

Toy Store Company is a JavaFX application for managing a toy store's inventory. It lets users search for toys, buy toys, add new toys, and remove toys through a graphical interface.

## Features

- Search for toys by serial number, name, or type.
- View search results in the application.
- Purchase toys and update their available stock.
- Add toys to the inventory.
- Remove toys using their serial numbers.
- Get gift suggestions.
- Save inventory changes to "res/toys.txt".
- Check for errors such as negative toy prices and invalid player numbers for board games.

## Toy categories

The application uses an abstract "Toy" class and four toy categories:

- Figure :- includes a classification.
- Animal :- includes material and size.
- Puzzle :- includes a puzzle type.
- BoardGame :- includes minimum and maximum players and designers.

The ToyStoreController manages the inventory. The view package contains the JavaFX screens. Custom exceptions include InvalidPriceException and InvalidPlayersException.

## Main class

mru.tsc.application.App

## Inventory file

res/toys.txt

## Project structure
src/
  mru/tsc/application/   App.java
  mru/tsc/controller/    ToyStoreController.java
  mru/tsc/exceptions/    InvalidPriceException.java, InvalidPlayersException.java
  mru/tsc/model/         Toy.java, Figure.java, Animal.java, Puzzle.java, BoardGame.java
  mru/tsc/view/          JavaFX view classes
test/                    JUnit test classes
res/                     toys.txt and other resources
lib/                     External libraries
doc/                     Generated JavaDoc
bin/                     Compiled files

## Running the application in Eclipse

1. Import the project into Eclipse as a Java project.
2. Make sure "res/toys.txt" is in the project's "res" folder.
3. Make sure JavaFX is set up correctly in the project.
4. Run "mru.tsc.application.App" as a Java Application.
5. Make sure the project's root folder is used as the working directory so the application can find res/toys.txt.

## Documentation and tests

- **JavaDoc:** Open "doc/index.html" in a browser after generating the documentation.
- **JUnit tests:** The test classes are in the "test" source folder. Run them from Eclipse using **Run As → JUnit Test**.

## Contributors

- Mohamed El Hassen
- Nathan
- Pushkar
