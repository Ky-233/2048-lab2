# Lab 2 report: Property-Based Testing and Random Test Generation

Team members:

## 1. Randoop runs

| Run (tag) | repOK written? | Sequences | Error tests | Regression tests | Distinct problems revealed by the error tests |
|---|---|---|---|---|---|
| `randoop-v1` | no | | | | |
| `randoop-v2` | yes | | | | |
| After the fixes (`final`) | yes | | | | |

Exceptions that Randoop recorded as expected in `randoop-v1`, and whether the specification really allows them:

| Exception | Method | Expected, according to the specification? |
|---|---|---|
| | | |

## 2. Representation invariants

The invariant of `Board`, one clause per line, with the reason each clause must hold:

-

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
