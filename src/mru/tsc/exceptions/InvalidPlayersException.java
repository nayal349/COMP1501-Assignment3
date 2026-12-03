package mru.tsc.exceptions;

/**
 * Represents an exception that occurs when a board game's
 * minimum number of players is greater than its maximum.
 *@author Mohammed El Hassen Taleb Navae, Nathan Ayalew, Pushkar Kwatra
 *@version 1
 */
public class InvalidPlayersException extends Exception {

    /**
     * Creates an InvalidPlayersException with an error message.
     *
     * @param message explains why the player count is invalid
     */
    public InvalidPlayersException(String message) {
        super(message);
    }
}
