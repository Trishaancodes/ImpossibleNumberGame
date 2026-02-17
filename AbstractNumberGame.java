package ca.bcit.comp2522.termproject.NumberGame;

/**
 * An abstract base class for number-based grid games.
 * <p>
 * This class provides shared constants and utility behaviour for games that
 * operate on a fixed-size grid and generate random numbers for placement.
 * </p>
 *
 * <p>Concrete implementations (such as {@link NumberGame}) must implement
 * the full game logic defined in {@link NumberGameLogic}.</p>
 *
 * @author Trishaan Shetty
 * @version 1.0
 */
public abstract class AbstractNumberGame implements NumberGameLogic {

    /**
     * The default lower bound added to random numbers.
     */
    protected static final int DEFAULT_RANDOM_OFFSET = 1;
    protected static final int INITIAL_POSITION = 0;

    /**
     * Ensures the given grid coordinates are valid.
     *
     * @param row    the row index
     * @param column the column index
     * @param maxRow the maximum allowed row index
     * @param maxCol the maximum allowed column index
     * @return true if (row, column) lies within the grid bounds
     */
    protected boolean isInBounds(final int row,
                                 final int column,
                                 final int maxRow,
                                 final int maxCol) {
        return row >= INITIAL_POSITION && row < maxRow &&
                column >= INITIAL_POSITION && column < maxCol;
    }

    /**
     * Converts a pair of (row, column) coordinates to a row-major index.
     *
     * @param row    the row index
     * @param column the column index
     * @param width  the number of columns in the grid
     * @return the row-major index
     */
    protected int toIndex(final int row,
                          final int column,
                          final int width) {
        return row * width + column;
    }
}
