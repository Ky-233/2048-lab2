package cn.edu.gtiit.game2048;

import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Sample tests for {@link Board}. Extend this class with your own tests (Phase 2).
 *
 * <p>Tip: {@link Board#of(int[][])} builds a board with exactly the cells you want and no
 * random tiles, so the expected result of a move is fully determined.
 */
@DisplayName("Board")
class BoardTest {

    /** Returns the values of all cells of a board, row by row. */
    private static int[][] valuesOf(Board board) {
        int n = board.getSize();
        int[][] values = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = board.getCell(r, c).getValue();
            }
        }
        return values;
    }

    @Test
    @DisplayName("Board.of creates a board with exactly the given cells and score 0")
    void ofCreatesTheGivenBoard() {
        int[][] values = {
                {2, 0, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 8},
        };
        Board board = Board.of(values);
        assertEquals(4, board.getSize());
        assertEquals(0, board.getScore());
        assertArrayEquals(values, valuesOf(board));
    }

    @Test
    @DisplayName("moving left merges two equal tiles and adds the new tile to the score")
    void moveLeftMergesTwoEqualTiles() {
        Board board = Board.of(new int[][]{
                {2, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        });

        boolean changed = board.moveLeft();

        assertTrue(changed);
        assertArrayEquals(new int[][]{
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    // added tests

    // reading and updating cells

    @Test
    @DisplayName("a valid position can be read and updated without changing other cells or the score")
    void validPositionCanBeReadAndUpdated() {
        Board board = Board.of(new int[][]{
                {2, 2},
                {8, 4}
        });
        board.moveLeft();

        assertEquals(4, board.getScore());
        assertEquals(8, board.getCell(1, 0).getValue());

        board.setCell(1, 0, new Cell(16));

        assertArrayEquals(new int[][]{
                {4, 0},
                {16, 4}
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("positions outside the board cannot be read or updated")
    void outOfBoundsPositionsCannotBeReadOrUpdated() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {0, 4}
        });
        Cell replacement = new Cell(8);

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(-1, 0, replacement));

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(2, 0, replacement));

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, -1, replacement));

        assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(0, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(0, 2, replacement));
    }

    @Test
    @DisplayName("setCell rejects null at a valid position")
    void setCellRejectsNull() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {0, 4}
        });

        assertThrows(IllegalArgumentException.class, () -> board.setCell(0, 0, null));
    }

    // creating and copying boards

    // helper function for checking board status
    private static void assertStartingBoard(Board board, int expectedSize, int expectedTileCount) {
        assertEquals(expectedSize, board.getSize());
        assertEquals(0, board.getScore());

        int tileCount = 0;
        for (int row = 0; row < expectedSize; row++) {
            for (int col = 0; col < expectedSize; col++) {
                int value = board.getCell(row, col).getValue();
                if (value != 0) {
                    assertTrue(value == 2 || value == 4);
                    tileCount++;
                }
            }
        }

        assertEquals(expectedTileCount, tileCount);
    }

    @Test
    @DisplayName("default and custom-sized boards start with two tiles and zero score")
    void newBoardsStartWithTwoTilesAndZeroScore() {
        assertStartingBoard(new Board(), 4, 2);
        assertStartingBoard(new Board(3), 3, 2);
    }

    @Test
    @DisplayName("a one-by-one board starts with one tile and zero score")
    void oneByOneBoardStartsWithOneTile() {
        assertStartingBoard(new Board(1, new Random(42)), 1, 1);
    }

    @Test
    @DisplayName("board constructors reject non-positive sizes and a null random generator")
    void constructorsRejectInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Board(-1));
        assertThrows(IllegalArgumentException.class, () -> new Board(0, new Random(42)));
        assertThrows(NullPointerException.class, () -> new Board(2, null));
    }

    @Test
    @DisplayName("Board.of rejects missing, empty or invalid matrix data")
    void ofRejectsInvalidMatrixData() {
        assertThrows(NullPointerException.class, () -> Board.of(null));
        assertThrows(NullPointerException.class, () -> Board.of(new int[][]{null}));
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[][]{{2, 4}}));
        assertThrows(IllegalArgumentException.class, () -> Board.of(new int[][]{{-2}}));
        assertThrows(NullPointerException.class, () -> Board.of(new int[][]{{0}}, null));
    }

    @Test
    @DisplayName("a copied board starts with the same contents and score and changes independently")
    void copyPreservesBoardAndCanBeChangedIndependently() {
        Board original = Board.of(new int[][]{
                {2, 2},
                {4, 0}
        });
        original.moveLeft();

        Board copy = new Board(original);

        assertEquals(2, copy.getSize());
        assertEquals(4, copy.getScore());
        assertArrayEquals(new int[][]{{4, 0}, {4, 0}}, valuesOf(copy));

        copy.moveUp();

        assertEquals(12, copy.getScore());
        assertEquals(4, original.getScore());
        assertArrayEquals(new int[][]{{8, 0}, {0, 0}}, valuesOf(copy));
        assertArrayEquals(new int[][]{{4, 0}, {4, 0}}, valuesOf(original));

        original.setCell(1, 1, new Cell(16));
        assertTrue(copy.getCell(1, 1).isEmpty());
    }

    @Test
    @DisplayName("the copy constructor rejects a null board")
    void copyConstructorRejectsNull() {
        assertThrows(NullPointerException.class, () -> new Board(null));
    }

    // inspecting the board and checking game status

    @Test
    @DisplayName("a board with empty cells reports their positions and is still playable")
    void boardWithEmptyCellsReportsPositionsAndIsPlayable() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {4, 0}
        });

        Set<Board.Position> emptyPositions = board.getEmptyPositions();

        assertEquals(2, emptyPositions.size());
        assertTrue(emptyPositions.contains(new Board.Position(0, 1)));
        assertTrue(emptyPositions.contains(new Board.Position(1, 1)));
        assertTrue(board.hasEmptyCells());
        assertFalse(board.isFull());
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("a full board with no adjacent equal tiles is a losing board")
    void fullBoardWithoutMergesIsLosing() {
        Board board = Board.of(new int[][]{
                {2, 4},
                {4, 2}
        });

        assertTrue(board.getEmptyPositions().isEmpty());
        assertFalse(board.hasEmptyCells());
        assertTrue(board.isFull());
        assertTrue(board.isLosingBoard());
    }

    @Test
    @DisplayName("a full board with a horizontal merge is still playable")
    void fullBoardWithHorizontalMergeIsPlayable() {
        Board board = Board.of(new int[][]{
                {2, 2},
                {4, 8}
        });

        assertTrue(board.isFull());
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("a full board with a vertical merge is still playable")
    void fullBoardWithVerticalMergeIsPlayable() {
        Board board = Board.of(new int[][]{
                {2, 8},
                {4, 8}
        });

        assertTrue(board.isFull());
        assertFalse(board.isLosingBoard());
    }

    @Test
    @DisplayName("an entirely empty board has a maximum tile value of zero")
    void emptyBoardHasZeroMaximum() {
        Board board = Board.of(new int[][]{
                {0, 0},
                {0, 0}
        });

        assertEquals(0, board.getMaxValue());
        assertFalse(board.isWinningBoard());
    }

    @Test
    @DisplayName("the board wins at 2048 and remains winning above that value")
    void winningDependsOnTheLargestTile() {
        Board board = Board.of(new int[][]{
                {2, 0},
                {4, 1024}
        });

        assertEquals(1024, board.getMaxValue());
        assertFalse(board.isWinningBoard());

        board.setCell(1, 1, new Cell(2048));
        assertEquals(2048, board.getMaxValue());
        assertTrue(board.isWinningBoard());

        board.setCell(1, 1, new Cell(4096));
        assertEquals(4096, board.getMaxValue());
        assertTrue(board.isWinningBoard());
    }

    @Test
    @DisplayName("a one-by-one board is losing only when its single cell is occupied")
    void oneByOneBoardIsLosingOnlyWhenOccupied() {
        // this test checks the losing condition for a one-by-one board
        // the winning tile threshold is tested above
        Board board = Board.of(new int[][]{{0}});

        Set<Board.Position> emptyPositions = board.getEmptyPositions();
        assertEquals(1, emptyPositions.size());
        assertTrue(emptyPositions.contains(new Board.Position(0, 0)));
        assertTrue(board.hasEmptyCells());
        assertFalse(board.isFull());
        assertFalse(board.isLosingBoard());

        board.setCell(0, 0, new Cell(2));

        assertTrue(board.getEmptyPositions().isEmpty());
        assertFalse(board.hasEmptyCells());
        assertTrue(board.isFull());
        assertTrue(board.isLosingBoard());
    }

    // moving and merging tiles

    // the expected row and column identify where the single tile should land
    private static void assertSingleTileSlides(
            Board.Direction direction, int expectedRow, int expectedCol) {
        Board board = Board.of(new int[][]{
                {0, 0, 0},
                {0, 2, 0},
                {0, 0, 0}
        });
        int[][] expected = new int[3][3];
        expected[expectedRow][expectedCol] = 2;

        boolean changed = board.move(direction);

        assertArrayEquals(expected, valuesOf(board));
        assertEquals(0, board.getScore());
        assertTrue(changed);
    }

    @Test
    @DisplayName("move LEFT slides a single tile left and reports the change")
    void moveLeftDirectionSlidesASingleTile() {
        assertSingleTileSlides(Board.Direction.LEFT, 1, 0);
    }

    @Test
    @DisplayName("move RIGHT slides a single tile right and reports the change")
    void moveRightDirectionSlidesASingleTile() {
        assertSingleTileSlides(Board.Direction.RIGHT, 1, 2);
    }

    @Test
    @DisplayName("move UP slides a single tile up and reports the change")
    void moveUpDirectionSlidesASingleTile() {
        assertSingleTileSlides(Board.Direction.UP, 0, 1);
    }

    @Test
    @DisplayName("move DOWN slides a single tile down and reports the change")
    void moveDownDirectionSlidesASingleTile() {
        assertSingleTileSlides(Board.Direction.DOWN, 2, 1);
    }

    @Test
    @DisplayName("a left move returns false when no tile can move or merge")
    void moveLeftReturnsFalseWhenNothingChanges() {
        int[][] values = {{2, 4}, {8, 16}};
        Board board = Board.of(values);

        boolean changed = board.moveLeft();

        assertFalse(changed);
        assertArrayEquals(values, valuesOf(board));
        assertEquals(0, board.getScore());
    }

    @Test
    @DisplayName("left moves merge across an empty cell and accumulate the score across turns")
    void moveLeftMergesAcrossAGapAndAccumulatesScore() {
        Board board = Board.of(new int[][]{
                {2, 0, 2, 4},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        });

        boolean firstMoveChanged = board.moveLeft();

        assertArrayEquals(new int[][]{
                {4, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, valuesOf(board));
        assertEquals(4, board.getScore());
        assertTrue(firstMoveChanged);

        boolean secondMoveChanged = board.moveLeft();

        assertArrayEquals(new int[][]{
                {8, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, valuesOf(board));
        assertEquals(12, board.getScore());
        assertTrue(secondMoveChanged);
    }

    @Test
    @DisplayName("a right move merges the pair closest to the right edge and scores the new tile")
    void moveRightMergesClosestPairAndScoresTheNewTile() {
        Board board = Board.of(new int[][]{
                {2, 2, 2},
                {0, 0, 0},
                {0, 0, 0}
        });

        boolean changed = board.moveRight();

        assertArrayEquals(new int[][]{
                {0, 2, 4},
                {0, 0, 0},
                {0, 0, 0}
        }, valuesOf(board));
        assertEquals(4, board.getScore());
        assertTrue(changed);
    }

    @Test
    @DisplayName("an upward move does not merge a newly created tile again")
    void moveUpMergesEachTileAtMostOnce() {
        Board board = Board.of(new int[][]{
                {2, 0, 0},
                {2, 0, 0},
                {4, 0, 0}
        });

        boolean changed = board.moveUp();

        assertArrayEquals(new int[][]{
                {4, 0, 0},
                {4, 0, 0},
                {0, 0, 0}
        }, valuesOf(board));
        assertEquals(4, board.getScore());
        assertTrue(changed);
    }

    @Test
    @DisplayName("a downward slide closes gaps and preserves vertical tile order")
    void moveDownClosesGapsAndPreservesOrder() {
        Board board = Board.of(new int[][]{
                {2, 0, 0},
                {0, 0, 0},
                {4, 0, 0}
        });

        boolean changed = board.moveDown();

        assertArrayEquals(new int[][]{
                {0, 0, 0},
                {2, 0, 0},
                {4, 0, 0}
        }, valuesOf(board));
        assertEquals(0, board.getScore());
        assertTrue(changed);
    }

    @Test
    @DisplayName("move rejects a null direction")
    void moveRejectsNullDirection() {
        Board board = Board.of(new int[][]{{2}});
        assertThrows(NullPointerException.class, () -> board.move(null));
    }

    // adding random tiles

    @Test
    @DisplayName("adding a tile fills the only empty position and preserves the other cells and score")
    void addRandomTileFillsTheOnlyEmptyPosition() {
        Board board = Board.of(new int[][]{
                {2, 2},
                {8, 4}
        }, new Random(42));
        board.moveLeft();

        assertEquals(4, board.getScore());
        assertTrue(board.addRandomTile());

        int newValue = board.getCell(0, 1).getValue();
        assertTrue(newValue == 2 || newValue == 4);
        assertArrayEquals(new int[][]{
                {4, newValue},
                {8, 4}
        }, valuesOf(board));
        assertEquals(4, board.getScore());
    }

    @Test
    @DisplayName("adding a tile to a full board returns false and leaves it unchanged")
    void addRandomTileLeavesAFullBoardUnchanged() {
        int[][] values = {{2, 4}, {8, 16}};
        Board board = Board.of(values, new Random(42));

        assertFalse(board.addRandomTile());

        assertArrayEquals(values, valuesOf(board));
        assertEquals(0, board.getScore());
    }

    @Test
    @DisplayName("random tiles use both empty positions about equally and are usually 2")
    void addRandomTileProducesExpectedFrequencies() {
        Random random = new Random(42);
        int upperPositionCount = 0;
        int fourCount = 0;

        for (int trial = 0; trial < 1000; trial++) {
            Board board = Board.of(new int[][]{
                    {0, 8},
                    {16, 0}
            }, random);

            assertTrue(board.addRandomTile());

            int upperValue = board.getCell(0, 0).getValue();
            int lowerValue = board.getCell(1, 1).getValue();

            if (upperValue != 0) {
                assertTrue(upperValue == 2 || upperValue == 4);
                assertEquals(0, lowerValue);
                upperPositionCount++;
            } else {
                assertTrue(lowerValue == 2 || lowerValue == 4);
            }

            if (upperValue == 4 || lowerValue == 4) {
                fourCount++;
            }
        }

        assertTrue(upperPositionCount >= 400 && upperPositionCount <= 600,
                "times the upper empty position was chosen: " + upperPositionCount);
        assertTrue(fourCount >= 60 && fourCount <= 140,
                "number of generated 4 tiles: " + fourCount);
    }

    // checking board equality, hash codes and text output

    @Test
    @DisplayName("boards with equal contents and scores are equal and have equal hash codes")
    void equalBoardsHaveEqualHashCodes() {
        int[][] values = {{2, 0}, {0, 4}};
        Board first = Board.of(values, new Random(42));
        Board second = Board.of(values, new Random(99));

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    @DisplayName("boards with different contents or scores are unequal")
    void boardsWithDifferentContentsOrScoresAreUnequal() {
        Board scored = Board.of(new int[][]{{2, 2}, {0, 0}});
        scored.moveLeft();

        Board sameCellsWithoutScore = Board.of(new int[][]{{4, 0}, {0, 0}});
        Board differentCells = Board.of(new int[][]{{8, 0}, {0, 0}});

        assertFalse(scored.equals(sameCellsWithoutScore));
        assertFalse(sameCellsWithoutScore.equals(differentCells));
    }

    @Test
    @DisplayName("the text representation starts with the score and draws the tiles")
    void toStringShowsScoreAndGrid() {
        Board board = Board.of(new int[][]{{2, 2}, {8, 16}});
        board.moveLeft();

        String description = board.toString();

        assertTrue(description.startsWith("Score: 4\n"));
        assertTrue(description.contains("+"));
        assertTrue(description.contains("|"));
        assertTrue(description.contains("8"));
        assertTrue(description.contains("16"));
    }

    // added test for phase 3
    @Test
    @DisplayName("toString converts the coordinates properly")
    void toStringGivesCorrectCoord() {
        assertEquals("(0, 1)", new Board.Position(0,1).toString());
    }

    // tests both the behavior of moveDown and isLosingBoard not covered previously
    @Test
    @DisplayName("a downward move merges two top-down adjacent cells of same values to the bottom")
    void isLosingBoardReturnsFalseForSuccessfulDownwardMove(){
        Board board = Board.of(new int[][]{
            {2, 4, 8},
            {2, 16, 32},
            {2, 32, 16},
        }); 
        assertTrue(board.isFull());
        assertFalse(board.isLosingBoard());

        boolean changed = board.moveDown();

        assertArrayEquals(new int[][]{
            {0, 4, 8},
            {2, 16, 32},
            {4, 32, 16},
        }, valuesOf(board));
        assertTrue(changed);
        assertEquals(4, board.getScore());
    }

    // added in phase 5
    @Test
    @DisplayName("a board equals itself but not null or an object of another type")
    void boardEqualsItselfButRejectsNullAndOtherTypes() {
        Board board = Board.of(new int[][]{{2}});

        assertTrue(board.equals(board));
        assertFalse(board.equals(null));
        assertFalse(board.equals(new Object()));
    }

    @Test
    @DisplayName("all directions return false and preserve a board with no available moves")
    void allDirectionsReturnFalseWhenNoMoveIsPossible() {
        int[][] values = {
                {2, 4},
                {4, 2}
        };  // this board is a losing board, no move available
        Board board = Board.of(values);

        assertFalse(board.move(Board.Direction.LEFT));
        assertFalse(board.move(Board.Direction.RIGHT));
        assertFalse(board.move(Board.Direction.UP));
        assertFalse(board.move(Board.Direction.DOWN));

        assertArrayEquals(values, valuesOf(board));
        assertEquals(0, board.getScore());
    }

    @Test
    @DisplayName("out-of-bounds positions trigger the explicit position validation")
    void invalidPositionsTriggerExplicitValidation() {
        Board board = Board.of(new int[][]{
            {2, 4},
            {8, 16}
        });

        // distinguish explicit validation from implicit array bounds checking
        assertThrowsExactly(IndexOutOfBoundsException.class,
            () -> board.getCell(2, 0));
        assertThrowsExactly(IndexOutOfBoundsException.class,
            () -> board.setCell(0, 2, new Cell(2)));
    }

    @Test
    @DisplayName("identical random seeds produce identical tile placements and values")
    void identicalSeedsProduceIdenticalRandomTiles() {
        int[][] values = {
                {0, 2, 0},
                {4, 0, 8},
                {0, 0, 0}
        };

        Board first = Board.of(values, new Random(42));
        Board second = Board.of(values, new Random(42));

        for (int i = 0; i < 6; i++) {
            assertTrue(first.addRandomTile());
            assertTrue(second.addRandomTile());

            assertArrayEquals(valuesOf(first), valuesOf(second));
        }
    }

    // lab2
    // phase 2: test repOK
    @Test
    @DisplayName("repOK accepts a board created by the default constructor")
    void repOKAcceptsDefaultBoard() {
        assertTrue(new Board().repOK());
    }

    @Test
    @DisplayName("repOK accepts a board with a specified size")
    void repOKAcceptsBoardWithSize() {
        assertTrue(new Board(3).repOK());
    }

    @Test
    @DisplayName("repOK accepts a board created with a seed")
    void repOKAcceptsSeededBoard() {
        assertTrue(new Board(4, 67L).repOK());
    }

    @Test
    @DisplayName("repOK accepts a board created with a random generator")
    void repOKAcceptsBoardWithRandom() {
        assertTrue(new Board(4, new Random(78L)).repOK());
    }

    @Test
    @DisplayName("repOK accepts a copy of a non-empty board")
    void repOKAcceptsCopiedBoard() {
        Board original = Board.of(new int[][]{
                {2, 0},
                {4, 8}
        });
        assertTrue(original.repOK());

        Board copy = new Board(original);
        assertTrue(copy.repOK());
    }

    @Test
    @DisplayName("repOK accepts a board created from a mix of tiles and empty cells")
    void repOKAcceptsBoardOfValues() {
        Board board = Board.of(new int[][]{
                {2, 0, 4},
                {0, 8, 0},
                {16, 0, 32}
        });
        assertTrue(board.repOK());
    }

    @Test
    @DisplayName("repOK accepts a full board created from values and a random generator")
    void repOKAcceptsBoardOfValuesWithRandom() {
        Board board = Board.of(new int[][]{
                {2, 4},
                {8, 16}
        }, new Random(91L));
        assertTrue(board.repOK());
    }

    @Test
    @DisplayName("repOK accepts an empty board")
    void repOKAcceptsEmptyBoard() {
        Board board = Board.of(new int[][]{
                {0, 0},
                {0, 0}
        });
        assertTrue(board.repOK());
    }

    @Test
    @DisplayName("repOK accepts a one-by-one board")
    void repOKAcceptsSingleCellBoard() {
        assertTrue(Board.of(new int[][]{{2}}).repOK());
    }

    @Test
    @DisplayName("repOK accepts a board with a positive score after a merge")
    void repOKAcceptsBoardAfterMerge() {
        Board board = Board.of(new int[][]{
                {2, 2},
                {0, 0}
        });
        assertTrue(board.moveLeft());
        assertEquals(4, board.getScore());
        assertTrue(board.repOK());
    }
}
