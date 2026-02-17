package ca.bcit.comp2522.termproject.NumberGame;

import java.util.Random;

/**
 * Models the core logic for the 4x5 ascending-number placement game.
 */
public class NumberGame extends AbstractNumberGame {

    private static final int NUMBER_OF_ROWS = 4;
    private static final int NUMBER_OF_COLUMNS = 5;
    private static final int RANDOM_UPPER_BOUND = 999;
    private static final int BOUND_OFFSET = 1;
    private static final int INITIAL_POSITION = 0;

    private final int[][] gameGrid;
    private final Random rand;

    private int currentNumber;

    /**
     * Constructs a NumberGame with an empty grid and a new random generator.
     */
    public NumberGame() {
        gameGrid = new int[NUMBER_OF_ROWS][NUMBER_OF_COLUMNS];
        rand = new Random();
    }

    @Override
    public void resetGrid() {
        for (int i = INITIAL_POSITION; i < NUMBER_OF_ROWS; i++) {
            for (int j = INITIAL_POSITION; j < NUMBER_OF_COLUMNS; j++) {
                gameGrid[i][j] = INITIAL_POSITION;
            }
        }
    }

    @Override
    public void getNextRandom() {
        currentNumber = rand.nextInt(RANDOM_UPPER_BOUND) + BOUND_OFFSET;
    }

    @Override
    public boolean canPlace(final int row, final int column) {

        // 1. Target cell must be empty
        if (gameGrid[row][column] != INITIAL_POSITION) {
            return false;
        }

        // 2. Linear index of this cell in row-major order
        final int targetIndex = row * NUMBER_OF_COLUMNS + column;

        // 3. Scan entire grid
        for (int r = INITIAL_POSITION; r < NUMBER_OF_ROWS; r++) {
            for (int c = INITIAL_POSITION; c < NUMBER_OF_COLUMNS; c++) {

                final int value = gameGrid[r][c];
                if (value == INITIAL_POSITION) {
                    // ignore empty cells
                    continue;
                }

                final int index = r * NUMBER_OF_COLUMNS + c;

                if (index < targetIndex) {
                    // cells BEFORE must be <= currentNumber
                    if (value > currentNumber) {
                        return false;
                    }
                } else if (index > targetIndex) {
                    // cells AFTER must be >= currentNumber
                    if (value < currentNumber) {
                        return false;
                    }
                }
                // if index == targetIndex, we skip (cell is empty anyway)
            }
        }

        // If we reach here, placing currentNumber at (row, column) keeps order valid
        return true;
    }

    @Override
    public void place(final int row,
                      final int column) {
        gameGrid[row][column] = currentNumber;
    }

    @Override
    public int getValueAt(final int row,
                          final int column) {
        return gameGrid[row][column];
    }

    @Override
    public boolean isBoardFull() {
        for (int i = INITIAL_POSITION; i < NUMBER_OF_ROWS; i++) {
            for (int j = INITIAL_POSITION; j < NUMBER_OF_COLUMNS; j++) {
                if (gameGrid[i][j] == INITIAL_POSITION) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean canPlaceAnywhere() {
        for (int row = INITIAL_POSITION; row < NUMBER_OF_ROWS; row++) {
            for (int col = INITIAL_POSITION; col < NUMBER_OF_COLUMNS; col++) {
                if (canPlace(row, col)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean isGameOver() {
        if (isBoardFull()) {
            return true;
        }

        return !canPlaceAnywhere();
    }

    @Override
    public int getCurrentNumber() {
        return currentNumber;
    }
}
