package cn.edu.gtiit.game2048;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Sample tests for {@link Cell}. Extend this class with your own tests (Phase 2).
 */
@DisplayName("Cell")
class CellTest {

    @Test
    @DisplayName("a cell with value 0 is empty and equals Cell.EMPTY")
    void cellWithValueZeroIsEmpty() {
        Cell cell = new Cell(0);
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getValue());
        assertEquals(Cell.EMPTY, cell);
    }

    @Test
    @DisplayName("a cell with value 2 is not empty")
    void cellWithValueTwoIsNotEmpty() {
        Cell cell = new Cell(2);
        assertFalse(cell.isEmpty());
        assertEquals(2, cell.getValue());
    }

    // added tests
    @ParameterizedTest(name = "cell accepts tile value {0}")
    @ValueSource(ints = {4, 1073741824})    // 1073741824 = 2^30, the biggest power of 2 within Integer.MAX_VALUE
    void constructorAcceptsValidTileValue(int value) {
        assertEquals(value, new Cell(value).getValue());
    }

    @ParameterizedTest(name = "cell rejects invalid cell value {0}")
    @ValueSource(ints = {-2, 1, 3, 6})
    void constructorRejectsInvalidCellValue(int value) {
        assertThrows(IllegalArgumentException.class, () -> new Cell(value));
    }

    @Test
    @DisplayName("canMergeWith throws NullPointerException for null")
    void canMergeWithRejectsNull() {
        assertThrows(NullPointerException.class, () -> new Cell(2).canMergeWith(null));
    }

    @ParameterizedTest(name = "{0} cannot merge with {1}")
    @CsvSource({"0, 0", "0, 2", "2, 0", "2, 4"})
    void canMergeWithReturnsFalseForIncompatibleCells(int firstValue, int secondValue) {
        assertFalse(new Cell(firstValue).canMergeWith(new Cell(secondValue)));
    }

    @Test
    void canMergeWithReturnsTrueForEqualNonEmptyCells() {
        assertTrue(new Cell(2).canMergeWith(new Cell(2)));
    }

    @Test
    @DisplayName("mergeWith does not modify original cells; new cell contains the doubled value")
    void mergeWithDoublesTheValueWithoutChangingEitherCell() {
        Cell first = new Cell(2);
        Cell second = new Cell(2);

        Cell merged = first.mergeWith(second);

        assertEquals(4, merged.getValue());
        assertEquals(2, first.getValue());
        assertEquals(2, second.getValue());
    }

    @Test
    void mergeWithRejectsNull() {
        assertThrows(NullPointerException.class, () -> new Cell(2).mergeWith(null));
    }

    @ParameterizedTest(name = "merging {0} with {1} throws")
    @CsvSource({"0, 0", "0, 2", "2, 0", "2, 4"})
    void mergeWithRejectsIncompatibleCells(int firstValue, int secondValue) {
        Cell first = new Cell(firstValue);
        Cell second = new Cell(secondValue);

        assertThrows(IllegalArgumentException.class, () -> first.mergeWith(second));
    }

    @Test 
    @DisplayName("merging succeeds AT the bound")
    void mergeWithProducesLargestValidTile() {
        Cell first = new Cell(536870912);
        Cell second = new Cell(536870912);

        Cell merged = first.mergeWith(second);

        assertEquals(1073741824, merged.getValue());
    }

    @Test
    @DisplayName("merging correctly rejects overflowed values")
    void mergeWithRejectsIntegerOverflow() {
        Cell first = new Cell(1073741824);
        Cell second = new Cell(1073741824);

        assertThrows(IllegalArgumentException.class, () -> first.mergeWith(second));
    }

    // also test the given standard methods
    @Test
    @DisplayName("equals() returns false for cells with different values")
    void equalsIdentifiesDifferentCells(){
        assertFalse(new Cell(2).equals(new Cell(4)));
    }

    @Test
    @DisplayName("generated hash code coincides for cells with identical values")
    void equalCellsHaveSameHashCodes() {
        assertEquals(new Cell(2).hashCode(), new Cell(2).hashCode());
    }

    @Test
    void toStringShowsADotForEmptyCellsAndTheNumberForTiles() {
        assertEquals(".", Cell.EMPTY.toString());
        assertEquals("2", new Cell(2).toString());
    }

    // added test for phase 3
    @Test
    @DisplayName("a cell is equal to itself, and is not equal to null or anohter cell with a different value")
    void equalIdentifiesCellsCorrectly(){
        Cell cell = new Cell(2);
        assertTrue(cell.equals(cell));
        assertFalse(cell.equals(null));
        assertFalse(cell.equals(new Object()));
    }

    // lab2
    // phase 2: test repOK
    @ParameterizedTest
    @ValueSource(ints = {0, 2, 4, 16, 2048, Cell.MAX_VALUE})
    @DisplayName("repOK accepts valid cell values")
    void repOKAcceptsValidCells(int value) {
        assertTrue(new Cell(value).repOK());
    }
}
