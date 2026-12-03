Course: COMP1501
Project: Toy Store Company Inventory Management System



Authors: Mohamed El Hassen, Pushkar, Nathan

Description

This is a JavaFX application that helps manage a toy store. Users can search for toys by serial number, name, or type. They can also buy, add, and remove toys, get gift suggestions, and save changes to the inventory.

The application has three main sections:

Home: Search for toys and buy them.

Add Toy: Add new toys by choosing a toy type and entering its information.

Remove Toys: View the toy list and remove toys using their serial numbers.

The application also checks for errors, such as negative toy prices and invalid player numbers for board games.

Main Class

mru.tsc.application.App

Inventory File

res/toys.txt

Project Folders

src: Contains the Java code.

test: Contains the JUnit tests.

res: Contains the inventory file and other resources.

lib: Contains external libraries.

doc: Contains the JavaDoc documentation.

bin: Contains compiled files.

How to Run in Eclipse

Import the project into Eclipse.

Make sure res/toys.txt is in the project's res folder.

Make sure JavaFX is set up correctly.

Run mru.tsc.application.App as a Java Application.

Make sure the project root is used as the working directory.

Documentation

JavaDoc documentation is available in:

doc/index.html

Tests

JUnit tests are included in the test folder. They check the main functions, serial numbers, error handling, and toy removal.