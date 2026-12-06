package mru.tsc.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mru.tsc.exceptions.InvalidPriceException;
import mru.tsc.exceptions.InvalidPlayersException;
import mru.tsc.model.Animal;
import mru.tsc.model.BoardGame;
import mru.tsc.model.Figure;
import mru.tsc.model.Puzzle;
import mru.tsc.model.Toy;

/**
 * Tests the methods in the ToyStoreController class.
 *
 * These tests cover serial number validation, price validation,
 * player validation, adding toys, and removing toys.
 *
 * @author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 * @version 2.0
 */
class ToyStoreControllerTest {

    private ToyStoreController controller;

    /**
     * Creates a new controller before each test.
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
        assertTrue(
                controller.isValidSerialNumber(
                        "1234567890"));
    }

    /**
     * Tests whether a serial number with fewer
     * than 10 digits is rejected.
     */
    @Test
    void testInvalidSerialNumberLength() {
        assertFalse(
                controller.isValidSerialNumber(
                        "12345"));
    }

    /**
     * Tests whether a serial number containing
     * letters is rejected.
     */
    @Test
    void testSerialNumberWithLetters() {
        assertFalse(
                controller.isValidSerialNumber(
                        "12345ABCDE"));
    }

    /**
     * Tests whether a valid toy price is accepted.
     */
    @Test
    void testValidPrice() {
        assertDoesNotThrow(
                () -> controller.validatePrice(
                        25.99));
    }

    /**
     * Tests whether a negative price throws
     * InvalidPriceException.
     */
    @Test
    void testInvalidPrice() {
        assertThrows(
                InvalidPriceException.class,
                () -> controller.validatePrice(
                        -10.00));
    }

    /**
     * Tests whether a price of zero is accepted.
     */
    @Test
    void testZeroPrice() {
        assertDoesNotThrow(
                () -> controller.validatePrice(
                        0.00));
    }

    /**
     * Tests whether a valid player range is accepted.
     */
    @Test
    void testValidPlayers() {
        assertDoesNotThrow(
                () -> controller.validatePlayers(
                        2, 4));
    }

    /**
     * Tests whether minimum players greater than
     * maximum players throws InvalidPlayersException.
     */
    @Test
    void testInvalidPlayers() {
        assertThrows(
                InvalidPlayersException.class,
                () -> controller.validatePlayers(
                        5, 2));
    }

    /**
     * Tests whether equal minimum and maximum
     * player values are accepted.
     */
    @Test
    void testEqualPlayers() {
        assertDoesNotThrow(
                () -> controller.validatePlayers(
                        2, 2));
    }

    /**
     * Tests adding a Figure to the inventory.
     */
    @Test
    void testAddFigure() {

        Figure figure =
                new Figure(
                        "1000000001",
                        "Spider-Man",
                        "Marvel",
                        29.99,
                        5,
                        "8",
                        "A");

        controller.addToy(figure);

        assertEquals(
                1,
                controller.getToys().size());

        assertSame(
                figure,
                controller.searchBySerialNumber(
                        "1000000001"));
    }

    /**
     * Tests adding an Animal to the inventory.
     */
    @Test
    void testAddAnimal() {

        Animal animal =
                new Animal(
                        "2000000001",
                        "Teddy Bear",
                        "ToyBrand",
                        24.99,
                        4,
                        "3",
                        "Fabric",
                        "M");

        controller.addToy(animal);

        assertEquals(
                1,
                controller.getToys().size());

        assertSame(
                animal,
                controller.searchBySerialNumber(
                        "2000000001"));
    }

    /**
     * Tests adding a Puzzle to the inventory.
     */
    @Test
    void testAddPuzzle() {

        Puzzle puzzle =
                new Puzzle(
                        "4000000001",
                        "Rubik's Cube",
                        "Rubik's",
                        19.99,
                        7,
                        "8",
                        "M");

        controller.addToy(puzzle);

        assertEquals(
                1,
                controller.getToys().size());

        assertSame(
                puzzle,
                controller.searchBySerialNumber(
                        "4000000001"));
    }

    /**
     * Tests adding a BoardGame to the inventory.
     */
    @Test
    void testAddBoardGame() {

        BoardGame boardGame =
                new BoardGame(
                        "7000000001",
                        "Monopoly",
                        "Hasbro",
                        39.99,
                        8,
                        "8",
                        2,
                        6,
                        "Elizabeth Magie");

        controller.addToy(boardGame);

        assertEquals(
                1,
                controller.getToys().size());

        assertSame(
                boardGame,
                controller.searchBySerialNumber(
                        "7000000001"));
    }

    /**
     * Tests that all four toy categories can be
     * stored in the same inventory.
     */
    @Test
    void testAddAllFourToyTypes() {

        Figure figure =
                new Figure(
                        "1000000011",
                        "Figure",
                        "Brand",
                        10.00,
                        1,
                        "5",
                        "A");

        Animal animal =
                new Animal(
                        "2000000012",
                        "Animal",
                        "Brand",
                        20.00,
                        2,
                        "5",
                        "Fabric",
                        "S");

        Puzzle puzzle =
                new Puzzle(
                        "4000000013",
                        "Puzzle",
                        "Brand",
                        30.00,
                        3,
                        "5",
                        "L");

        BoardGame boardGame =
                new BoardGame(
                        "7000000014",
                        "Board Game",
                        "Brand",
                        40.00,
                        4,
                        "5",
                        2,
                        4,
                        "Designer");

        controller.addToy(figure);
        controller.addToy(animal);
        controller.addToy(puzzle);
        controller.addToy(boardGame);

        assertEquals(
                4,
                controller.getToys().size());
    }

    /**
     * Tests whether a serial number is reported
     * as existing after a toy has been added.
     */
    @Test
    void testSerialNumberExistsAfterAdd() {

        Figure figure =
                new Figure(
                        "1000000020",
                        "Figure",
                        "Brand",
                        10.00,
                        1,
                        "5",
                        "A");

        controller.addToy(figure);

        assertTrue(
                controller.serialNumberExists(
                        "1000000020"));

        assertFalse(
                controller.serialNumberExists(
                        "1000000021"));
    }

    /**
     * Tests whether an existing toy can be removed.
     */
    @Test
    void testRemoveExistingToy() {

        Toy toy =
                new Animal(
                        "2000000031",
                        "Teddy Bear",
                        "ToyBrand",
                        15.99,
                        5,
                        "3",
                        "Cotton",
                        "S");

        controller.addToy(toy);

        boolean result =
                controller.removeToy(toy);

        assertTrue(result);

        assertFalse(
                controller.getToys()
                .contains(toy));
    }

    /**
     * Tests whether removing a toy that is not
     * in the inventory returns false.
     */
    @Test
    void testRemoveNonExistingToy() {

        Toy toy =
                new Animal(
                        "2000000032",
                        "Toy Rabbit",
                        "ToyBrand",
                        12.99,
                        3,
                        "3",
                        "Cotton",
                        "M");

        boolean result =
                controller.removeToy(toy);

        assertFalse(result);
    }

    /**
     * Tests whether inventory size decreases
     * after removing a toy.
     */
    @Test
    void testInventoryCountAfterRemoval() {

        Toy firstToy =
                new Animal(
                        "2000000033",
                        "Teddy Bear",
                        "ToyBrand",
                        15.99,
                        5,
                        "3",
                        "Cotton",
                        "S");

        Toy secondToy =
                new Animal(
                        "2000000034",
                        "Toy Rabbit",
                        "ToyBrand",
                        12.99,
                        3,
                        "3",
                        "Cotton",
                        "M");

        controller.addToy(firstToy);
        controller.addToy(secondToy);

        assertEquals(
                2,
                controller.getToys().size());

        controller.removeToy(firstToy);

        assertEquals(
                1,
                controller.getToys().size());
    }
}
