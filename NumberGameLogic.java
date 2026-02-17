package ca.bcit.comp2522.termproject.NumberGame;

/**
 * Represents the core behaviour required for a number placement game.
 */
public interface NumberGameLogic {

    /**
     * Resets the internal grid to its initial empty state.
     */
    void resetGrid();

    /**
     * Generates the next random number to be placed.
     */
    void getNextRandom();

    /**
     * Determines if the current number can be placed at the given cell.
     *
     * @param row    the row index
     * @param column the column index
     * @return true if placement is allowed; false otherwise
     */
    boolean canPlace(int row, int column);

    /**
     * Places the current number into the specified cell.
     *
     * @param row    the row index
     * @param column the column index
     */
    void place(int row, int column);

    /**
     * Gets the value currently stored at the given cell.
     *
     * @param row    the row index
     * @param column the column index
     * @return the value at that cell
     */
    int getValueAt(int row, int column);

    /**
     * Checks if the board is completely filled.
     *
     * @return true if all cells are non-zero; false otherwise
     */
    boolean isBoardFull();

    /**
     * Checks whether the current number can be placed anywhere on the board.
     *
     * @return true if at least one valid placement exists; false otherwise
     */
    boolean canPlaceAnywhere();

    /**
     * Determines whether the game is over.
     *
     * @return true if the board is full or no valid moves exist
     */
    boolean isGameOver();

    /**
     * Returns the current number that the player must place.
     *
     * @return the current number
     */
    int getCurrentNumber();
}
