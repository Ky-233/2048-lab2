# Lab 2 report: Property-Based Testing and Random Test Generation

Team members: Siyuan Liao (999019805)

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | 1954 | 0 | 860 | None |
| `randoop-v2` | yes | 1820 | 99 | 785 | The copy constructor does not copy `maxValue`. `moveRight()` does not update `maxValue` after merging. `setCell()` does not maintain `emptyCount` correctly. |
| After the fixes (`final`) | yes | | | | |

Exceptions that Randoop recorded as expected in `randoop-v1`, and whether the specification really allows them:

| Exception | Method | Expected, according to the specification? |
|---|---|---|
| IndexOutOfBoundsException (45) | `Board.getCell` | Yes. The coordinates were outside the board. |
| IndexOutOfBoundsException (50) | `Board.setCell` | Yes. The coordinates were outside the board. |
| IllegalArgumentException (18) | `Board(int, long)` | Yes. The board size was zero or negative. |
| IllegalArgumentException (18) | `Cell(int)` | Yes. The values were neither zero nor powers of two greater than or equal to 2. |
| IllegalArgumentException (48) | `Cell.mergeWith` | Yes. At least one cell was empty. |
| NullPointerException (1) | `Board(Board)` | Yes. The board to copy was null. |
| NullPointerException (6) | `Cell.canMergeWith` | Yes. The other cell was null. |
| NullPointerException (2) | `Cell.mergeWith` | Yes. The other cell was null. |
| IllegalArgumentException (8) | `Board(int, long)` | No. A board of size 1 is valid. |
| IllegalArgumentException (1) | `Board.addRandomTile` | No. The method should fill the last empty position and return true. |
| ClassCastException (39) | `Board.equals` | No. Comparing a board with an object of another type should return false. |

## 2. Representation invariants

The invariant of `Board`, one clause per line, with the reason each clause must hold:

- `size > 0` because a board must have a positive number of rows and columns.
- `grid != null` and `grid.length == size` because the board must contain exactly `size` rows.
- Each row of `grid` is non-null and has length `size` because the board must be square.
- Each cell is non-null and satisfies `Cell.repOK()` because every position must contain either an empty cell or a valid tile.
- `random != null` because a random number generator is required to place new tiles.
- `score >= 0` and `score % 4 == 0` because the score starts at zero and each merge adds a multiple of 4.
- `emptyCount` equals the actual number of empty cells in `grid` because `hasEmptyCells()` and `isFull()` rely on this cached value.
- `maxValue` equals the largest tile value in `grid`, or 0 if the board is empty, because `getMaxValue()` and `isWinningBoard()` rely on this cached value.

## 3. Generators

What the generators produce, measured on 1,000 values (add the categories you counted):

| Generator | Version | Sizes | Full grids | Grids with two equal neighbours | Largest tile seen | ... |
|---|---|---|---|---|---|---|
| `GridGenerator` | sample | | | | | |
| `GridGenerator` | yours | | | | | |
| `CellGenerator` | sample | n/a | n/a | n/a | | |
| `CellGenerator` | yours | n/a | n/a | n/a | | |

## 4. Properties

| Class | Property | Kind (invariant, postcondition, metamorphic, consistency, sequences, ...) | Bugs it revealed |
|---|---|---|---|
| | | | |

## 5. Bugs found

| Issue | Summary | Class and method | Found by (Randoop, property, unit test) | Regression test |
|---|---|---|---|---|
| #1 | | | | |

## 6. Which technique found which bug

Mark each cell with "yes", "no", or "only after ..." (for instance, "only after improving the generator").

| Bug (issue) | Your Lab 1 tests | Randoop without repOK | Randoop with repOK | Your properties |
|---|---|---|---|---|
| #1 | | | | |

## 7. Regression (Phase 5)

How many of the regression tests generated in `randoop-v2` failed on your fixed code? Group the failures by
cause, and say for each group whether it is a regression or a frozen bug.

| Cause | Failing tests | Regression or frozen bug? |
|---|---|---|
| | | |

## 8. Reflection

Answer briefly.

1. Which bugs did Randoop find without `repOK()`? Which ones only with it? Why could the others escape it?
2. Which bugs did only your properties find? What did the property, or the generator, need for that?
3. Did a generator change make a property fail that had passed before? What did your measurements show?
4. Did one of your properties turn out to be wrong? How did you notice?
5. Which technique would you use first on similar code, and why?
