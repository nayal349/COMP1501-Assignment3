package mru.tsc.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mru.tsc.exceptions.InvalidPriceException;
import mru.tsc.exceptions.InvalidPlayersException;
import mru.tsc.model.Animal;
import mru.tsc.model.Toy;

/**
 * Tests the methods in the ToyStoreController class.
 *
 * These tests cover serial number validation, price validation,
 * player validation, and removing toys from the inventory.
 */
class ToyStoreControllerTest {

    private ToyStoreController controller;

    /**
     * Creates a new controller before each test.
     * This ensures that every test starts with an empty inventory.
     */
    @BeforeEach
    void setUp() {
        controller = new ToyStoreController();
    }

    /**
     * Tests whether a valid 10-digit serial number is accepted.
     */
    @Test
    void testValidSerialNumber() {
        assertTrue(controller.isValidSerialNumber("1234567890"));
    }

    /**
     * Tests whether a serial number with fewer than 10 digits is rejected.
     */
    @Test
    void testInvalidSerialNumberLength() {
        assertFalse(controller.isValidSerialNumber("12345"));
    }

    /**
     * Tests whether a serial number containing letters is rejected.
     */
    @Test
    void testSerialNumberWithLetters() {
        assertFalse(controller.isValidSerialNumber("12345ABCDE"));
    }

    /**
     * Tests whether a valid toy price is accepted without an exception.
     */
    @Test
    void testValidPrice() {
        assertDoesNotThrow(() -> controller.validatePrice(25.99));
    }

    /**
     * Tests whether a negative toy price throws InvalidPriceException.
     */
    @Test
    void testInvalidPrice() {
        assertThrows(InvalidPriceException.class,
                () -> controller.validatePrice(-10.00));
    }

    /**
     * Tests whether a valid number of players is accepted.
     */
    @Test
    void testValidPlayers() {
        assertDoesNotThrow(() -> controller.validatePlayers(2, 4));
    }

    /**
     * Tests whether minimum players greater than maximum players
     * throws InvalidPlayersException.
     */
    @Test
    void testInvalidPlayers() {
        assertThrows(InvalidPlayersException.class,
                () -> controller.validatePlayers(5, 2));
    }

    /**
     * Tests whether an existing toy can be removed from the inventory.
     */
    @Test
    void testRemoveExistingToy() {

        // Create a sample toy and add it to the inventory.
        Toy toy = new Animal("2000000001", "Teddy Bear", "ToyBrand",
                15.99, 5, "3+", "Cotton", "Small");

        controller.addToy(toy);

        // Remove the toy using the controller.
        boolean result = controller.removeToy(toy);

        // Check that removal was successful.
        assertTrue(result);
        assertFalse(controller.getToys().contains(toy));
    }

    /**
     * Tests whether removing a toy that is not in the inventory
     * returns false.
     */
    @Test
    void testRemoveNonExistingToy() {

        // Create a toy but do not add it to the inventory.
        Toy toy = new Animal("2000000002", "Toy Rabbit", "ToyBrand",
                12.99, 3, "3+", "Cotton", "Medium");

        // Attempt to remove the toy.
        boolean result = controller.removeToy(toy);

        // The controller should not remove a toy that is not stored.
        assertFalse(result);
    }

    /**
     * Tests whether the inventory count decreases after removing a toy.
     */
    @Test
    void testInventoryCountAfterRemoval() {

        // Add two toys to the inventory.
        Toy firstToy = new Animal("2000000003", "Teddy Bear", "ToyBrand",
                15.99, 5, "3+", "Cotton", "Small");

        Toy secondToy = new Animal("2000000004", "Toy Rabbit", "ToyBrand",
                12.99, 3, "3+", "Cotton", "Medium");

        controller.addToy(firstToy);
        controller.addToy(secondToy);

        // Check the inventory before removal.
        assertEquals(2, controller.getToys().size());

        // Remove the first toy.
        controller.removeToy(firstToy);

        // Check that the inventory now contains one toy.
        assertEquals(1, controller.getToys().size());
    }
}
