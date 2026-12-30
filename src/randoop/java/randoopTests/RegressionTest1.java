package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) (short) -1);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) 'a', (long) 10);
        boolean boolean3 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, 1L);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 0);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int9 = board8.getScore();
        boolean boolean10 = board8.moveUp();
        boolean boolean11 = board8.addRandomTile();
        int int12 = board8.getSize();
        boolean boolean13 = board8.moveDown();
        boolean boolean14 = board8.moveLeft();
        boolean boolean15 = board8.isFull();
        boolean boolean16 = board8.moveLeft();
        boolean boolean17 = board5.equals((java.lang.Object) board8);
        boolean boolean18 = board2.equals((java.lang.Object) board8);
        boolean boolean19 = board8.moveUp();
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell1.canMergeWith(cell23);
        int int31 = cell1.getValue();
        boolean boolean32 = cell1.isEmpty();
        boolean boolean33 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        int int9 = board2.getMaxValue();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.moveLeft();
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.moveLeft();
        boolean boolean13 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        java.lang.Class<?> wildcardClass4 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(2, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        java.lang.String str9 = board2.toString();
        int int10 = board2.getScore();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean14 = board13.addRandomTile();
        int int15 = board13.getSize();
        int int16 = board13.getSize();
        int int17 = board13.getScore();
        boolean boolean18 = board13.isLosingBoard();
        boolean boolean19 = board2.equals((java.lang.Object) board13);
        boolean boolean20 = board13.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str9, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 35 + "'", int15 == 35);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 35 + "'", int16 == 35);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell14);
        int int21 = cell14.getValue();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell27.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell36.canMergeWith(cell38);
        boolean boolean42 = cell31.canMergeWith(cell36);
        boolean boolean43 = cell23.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell45.canMergeWith(cell48);
        boolean boolean52 = cell23.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Board.Position position55 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean57 = position55.equals((java.lang.Object) (-1.0d));
        int int58 = position55.col();
        cn.edu.gtiit.game2048.Board.Direction direction59 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean60 = position55.equals((java.lang.Object) direction59);
        boolean boolean62 = position55.equals((java.lang.Object) 0);
        int int63 = position55.row();
        boolean boolean64 = cell45.equals((java.lang.Object) position55);
        java.lang.String str65 = cell45.toString();
        boolean boolean66 = cell45.isEmpty();
        boolean boolean67 = cell14.equals((java.lang.Object) boolean66);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 10 + "'", int58 == 10);
        org.junit.Assert.assertTrue("'" + direction59 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction59.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 35 + "'", int63 == 35);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        boolean boolean11 = board2.isLosingBoard();
        int int12 = board2.getScore();
        boolean boolean13 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        java.lang.String str10 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     2|      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     2|      |\n+------+------+\n|     4|     2|\n+------+------+\n");
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        boolean boolean6 = position2.equals((java.lang.Object) (-1L));
        java.lang.String str7 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        int int10 = board2.getMaxValue();
        java.lang.String str11 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str11, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (-1L));
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int6 = board5.getScore();
        int int7 = board5.getScore();
        boolean boolean8 = board5.moveLeft();
        int int9 = board5.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) int9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) 100);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        int int22 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell28.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        boolean boolean43 = cell32.canMergeWith(cell37);
        boolean boolean44 = cell24.canMergeWith(cell37);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell45 = cell1.mergeWith(cell37);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        int int11 = board9.getSize();
        boolean boolean12 = board9.isWinningBoard();
        boolean boolean13 = board9.moveDown();
        boolean boolean14 = board9.moveLeft();
        boolean boolean15 = board9.isWinningBoard();
        boolean boolean16 = board2.equals((java.lang.Object) board9);
        boolean boolean17 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        boolean boolean26 = cell15.canMergeWith(cell20);
        boolean boolean28 = cell15.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell30.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        boolean boolean43 = cell30.canMergeWith(cell37);
        boolean boolean44 = cell15.equals((java.lang.Object) cell37);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell46.canMergeWith(cell50);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell55.canMergeWith(cell57);
        boolean boolean61 = cell50.canMergeWith(cell55);
        boolean boolean63 = cell50.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell67 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean69 = cell67.equals((java.lang.Object) (-1L));
        boolean boolean70 = cell65.canMergeWith(cell67);
        cn.edu.gtiit.game2048.Cell cell72 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell74 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean76 = cell74.equals((java.lang.Object) (-1L));
        boolean boolean77 = cell72.canMergeWith(cell74);
        boolean boolean78 = cell65.canMergeWith(cell72);
        boolean boolean79 = cell50.equals((java.lang.Object) cell72);
        boolean boolean80 = cell15.canMergeWith(cell50);
        int int81 = cell15.getValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean82 = board2.equals((java.lang.Object) cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + int81 + "' != '" + 0 + "'", int81 == 0);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int11 = position10.col();
        int int12 = position10.col();
        boolean boolean13 = cell1.equals((java.lang.Object) position10);
        java.lang.String str14 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        int int8 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int7 = board6.getScore();
        int int8 = board6.getSize();
        boolean boolean9 = board6.isFull();
        boolean boolean10 = board2.equals((java.lang.Object) board6);
        boolean boolean11 = board6.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int7 = board6.getScore();
        int int8 = board6.getSize();
        boolean boolean9 = board6.isFull();
        boolean boolean10 = board2.equals((java.lang.Object) board6);
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (-1L));
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        int int15 = position2.col();
        int int16 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 1 + "'", int15 == 1);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.col();
        int int7 = position2.col();
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        java.lang.String str7 = board2.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell9.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell18.canMergeWith(cell20);
        boolean boolean24 = cell13.canMergeWith(cell18);
        java.lang.String str25 = cell18.toString();
        boolean boolean26 = cell18.isEmpty();
        java.lang.String str27 = cell18.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean28 = board2.equals((java.lang.Object) str27);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) '4');
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = cell1.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell33.canMergeWith(cell36);
        boolean boolean40 = cell11.canMergeWith(cell33);
        boolean boolean41 = cell4.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell43.canMergeWith(cell46);
        boolean boolean50 = cell11.canMergeWith(cell43);
        java.lang.Class<?> wildcardClass51 = cell11.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertNotNull(wildcardClass51);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isWinningBoard();
        java.lang.String str6 = board2.toString();
        java.lang.String str7 = board2.toString();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        boolean boolean12 = board10.moveUp();
        int int13 = board10.getScore();
        boolean boolean14 = board10.moveDown();
        int int15 = board10.getSize();
        boolean boolean16 = board10.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board2.equals((java.lang.Object) boolean16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 35 + "'", int15 == 35);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', 0L);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        java.lang.Class<?> wildcardClass6 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) '#');
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(-1, 35)" + "'", str5, "(-1, 35)");
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 'a');
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) -1, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 2048) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        boolean boolean32 = cell4.equals((java.lang.Object) boolean31);
        int int33 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        int int38 = cell35.getValue();
        boolean boolean39 = cell35.isEmpty();
        boolean boolean40 = cell4.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Board.Direction direction44 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean45 = cell42.equals((java.lang.Object) direction44);
        java.lang.String str46 = cell42.toString();
        java.lang.String str47 = cell42.toString();
        int int48 = cell42.getValue();
        boolean boolean49 = cell35.canMergeWith(cell42);
        boolean boolean50 = cell42.isEmpty();
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        int int55 = cell52.getValue();
        boolean boolean56 = cell52.isEmpty();
        int int57 = cell52.getValue();
        java.lang.String str58 = cell52.toString();
        boolean boolean59 = cell52.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell60 = cell42.mergeWith(cell52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + direction44 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction44.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int11 = position10.col();
        int int12 = position10.col();
        boolean boolean13 = cell1.equals((java.lang.Object) position10);
        int int14 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        java.lang.String str5 = cell1.toString();
        int int6 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Board.Direction direction15 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean16 = cell11.equals((java.lang.Object) direction15);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell31.canMergeWith(cell33);
        boolean boolean37 = cell26.canMergeWith(cell31);
        boolean boolean38 = cell18.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str41 = cell40.toString();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell40.canMergeWith(cell43);
        boolean boolean47 = cell18.canMergeWith(cell40);
        boolean boolean48 = cell11.canMergeWith(cell18);
        boolean boolean49 = cell1.canMergeWith(cell11);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + direction15 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction15.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        int int12 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) '#');
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean6 = position2.equals((java.lang.Object) 1073741824);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        int int2 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        boolean boolean11 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell17.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell26.canMergeWith(cell28);
        boolean boolean32 = cell21.canMergeWith(cell26);
        boolean boolean33 = cell13.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell35.canMergeWith(cell38);
        boolean boolean42 = cell13.canMergeWith(cell35);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean43 = board2.equals((java.lang.Object) cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell8.canMergeWith(cell10);
        boolean boolean14 = cell1.canMergeWith(cell8);
        java.lang.String str15 = cell8.toString();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        int int14 = cell11.getValue();
        boolean boolean15 = cell11.isEmpty();
        int int16 = cell11.getValue();
        java.lang.String str17 = cell11.toString();
        cn.edu.gtiit.game2048.Board.Position position20 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int21 = position20.col();
        int int22 = position20.col();
        boolean boolean23 = cell11.equals((java.lang.Object) position20);
        boolean boolean24 = cell11.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell25 = cell4.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str6 = position5.toString();
        int int7 = position5.row();
        boolean boolean8 = position2.equals((java.lang.Object) position5);
        java.lang.String str9 = position5.toString();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 10)" + "'", str9, "(35, 10)");
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveLeft();
        boolean boolean12 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell20.canMergeWith(cell23);
        java.lang.String str27 = cell23.toString();
        boolean boolean28 = cell23.isEmpty();
        boolean boolean29 = cell16.equals((java.lang.Object) cell23);
        boolean boolean30 = cell16.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 1, (int) (short) 100, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell8.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell17.canMergeWith(cell19);
        boolean boolean23 = cell12.canMergeWith(cell17);
        boolean boolean25 = cell12.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Board.Position position28 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean30 = position28.equals((java.lang.Object) (-1.0d));
        boolean boolean31 = cell12.equals((java.lang.Object) boolean30);
        boolean boolean32 = cell1.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Board.Position position35 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int36 = position35.col();
        boolean boolean37 = cell1.equals((java.lang.Object) position35);
        int int38 = position35.row();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 1 + "'", int36 == 1);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 10);
        int int10 = position9.row();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        int int15 = cell12.getValue();
        boolean boolean16 = cell12.isEmpty();
        int int17 = cell12.getValue();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell28.canMergeWith(cell30);
        boolean boolean34 = cell23.canMergeWith(cell28);
        boolean boolean36 = cell23.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Board.Position position39 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean41 = position39.equals((java.lang.Object) (-1.0d));
        boolean boolean42 = cell23.equals((java.lang.Object) boolean41);
        boolean boolean43 = cell12.canMergeWith(cell23);
        boolean boolean44 = position9.equals((java.lang.Object) cell23);
        boolean boolean45 = cell3.equals((java.lang.Object) boolean44);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell8.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell17.canMergeWith(cell19);
        boolean boolean23 = cell12.canMergeWith(cell17);
        boolean boolean25 = cell12.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Board.Position position28 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean30 = position28.equals((java.lang.Object) (-1.0d));
        boolean boolean31 = cell12.equals((java.lang.Object) boolean30);
        boolean boolean32 = cell1.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell38.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell47.canMergeWith(cell49);
        boolean boolean53 = cell42.canMergeWith(cell47);
        boolean boolean54 = cell34.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str57 = cell56.toString();
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        boolean boolean62 = cell56.canMergeWith(cell59);
        boolean boolean63 = cell34.canMergeWith(cell56);
        int int64 = cell34.getValue();
        boolean boolean65 = cell12.equals((java.lang.Object) int64);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int11 = position10.col();
        int int12 = position10.col();
        boolean boolean13 = cell1.equals((java.lang.Object) position10);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell15.canMergeWith(cell18);
        boolean boolean22 = cell1.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell24.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell33.canMergeWith(cell35);
        boolean boolean39 = cell28.canMergeWith(cell33);
        boolean boolean41 = cell28.equals((java.lang.Object) 1.0f);
        int int42 = cell28.getValue();
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell44.canMergeWith(cell48);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell53.canMergeWith(cell55);
        boolean boolean59 = cell48.canMergeWith(cell53);
        boolean boolean60 = cell28.equals((java.lang.Object) cell48);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell61 = cell1.mergeWith(cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) '#', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        java.lang.String str7 = position2.toString();
        int int8 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        int int6 = position2.col();
        int int7 = position2.row();
        int int8 = position2.col();
        java.lang.String str9 = position2.toString();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 10)" + "'", str9, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        int int6 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int10 = position9.col();
        java.lang.String str11 = position9.toString();
        int int12 = position9.col();
        java.lang.Object obj13 = null;
        boolean boolean14 = position9.equals(obj13);
        java.lang.Object obj15 = null;
        boolean boolean16 = position9.equals(obj15);
        boolean boolean17 = position2.equals(obj15);
        int int18 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 0)" + "'", str3, "(-1, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(-1, 0)" + "'", str5, "(-1, 0)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + (-1) + "'", int18 == (-1));
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 100L);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        boolean boolean10 = board2.moveLeft();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (short) 0, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 97) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        boolean boolean32 = cell4.equals((java.lang.Object) boolean31);
        int int33 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        int int38 = cell35.getValue();
        boolean boolean39 = cell35.isEmpty();
        boolean boolean40 = cell4.canMergeWith(cell35);
        java.lang.String str41 = cell35.toString();
        java.lang.String str42 = cell35.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) (short) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int6 = board5.getScore();
        int int7 = board5.getScore();
        int int8 = board5.getScore();
        boolean boolean9 = board5.moveDown();
        int int10 = board5.getSize();
        int int11 = board5.getScore();
        boolean boolean12 = board5.moveUp();
        boolean boolean13 = board5.moveUp();
        boolean boolean14 = board5.addRandomTile();
        boolean boolean15 = board2.equals((java.lang.Object) board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean13 = board12.addRandomTile();
        int int14 = board12.getSize();
        boolean boolean15 = board12.isWinningBoard();
        boolean boolean16 = board12.moveDown();
        boolean boolean17 = board12.moveLeft();
        boolean boolean18 = board12.isWinningBoard();
        boolean boolean19 = board12.moveUp();
        boolean boolean20 = board12.addRandomTile();
        boolean boolean21 = board12.isFull();
        boolean boolean22 = board12.moveLeft();
        boolean boolean23 = board2.equals((java.lang.Object) board12);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell31.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell40.canMergeWith(cell42);
        boolean boolean46 = cell35.canMergeWith(cell40);
        boolean boolean47 = cell27.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str50 = cell49.toString();
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell49.canMergeWith(cell52);
        boolean boolean56 = cell27.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Board.Position position59 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean61 = position59.equals((java.lang.Object) (-1.0d));
        int int62 = position59.col();
        cn.edu.gtiit.game2048.Board.Direction direction63 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean64 = position59.equals((java.lang.Object) direction63);
        boolean boolean66 = position59.equals((java.lang.Object) 0);
        int int67 = position59.row();
        boolean boolean68 = cell49.equals((java.lang.Object) position59);
        cn.edu.gtiit.game2048.Cell cell70 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean72 = cell70.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell74 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str75 = cell74.toString();
        cn.edu.gtiit.game2048.Cell cell77 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean79 = cell77.equals((java.lang.Object) (-1L));
        boolean boolean80 = cell74.canMergeWith(cell77);
        java.lang.String str81 = cell77.toString();
        boolean boolean82 = cell77.isEmpty();
        boolean boolean83 = cell70.equals((java.lang.Object) cell77);
        boolean boolean84 = position59.equals((java.lang.Object) cell77);
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) (byte) 100, (int) (byte) 1, cell77);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 10 + "'", int62 == 10);
        org.junit.Assert.assertTrue("'" + direction63 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction63.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 35 + "'", int67 == 35);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "." + "'", str75, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveUp();
        boolean boolean14 = board10.isWinningBoard();
        boolean boolean15 = board10.moveDown();
        boolean boolean16 = board10.isLosingBoard();
        boolean boolean17 = board10.isWinningBoard();
        boolean boolean18 = board10.moveUp();
        boolean boolean19 = board10.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = board2.equals((java.lang.Object) boolean19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        java.lang.String str8 = board2.toString();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 32);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        boolean boolean17 = cell4.equals((java.lang.Object) cell11);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell28.canMergeWith(cell30);
        boolean boolean34 = cell23.canMergeWith(cell28);
        boolean boolean36 = cell23.equals((java.lang.Object) 1.0f);
        boolean boolean37 = cell11.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell43.canMergeWith(cell46);
        java.lang.String str50 = cell46.toString();
        boolean boolean51 = cell46.isEmpty();
        boolean boolean52 = cell39.equals((java.lang.Object) cell46);
        boolean boolean53 = cell11.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell55.canMergeWith(cell58);
        boolean boolean62 = cell11.canMergeWith(cell55);
        java.lang.String str63 = cell55.toString();
        boolean boolean64 = cell1.equals((java.lang.Object) cell55);
        int int65 = cell55.getValue();
        int int66 = cell55.getValue();
        int int67 = cell55.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        int int11 = board2.getMaxValue();
        int int12 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        boolean boolean16 = cell5.canMergeWith(cell10);
        boolean boolean18 = cell5.equals((java.lang.Object) 1.0f);
        int int19 = cell5.getValue();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell30.canMergeWith(cell32);
        boolean boolean36 = cell25.canMergeWith(cell30);
        boolean boolean37 = cell5.equals((java.lang.Object) cell25);
        int int38 = cell5.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        int int8 = board2.getMaxValue();
        java.lang.String str9 = board2.toString();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str9, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        boolean boolean17 = cell4.equals((java.lang.Object) cell11);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell28.canMergeWith(cell30);
        boolean boolean34 = cell23.canMergeWith(cell28);
        boolean boolean36 = cell23.equals((java.lang.Object) 1.0f);
        boolean boolean37 = cell11.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell43.canMergeWith(cell46);
        java.lang.String str50 = cell46.toString();
        boolean boolean51 = cell46.isEmpty();
        boolean boolean52 = cell39.equals((java.lang.Object) cell46);
        boolean boolean53 = cell11.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell55.canMergeWith(cell58);
        boolean boolean62 = cell11.canMergeWith(cell55);
        java.lang.String str63 = cell55.toString();
        boolean boolean64 = cell1.equals((java.lang.Object) cell55);
        int int65 = cell55.getValue();
        cn.edu.gtiit.game2048.Cell cell66 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean67 = cell55.canMergeWith(cell66);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        boolean boolean26 = cell15.canMergeWith(cell20);
        boolean boolean27 = cell7.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell29.canMergeWith(cell32);
        boolean boolean36 = cell7.canMergeWith(cell29);
        boolean boolean37 = cell1.canMergeWith(cell29);
        java.lang.String str38 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        int int9 = cell5.getValue();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        boolean boolean26 = cell15.canMergeWith(cell20);
        java.lang.String str27 = cell20.toString();
        boolean boolean28 = cell20.isEmpty();
        java.lang.String str29 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Board.Direction direction38 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean39 = cell34.equals((java.lang.Object) direction38);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell45.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        boolean boolean59 = cell54.canMergeWith(cell56);
        boolean boolean60 = cell49.canMergeWith(cell54);
        boolean boolean61 = cell41.canMergeWith(cell54);
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str64 = cell63.toString();
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell66.equals((java.lang.Object) (-1L));
        boolean boolean69 = cell63.canMergeWith(cell66);
        boolean boolean70 = cell41.canMergeWith(cell63);
        boolean boolean71 = cell34.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell73 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str74 = cell73.toString();
        cn.edu.gtiit.game2048.Cell cell76 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean78 = cell76.equals((java.lang.Object) (-1L));
        boolean boolean79 = cell73.canMergeWith(cell76);
        boolean boolean80 = cell41.canMergeWith(cell73);
        boolean boolean81 = cell20.canMergeWith(cell41);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell82 = cell5.mergeWith(cell41);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + direction38 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction38.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getScore();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        java.lang.String str7 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell23.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell32.canMergeWith(cell34);
        boolean boolean38 = cell27.canMergeWith(cell32);
        boolean boolean39 = cell19.canMergeWith(cell32);
        boolean boolean40 = cell12.equals((java.lang.Object) boolean39);
        int int41 = cell12.getValue();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        int int46 = cell43.getValue();
        boolean boolean47 = cell43.isEmpty();
        boolean boolean48 = cell12.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str51 = cell50.toString();
        cn.edu.gtiit.game2048.Board.Direction direction52 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean53 = cell50.equals((java.lang.Object) direction52);
        java.lang.String str54 = cell50.toString();
        java.lang.String str55 = cell50.toString();
        int int56 = cell50.getValue();
        boolean boolean57 = cell43.canMergeWith(cell50);
        boolean boolean58 = position2.equals((java.lang.Object) cell43);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + direction52 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction52.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell12.canMergeWith(cell15);
        java.lang.String str19 = cell15.toString();
        java.lang.String str20 = cell15.toString();
        int int21 = cell15.getValue();
        boolean boolean22 = cell15.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board2.equals((java.lang.Object) boolean22);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        boolean boolean16 = cell5.canMergeWith(cell10);
        boolean boolean18 = cell5.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell27.canMergeWith(cell29);
        boolean boolean33 = cell20.canMergeWith(cell27);
        boolean boolean34 = cell5.equals((java.lang.Object) cell27);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell36.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell45.canMergeWith(cell47);
        boolean boolean51 = cell40.canMergeWith(cell45);
        boolean boolean53 = cell40.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell55.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean66 = cell64.equals((java.lang.Object) (-1L));
        boolean boolean67 = cell62.canMergeWith(cell64);
        boolean boolean68 = cell55.canMergeWith(cell62);
        boolean boolean69 = cell40.equals((java.lang.Object) cell62);
        boolean boolean70 = cell5.canMergeWith(cell40);
        int int71 = cell5.getValue();
        boolean boolean72 = cell5.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + int71 + "' != '" + 0 + "'", int71 == 0);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell19.canMergeWith(cell22);
        java.lang.String str26 = cell22.toString();
        boolean boolean27 = cell22.isEmpty();
        boolean boolean28 = cell15.equals((java.lang.Object) cell22);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell30.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell39.canMergeWith(cell41);
        boolean boolean45 = cell34.canMergeWith(cell39);
        boolean boolean47 = cell34.equals((java.lang.Object) 1.0f);
        boolean boolean48 = cell22.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str55 = cell54.toString();
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell54.canMergeWith(cell57);
        java.lang.String str61 = cell57.toString();
        boolean boolean62 = cell57.isEmpty();
        boolean boolean63 = cell50.equals((java.lang.Object) cell57);
        boolean boolean64 = cell22.canMergeWith(cell50);
        boolean boolean65 = cell50.isEmpty();
        java.lang.String str66 = cell50.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2, 3, cell50);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 3) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.col();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str10 = position9.toString();
        int int11 = position9.row();
        boolean boolean12 = position2.equals((java.lang.Object) position9);
        java.lang.String str13 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(35, 10)" + "'", str13, "(35, 10)");
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 52);
        boolean boolean3 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getScore();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean12 = board11.addRandomTile();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.isWinningBoard();
        int int16 = board11.getMaxValue();
        boolean boolean17 = board11.hasEmptyCells();
        boolean boolean18 = board11.addRandomTile();
        boolean boolean19 = board11.moveLeft();
        boolean boolean20 = board11.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = board2.equals((java.lang.Object) boolean20);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test615");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        java.lang.String str9 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell15.canMergeWith(cell18);
        java.lang.String str22 = cell18.toString();
        boolean boolean23 = cell18.isEmpty();
        boolean boolean24 = cell11.equals((java.lang.Object) cell18);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell26.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        boolean boolean40 = cell35.canMergeWith(cell37);
        boolean boolean41 = cell30.canMergeWith(cell35);
        boolean boolean43 = cell30.equals((java.lang.Object) 1.0f);
        boolean boolean44 = cell18.canMergeWith(cell30);
        java.lang.String str45 = cell18.toString();
        boolean boolean46 = cell4.equals((java.lang.Object) str45);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        boolean boolean8 = cell3.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean13 = position11.equals((java.lang.Object) (-1.0d));
        int int14 = position11.row();
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int18 = position17.col();
        java.lang.String str19 = position17.toString();
        int int20 = position17.col();
        java.lang.Object obj21 = null;
        boolean boolean22 = position17.equals(obj21);
        boolean boolean23 = position11.equals((java.lang.Object) boolean22);
        java.lang.String str24 = position11.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell26.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        boolean boolean40 = cell35.canMergeWith(cell37);
        boolean boolean41 = cell30.canMergeWith(cell35);
        boolean boolean42 = position11.equals((java.lang.Object) cell35);
        boolean boolean43 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position46 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) (short) 0);
        boolean boolean47 = cell35.equals((java.lang.Object) position46);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell48 = cell3.mergeWith(cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "(35, 10)" + "'", str19, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "(35, 10)" + "'", str24, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) '#');
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        boolean boolean16 = cell5.canMergeWith(cell10);
        boolean boolean18 = cell5.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell27.canMergeWith(cell29);
        boolean boolean33 = cell20.canMergeWith(cell27);
        boolean boolean34 = cell5.equals((java.lang.Object) cell27);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell36.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell45.canMergeWith(cell47);
        boolean boolean51 = cell40.canMergeWith(cell45);
        boolean boolean53 = cell40.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell55.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean66 = cell64.equals((java.lang.Object) (-1L));
        boolean boolean67 = cell62.canMergeWith(cell64);
        boolean boolean68 = cell55.canMergeWith(cell62);
        boolean boolean69 = cell40.equals((java.lang.Object) cell62);
        boolean boolean70 = cell5.canMergeWith(cell40);
        java.lang.String str71 = cell5.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) 'a', 0L);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        int int10 = board2.getScore();
        boolean boolean11 = board2.isLosingBoard();
        boolean boolean12 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean12 = board11.addRandomTile();
        int int13 = board11.getSize();
        boolean boolean14 = board11.isWinningBoard();
        boolean boolean15 = board11.moveDown();
        boolean boolean16 = board11.moveLeft();
        boolean boolean17 = board11.isWinningBoard();
        boolean boolean18 = board11.moveUp();
        boolean boolean19 = board11.addRandomTile();
        boolean boolean20 = board2.equals((java.lang.Object) board11);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        int int11 = board2.getMaxValue();
        int int12 = board2.getScore();
        int int13 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        int int10 = board2.getScore();
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) '#');
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int8 = position7.col();
        java.lang.Object obj9 = null;
        boolean boolean10 = position7.equals(obj9);
        int int11 = position7.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) int11);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        boolean boolean17 = cell4.equals((java.lang.Object) cell11);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell28.canMergeWith(cell30);
        boolean boolean34 = cell23.canMergeWith(cell28);
        boolean boolean36 = cell23.equals((java.lang.Object) 1.0f);
        boolean boolean37 = cell11.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell43.canMergeWith(cell46);
        java.lang.String str50 = cell46.toString();
        boolean boolean51 = cell46.isEmpty();
        boolean boolean52 = cell39.equals((java.lang.Object) cell46);
        boolean boolean53 = cell11.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell55.canMergeWith(cell58);
        boolean boolean62 = cell11.canMergeWith(cell55);
        java.lang.String str63 = cell55.toString();
        boolean boolean64 = cell1.equals((java.lang.Object) cell55);
        int int65 = cell55.getValue();
        int int66 = cell55.getValue();
        java.lang.String str67 = cell55.toString();
        java.lang.String str68 = cell55.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "." + "'", str68, ".");
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        boolean boolean14 = cell1.equals((java.lang.Object) cell8);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell25.canMergeWith(cell27);
        boolean boolean31 = cell20.canMergeWith(cell25);
        boolean boolean33 = cell20.equals((java.lang.Object) 1.0f);
        boolean boolean34 = cell8.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str41 = cell40.toString();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell40.canMergeWith(cell43);
        java.lang.String str47 = cell43.toString();
        boolean boolean48 = cell43.isEmpty();
        boolean boolean49 = cell36.equals((java.lang.Object) cell43);
        boolean boolean50 = cell8.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell52.canMergeWith(cell55);
        boolean boolean59 = cell8.canMergeWith(cell52);
        java.lang.String str60 = cell52.toString();
        java.lang.String str61 = cell52.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        java.lang.String str7 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 'a');
        boolean boolean3 = board2.moveRight();
        int int4 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean8 = board7.moveUp();
        boolean boolean9 = board7.addRandomTile();
        boolean boolean10 = board7.isFull();
        boolean boolean11 = board7.hasEmptyCells();
        boolean boolean12 = board7.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) boolean12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean15 = board14.addRandomTile();
        boolean boolean16 = board14.moveDown();
        boolean boolean17 = board14.moveLeft();
        int int18 = board14.getScore();
        boolean boolean19 = board14.isLosingBoard();
        boolean boolean20 = board14.moveLeft();
        boolean boolean21 = board2.equals((java.lang.Object) board14);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int9 = position8.col();
        java.lang.String str10 = position8.toString();
        int int11 = position8.col();
        java.lang.Object obj12 = null;
        boolean boolean13 = position8.equals(obj12);
        boolean boolean14 = position2.equals((java.lang.Object) boolean13);
        java.lang.String str15 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell17.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell26.canMergeWith(cell28);
        boolean boolean32 = cell21.canMergeWith(cell26);
        boolean boolean33 = position2.equals((java.lang.Object) cell26);
        boolean boolean34 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position37 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) (short) 0);
        boolean boolean38 = cell26.equals((java.lang.Object) position37);
        int int39 = position37.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(35, 10)" + "'", str15, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (byte) 10);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', 52);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, 52)" + "'", str3, "(97, 52)");
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, (int) 'a');
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell6.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell15.canMergeWith(cell17);
        boolean boolean21 = cell10.canMergeWith(cell15);
        java.lang.String str22 = cell15.toString();
        boolean boolean23 = cell1.canMergeWith(cell15);
        boolean boolean24 = cell15.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 10);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int7 = position6.col();
        java.lang.String str8 = position6.toString();
        int int9 = position6.col();
        int int10 = position6.col();
        java.lang.String str11 = position6.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) position6);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell14);
        int int21 = cell14.getValue();
        boolean boolean22 = cell14.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.addRandomTile();
        boolean boolean14 = board10.isLosingBoard();
        boolean boolean15 = board10.hasEmptyCells();
        boolean boolean16 = board10.moveUp();
        boolean boolean17 = board10.moveLeft();
        boolean boolean18 = board10.isLosingBoard();
        boolean boolean19 = board10.moveUp();
        boolean boolean20 = board10.moveUp();
        boolean boolean21 = board10.moveDown();
        boolean boolean22 = board10.isLosingBoard();
        boolean boolean23 = board2.equals((java.lang.Object) board10);
        int int24 = board10.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell28.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        boolean boolean43 = cell32.canMergeWith(cell37);
        boolean boolean45 = cell32.equals((java.lang.Object) 1.0f);
        int int46 = cell32.getValue();
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell48.canMergeWith(cell52);
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        boolean boolean62 = cell57.canMergeWith(cell59);
        boolean boolean63 = cell52.canMergeWith(cell57);
        boolean boolean64 = cell32.equals((java.lang.Object) cell52);
        java.lang.String str65 = cell52.toString();
        boolean boolean66 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell68 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean70 = cell68.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell72 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean74 = cell72.equals((java.lang.Object) (-1L));
        boolean boolean75 = cell68.canMergeWith(cell72);
        cn.edu.gtiit.game2048.Cell cell77 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell79 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean81 = cell79.equals((java.lang.Object) (-1L));
        boolean boolean82 = cell77.canMergeWith(cell79);
        boolean boolean83 = cell72.canMergeWith(cell77);
        boolean boolean85 = cell72.equals((java.lang.Object) 1.0f);
        java.lang.String str86 = cell72.toString();
        boolean boolean87 = cell52.canMergeWith(cell72);
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell(1, 52, cell52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "." + "'", str86, ".");
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell14);
        int int21 = cell14.getValue();
        java.lang.String str22 = cell14.toString();
        java.lang.String str23 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell29.canMergeWith(cell32);
        java.lang.String str36 = cell32.toString();
        boolean boolean37 = cell32.isEmpty();
        boolean boolean38 = cell25.equals((java.lang.Object) cell32);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        boolean boolean47 = cell40.canMergeWith(cell44);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean53 = cell51.equals((java.lang.Object) (-1L));
        boolean boolean54 = cell49.canMergeWith(cell51);
        boolean boolean55 = cell44.canMergeWith(cell49);
        boolean boolean57 = cell44.equals((java.lang.Object) 1.0f);
        boolean boolean58 = cell32.canMergeWith(cell44);
        boolean boolean60 = cell44.equals((java.lang.Object) (byte) 10);
        int int61 = cell44.getValue();
        boolean boolean62 = cell14.canMergeWith(cell44);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) (byte) 0);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        java.lang.Class<?> wildcardClass6 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) -1);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        boolean boolean14 = cell1.equals((java.lang.Object) cell8);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell25.canMergeWith(cell27);
        boolean boolean31 = cell20.canMergeWith(cell25);
        boolean boolean33 = cell20.equals((java.lang.Object) 1.0f);
        boolean boolean34 = cell8.canMergeWith(cell20);
        int int35 = cell8.getValue();
        boolean boolean36 = cell8.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        boolean boolean48 = cell42.canMergeWith(cell45);
        java.lang.String str49 = cell45.toString();
        boolean boolean50 = cell45.isEmpty();
        boolean boolean51 = cell38.equals((java.lang.Object) cell45);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Board.Direction direction55 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean56 = cell53.equals((java.lang.Object) direction55);
        java.lang.String str57 = cell53.toString();
        boolean boolean58 = cell45.canMergeWith(cell53);
        int int59 = cell45.getValue();
        java.lang.String str60 = cell45.toString();
        boolean boolean61 = cell8.canMergeWith(cell45);
        int int62 = cell45.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + direction55 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction55.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isLosingBoard();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean12 = board11.moveUp();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.moveDown();
        int int15 = board11.getMaxValue();
        boolean boolean16 = board2.equals((java.lang.Object) board11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        java.lang.String str5 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        java.lang.Object obj8 = null;
        boolean boolean9 = position2.equals(obj8);
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        boolean boolean7 = cell3.isEmpty();
        boolean boolean8 = cell3.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.addRandomTile();
        int int11 = board2.getMaxValue();
        boolean boolean12 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        boolean boolean7 = cell1.isEmpty();
        boolean boolean8 = cell1.isEmpty();
        java.lang.String str9 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getSize();
        int int10 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) (byte) 0, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 97) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        int int6 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        boolean boolean8 = cell3.isEmpty();
        java.lang.String str9 = cell3.toString();
        int int10 = cell3.getValue();
        boolean boolean11 = cell3.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 1);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 1)" + "'", str3, "(35, 1)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean32 = cell19.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell34.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell41.canMergeWith(cell43);
        boolean boolean47 = cell34.canMergeWith(cell41);
        boolean boolean48 = cell19.equals((java.lang.Object) cell41);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) ' ', 1, cell41);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        boolean boolean16 = cell5.canMergeWith(cell10);
        boolean boolean18 = cell5.equals((java.lang.Object) 1.0f);
        int int19 = cell5.getValue();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell30.canMergeWith(cell32);
        boolean boolean36 = cell25.canMergeWith(cell30);
        boolean boolean37 = cell5.equals((java.lang.Object) cell25);
        java.lang.String str38 = cell25.toString();
        boolean boolean39 = cell25.isEmpty();
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        boolean boolean48 = cell41.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell50.canMergeWith(cell52);
        boolean boolean56 = cell45.canMergeWith(cell50);
        boolean boolean58 = cell45.equals((java.lang.Object) 1.0f);
        java.lang.String str59 = cell45.toString();
        boolean boolean60 = cell25.canMergeWith(cell45);
        boolean boolean61 = cell25.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        int int11 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell15.canMergeWith(cell18);
        java.lang.String str22 = cell18.toString();
        java.lang.String str23 = cell18.toString();
        int int24 = cell18.getValue();
        boolean boolean26 = cell18.equals((java.lang.Object) 0.0f);
        boolean boolean27 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1, (int) (short) 100, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(32);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, 97, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 97) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(97, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        int int8 = cell1.getValue();
        int int9 = cell1.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.lang.String str6 = board2.toString();
        int int7 = board2.getSize();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (short) 10);
        int int3 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell28.canMergeWith(cell30);
        boolean boolean34 = cell23.canMergeWith(cell28);
        boolean boolean35 = cell15.canMergeWith(cell28);
        boolean boolean36 = cell8.equals((java.lang.Object) boolean35);
        int int37 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        int int42 = cell39.getValue();
        boolean boolean43 = cell39.isEmpty();
        boolean boolean44 = cell8.canMergeWith(cell39);
        java.lang.String str45 = cell39.toString();
        boolean boolean46 = position2.equals((java.lang.Object) str45);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell22.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean30 = cell25.equals((java.lang.Object) direction29);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell36.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell45.canMergeWith(cell47);
        boolean boolean51 = cell40.canMergeWith(cell45);
        boolean boolean52 = cell32.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str55 = cell54.toString();
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell54.canMergeWith(cell57);
        boolean boolean61 = cell32.canMergeWith(cell54);
        boolean boolean62 = cell25.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean66 = cell64.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell68 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str69 = cell68.toString();
        cn.edu.gtiit.game2048.Cell cell71 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean73 = cell71.equals((java.lang.Object) (-1L));
        boolean boolean74 = cell68.canMergeWith(cell71);
        java.lang.String str75 = cell71.toString();
        boolean boolean76 = cell71.isEmpty();
        boolean boolean77 = cell64.equals((java.lang.Object) cell71);
        cn.edu.gtiit.game2048.Cell cell79 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str80 = cell79.toString();
        cn.edu.gtiit.game2048.Board.Direction direction81 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean82 = cell79.equals((java.lang.Object) direction81);
        java.lang.String str83 = cell79.toString();
        boolean boolean84 = cell71.canMergeWith(cell79);
        boolean boolean85 = cell25.canMergeWith(cell71);
        boolean boolean86 = cell71.isEmpty();
        int int87 = cell71.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell88 = cell14.mergeWith(cell71);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "." + "'", str75, ".");
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertEquals("'" + str80 + "' != '" + "." + "'", str80, ".");
        org.junit.Assert.assertTrue("'" + direction81 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction81.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertEquals("'" + str83 + "' != '" + "." + "'", str83, ".");
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertTrue("'" + int87 + "' != '" + 0 + "'", int87 == 0);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell1.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean35 = position33.equals((java.lang.Object) (-1.0d));
        int int36 = position33.col();
        cn.edu.gtiit.game2048.Board.Direction direction37 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean38 = position33.equals((java.lang.Object) direction37);
        boolean boolean40 = position33.equals((java.lang.Object) 0);
        int int41 = position33.row();
        boolean boolean42 = cell23.equals((java.lang.Object) position33);
        int int43 = position33.col();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 10 + "'", int36 == 10);
        org.junit.Assert.assertTrue("'" + direction37 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction37.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 35 + "'", int41 == 35);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 10 + "'", int43 == 10);
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (int) ' ');
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.col();
        int int6 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(52, 32)" + "'", str3, "(52, 32)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.addRandomTile();
        boolean boolean14 = board10.isLosingBoard();
        boolean boolean15 = board10.hasEmptyCells();
        boolean boolean16 = board10.moveUp();
        boolean boolean17 = board10.moveLeft();
        boolean boolean18 = board10.isLosingBoard();
        boolean boolean19 = board10.moveUp();
        boolean boolean20 = board10.moveUp();
        boolean boolean21 = board10.moveDown();
        boolean boolean22 = board10.isLosingBoard();
        boolean boolean23 = board2.equals((java.lang.Object) board10);
        int int24 = board10.getMaxValue();
        boolean boolean25 = board10.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        boolean boolean8 = cell3.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean13 = position11.equals((java.lang.Object) (-1.0d));
        int int14 = position11.col();
        cn.edu.gtiit.game2048.Board.Direction direction15 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean16 = position11.equals((java.lang.Object) direction15);
        java.lang.String str17 = position11.toString();
        boolean boolean18 = cell3.equals((java.lang.Object) str17);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + direction15 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction15.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "(35, 10)" + "'", str17, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str4, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(32, (long) (short) 100);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getScore();
        java.lang.Object obj5 = null;
        boolean boolean6 = board2.equals(obj5);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        int int16 = cell13.getValue();
        java.lang.String str17 = cell13.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, 0, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (byte) 10);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        int int6 = cell3.getValue();
        boolean boolean7 = cell3.isEmpty();
        int int8 = cell3.getValue();
        java.lang.String str9 = cell3.toString();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int13 = position12.col();
        int int14 = position12.col();
        boolean boolean15 = cell3.equals((java.lang.Object) position12);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell17.canMergeWith(cell20);
        boolean boolean24 = cell3.canMergeWith(cell20);
        int int25 = cell20.getValue();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        java.lang.String str38 = cell34.toString();
        boolean boolean39 = cell34.isEmpty();
        boolean boolean40 = cell27.equals((java.lang.Object) cell34);
        boolean boolean41 = cell34.isEmpty();
        int int42 = cell34.getValue();
        boolean boolean43 = cell20.canMergeWith(cell34);
        boolean boolean44 = cell1.equals((java.lang.Object) cell34);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell16.canMergeWith(cell19);
        java.lang.String str23 = cell19.toString();
        boolean boolean24 = cell19.isEmpty();
        boolean boolean25 = cell12.equals((java.lang.Object) cell19);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.String str31 = cell27.toString();
        boolean boolean32 = cell19.canMergeWith(cell27);
        int int33 = cell19.getValue();
        int int34 = cell19.getValue();
        boolean boolean35 = cell1.canMergeWith(cell19);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        java.lang.String str6 = board2.toString();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        boolean boolean14 = cell1.equals((java.lang.Object) cell8);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean19 = cell16.equals((java.lang.Object) direction18);
        java.lang.String str20 = cell16.toString();
        boolean boolean21 = cell8.canMergeWith(cell16);
        int int22 = cell8.getValue();
        java.lang.String str23 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str26 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell25.canMergeWith(cell28);
        java.lang.String str32 = cell28.toString();
        boolean boolean33 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell39.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell48.canMergeWith(cell50);
        boolean boolean54 = cell43.canMergeWith(cell48);
        boolean boolean55 = cell35.canMergeWith(cell48);
        boolean boolean56 = cell28.equals((java.lang.Object) boolean55);
        int int57 = cell28.getValue();
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        int int62 = cell59.getValue();
        boolean boolean63 = cell59.isEmpty();
        boolean boolean64 = cell28.canMergeWith(cell59);
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str67 = cell66.toString();
        cn.edu.gtiit.game2048.Board.Direction direction68 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean69 = cell66.equals((java.lang.Object) direction68);
        java.lang.String str70 = cell66.toString();
        java.lang.String str71 = cell66.toString();
        int int72 = cell66.getValue();
        boolean boolean73 = cell59.canMergeWith(cell66);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell74 = cell8.mergeWith(cell66);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + direction18 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction18.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + direction68 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction68.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell17.canMergeWith(cell20);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        boolean boolean26 = cell13.equals((java.lang.Object) cell20);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell28.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        boolean boolean43 = cell32.canMergeWith(cell37);
        boolean boolean45 = cell32.equals((java.lang.Object) 1.0f);
        boolean boolean46 = cell20.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell52.canMergeWith(cell55);
        java.lang.String str59 = cell55.toString();
        boolean boolean60 = cell55.isEmpty();
        boolean boolean61 = cell48.equals((java.lang.Object) cell55);
        boolean boolean62 = cell20.canMergeWith(cell48);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str65 = cell64.toString();
        cn.edu.gtiit.game2048.Board.Direction direction66 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean67 = cell64.equals((java.lang.Object) direction66);
        java.lang.String str68 = cell64.toString();
        java.lang.String str69 = cell64.toString();
        boolean boolean70 = cell20.canMergeWith(cell64);
        boolean boolean71 = cell64.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, 3, cell64);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 3) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + direction66 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction66.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "." + "'", str68, ".");
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (int) ' ');
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        java.lang.Object obj8 = null;
        boolean boolean9 = position2.equals(obj8);
        java.lang.String str10 = position2.toString();
        int int11 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell8.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell17.canMergeWith(cell19);
        boolean boolean23 = cell12.canMergeWith(cell17);
        boolean boolean25 = cell12.equals((java.lang.Object) 1.0f);
        int int26 = cell12.getValue();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell28.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        boolean boolean43 = cell32.canMergeWith(cell37);
        boolean boolean44 = cell12.equals((java.lang.Object) cell32);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(10, 0, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (short) 10);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) 10);
        boolean boolean3 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(97, (int) (short) 10);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        boolean boolean14 = cell1.equals((java.lang.Object) cell8);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell16.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell25.canMergeWith(cell27);
        boolean boolean31 = cell20.canMergeWith(cell25);
        boolean boolean33 = cell20.equals((java.lang.Object) 1.0f);
        boolean boolean34 = cell8.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str41 = cell40.toString();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell40.canMergeWith(cell43);
        java.lang.String str47 = cell43.toString();
        boolean boolean48 = cell43.isEmpty();
        boolean boolean49 = cell36.equals((java.lang.Object) cell43);
        boolean boolean50 = cell8.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Board.Direction direction54 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean55 = cell52.equals((java.lang.Object) direction54);
        java.lang.String str56 = cell52.toString();
        java.lang.String str57 = cell52.toString();
        boolean boolean58 = cell8.canMergeWith(cell52);
        boolean boolean59 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell61 = cell52.mergeWith(cell60);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + direction54 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction54.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test711");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell14);
        boolean boolean21 = cell14.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getScore();
        java.lang.String str10 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str10, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.isLosingBoard();
        boolean boolean12 = board2.moveUp();
        int int13 = board2.getSize();
        int int14 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean6 = board5.addRandomTile();
        int int7 = board5.getSize();
        boolean boolean8 = board5.isWinningBoard();
        boolean boolean9 = board5.moveDown();
        boolean boolean10 = board5.addRandomTile();
        int int11 = board5.getScore();
        int int12 = board5.getScore();
        boolean boolean13 = board5.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) boolean13);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        int int6 = position2.col();
        int int7 = position2.row();
        java.lang.String str8 = position2.toString();
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 52);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) '4');
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (-1));
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) ' ');
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Board.Direction direction30 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean31 = cell26.equals((java.lang.Object) direction30);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell37.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell46.canMergeWith(cell48);
        boolean boolean52 = cell41.canMergeWith(cell46);
        boolean boolean53 = cell33.canMergeWith(cell46);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell55.canMergeWith(cell58);
        boolean boolean62 = cell33.canMergeWith(cell55);
        boolean boolean63 = cell26.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str70 = cell69.toString();
        cn.edu.gtiit.game2048.Cell cell72 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean74 = cell72.equals((java.lang.Object) (-1L));
        boolean boolean75 = cell69.canMergeWith(cell72);
        java.lang.String str76 = cell72.toString();
        boolean boolean77 = cell72.isEmpty();
        boolean boolean78 = cell65.equals((java.lang.Object) cell72);
        cn.edu.gtiit.game2048.Cell cell80 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str81 = cell80.toString();
        cn.edu.gtiit.game2048.Board.Direction direction82 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean83 = cell80.equals((java.lang.Object) direction82);
        java.lang.String str84 = cell80.toString();
        boolean boolean85 = cell72.canMergeWith(cell80);
        boolean boolean86 = cell26.canMergeWith(cell72);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell87 = cell14.mergeWith(cell26);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + direction30 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction30.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + true + "'", boolean78 == true);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertTrue("'" + direction82 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction82.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "." + "'", str84, ".");
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) '4');
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveLeft();
        int int11 = board2.getScore();
        boolean boolean12 = board2.moveUp();
        boolean boolean13 = board2.isLosingBoard();
        boolean boolean14 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        boolean boolean11 = board9.moveDown();
        boolean boolean12 = board9.moveLeft();
        boolean boolean13 = board9.moveRight();
        boolean boolean14 = board9.moveUp();
        boolean boolean15 = board2.equals((java.lang.Object) board9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (int) ' ');
        java.lang.String str3 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        boolean boolean7 = position2.equals((java.lang.Object) cell5);
        java.lang.String str8 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(52, 32)" + "'", str3, "(52, 32)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(52, 32)" + "'", str8, "(52, 32)");
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        boolean boolean12 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test735");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (-1L));
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test736");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        java.lang.String str6 = board2.toString();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test737");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        boolean boolean32 = cell4.equals((java.lang.Object) boolean31);
        int int33 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        int int38 = cell35.getValue();
        boolean boolean39 = cell35.isEmpty();
        boolean boolean40 = cell4.canMergeWith(cell35);
        int int41 = cell35.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test738");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        int int8 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        int int16 = cell12.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = cell1.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test739");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) '4');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 52)" + "'", str3, "(-1, 52)");
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test740");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
        int int5 = cell1.getValue();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test741");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test742");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.moveRight();
        boolean boolean13 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test743");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, 100);
        int int3 = position2.row();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test744");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test745");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, 10L);
        boolean boolean3 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test746");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test747");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        boolean boolean10 = cell4.isEmpty();
        java.lang.String str11 = cell4.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test748");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test749");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, 100);
        java.lang.Object obj3 = null;
        boolean boolean4 = position2.equals(obj3);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell10.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell19.canMergeWith(cell21);
        boolean boolean25 = cell14.canMergeWith(cell19);
        boolean boolean26 = cell6.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell28.canMergeWith(cell31);
        boolean boolean35 = cell6.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Board.Position position38 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean40 = position38.equals((java.lang.Object) (-1.0d));
        int int41 = position38.col();
        cn.edu.gtiit.game2048.Board.Direction direction42 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean43 = position38.equals((java.lang.Object) direction42);
        boolean boolean45 = position38.equals((java.lang.Object) 0);
        int int46 = position38.row();
        boolean boolean47 = cell28.equals((java.lang.Object) position38);
        boolean boolean48 = position2.equals((java.lang.Object) cell28);
        java.lang.String str49 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 10 + "'", int41 == 10);
        org.junit.Assert.assertTrue("'" + direction42 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction42.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 35 + "'", int46 == 35);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "(1, 100)" + "'", str49, "(1, 100)");
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test750");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str4 = cell3.toString();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        boolean boolean9 = cell3.canMergeWith(cell6);
        java.lang.String str10 = cell6.toString();
        boolean boolean11 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell17.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell26.canMergeWith(cell28);
        boolean boolean32 = cell21.canMergeWith(cell26);
        boolean boolean33 = cell13.canMergeWith(cell26);
        boolean boolean34 = cell6.equals((java.lang.Object) boolean33);
        int int35 = cell6.getValue();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        int int40 = cell37.getValue();
        boolean boolean41 = cell37.isEmpty();
        boolean boolean42 = cell6.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Board.Direction direction46 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean47 = cell44.equals((java.lang.Object) direction46);
        java.lang.String str48 = cell44.toString();
        java.lang.String str49 = cell44.toString();
        int int50 = cell44.getValue();
        boolean boolean51 = cell37.canMergeWith(cell44);
        boolean boolean52 = cell1.canMergeWith(cell37);
        java.lang.String str53 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + direction46 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction46.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test751");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell13.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        boolean boolean26 = cell13.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 100, (-1), cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test752");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell8.canMergeWith(cell10);
        boolean boolean14 = cell1.canMergeWith(cell8);
        int int15 = cell8.getValue();
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (byte) 0);
        int int19 = position18.col();
        int int20 = position18.row();
        boolean boolean21 = cell8.equals((java.lang.Object) int20);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test753");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean9 = board8.addRandomTile();
        int int10 = board8.getSize();
        boolean boolean11 = board8.isWinningBoard();
        boolean boolean12 = board8.hasEmptyCells();
        boolean boolean13 = board8.isFull();
        boolean boolean14 = board2.equals((java.lang.Object) board8);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str4, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test754");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        boolean boolean10 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test755");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        boolean boolean32 = cell4.equals((java.lang.Object) boolean31);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell34.canMergeWith(cell38);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        boolean boolean48 = cell43.canMergeWith(cell45);
        boolean boolean49 = cell38.canMergeWith(cell43);
        java.lang.String str50 = cell43.toString();
        boolean boolean51 = cell4.canMergeWith(cell43);
        int int52 = cell4.getValue();
        boolean boolean53 = cell4.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test756");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) ' ');
        boolean boolean3 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test757");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        int int8 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell14.canMergeWith(cell17);
        java.lang.String str21 = cell17.toString();
        boolean boolean22 = cell17.isEmpty();
        boolean boolean23 = cell10.equals((java.lang.Object) cell17);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell25.canMergeWith(cell29);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell34.canMergeWith(cell36);
        boolean boolean40 = cell29.canMergeWith(cell34);
        boolean boolean42 = cell29.equals((java.lang.Object) 1.0f);
        boolean boolean43 = cell17.canMergeWith(cell29);
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str50 = cell49.toString();
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell49.canMergeWith(cell52);
        java.lang.String str56 = cell52.toString();
        boolean boolean57 = cell52.isEmpty();
        boolean boolean58 = cell45.equals((java.lang.Object) cell52);
        boolean boolean59 = cell17.canMergeWith(cell45);
        boolean boolean60 = cell45.isEmpty();
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean64 = cell62.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell66.equals((java.lang.Object) (-1L));
        boolean boolean69 = cell62.canMergeWith(cell66);
        boolean boolean70 = cell45.canMergeWith(cell66);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell71 = cell1.mergeWith(cell66);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
    }

    @Test
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test758");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) 'a', (long) 10);
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test759");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) 10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test760");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test761");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.isFull();
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test762");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test763");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell18.canMergeWith(cell21);
        java.lang.String str25 = cell21.toString();
        boolean boolean26 = cell21.isEmpty();
        boolean boolean27 = cell11.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        boolean boolean40 = cell33.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        boolean boolean47 = cell42.canMergeWith(cell44);
        boolean boolean48 = cell37.canMergeWith(cell42);
        boolean boolean49 = cell29.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell51.canMergeWith(cell54);
        boolean boolean58 = cell29.canMergeWith(cell51);
        int int59 = cell29.getValue();
        boolean boolean60 = cell29.isEmpty();
        boolean boolean61 = cell21.canMergeWith(cell29);
        boolean boolean62 = cell1.canMergeWith(cell29);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test764");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, 100);
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test765");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell1.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean35 = position33.equals((java.lang.Object) (-1.0d));
        int int36 = position33.col();
        cn.edu.gtiit.game2048.Board.Direction direction37 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean38 = position33.equals((java.lang.Object) direction37);
        boolean boolean40 = position33.equals((java.lang.Object) 0);
        int int41 = position33.row();
        boolean boolean42 = cell23.equals((java.lang.Object) position33);
        boolean boolean44 = cell23.equals((java.lang.Object) "(-1, 35)");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 10 + "'", int36 == 10);
        org.junit.Assert.assertTrue("'" + direction37 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction37.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 35 + "'", int41 == 35);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test766");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test767");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.row();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test768");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell((int) (short) 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test769");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test770");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 0);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int6 = board5.getScore();
        boolean boolean7 = board5.moveUp();
        boolean boolean8 = board5.addRandomTile();
        int int9 = board5.getSize();
        boolean boolean10 = board5.moveDown();
        boolean boolean11 = board5.moveLeft();
        boolean boolean12 = board5.isFull();
        boolean boolean13 = board5.moveLeft();
        boolean boolean14 = board2.equals((java.lang.Object) board5);
        boolean boolean15 = board2.addRandomTile();
        boolean boolean16 = board2.addRandomTile();
        java.lang.Object obj17 = null;
        boolean boolean18 = board2.equals(obj17);
        boolean boolean19 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test771");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        int int9 = board2.getMaxValue();
        int int10 = board2.getMaxValue();
        java.lang.String str11 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str11, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test772");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        boolean boolean8 = cell1.isEmpty();
        java.lang.Class<?> wildcardClass9 = cell1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test773");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        java.lang.String str9 = cell4.toString();
        int int10 = cell4.getValue();
        boolean boolean11 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell17.canMergeWith(cell20);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        boolean boolean26 = cell13.equals((java.lang.Object) cell20);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Board.Direction direction30 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean31 = cell28.equals((java.lang.Object) direction30);
        java.lang.String str32 = cell28.toString();
        boolean boolean33 = cell20.canMergeWith(cell28);
        int int34 = cell20.getValue();
        java.lang.String str35 = cell20.toString();
        boolean boolean36 = cell4.canMergeWith(cell20);
        java.lang.String str37 = cell20.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + direction30 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction30.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test774");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean2 = cell0.isEmpty();
        int int3 = cell0.getValue();
        int int4 = cell0.getValue();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) ' ');
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        boolean boolean16 = position7.equals((java.lang.Object) cell12);
        cn.edu.gtiit.game2048.Board.Position position19 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) ' ');
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell21.canMergeWith(cell24);
        boolean boolean28 = position19.equals((java.lang.Object) cell24);
        int int29 = position19.row();
        int int30 = position19.row();
        boolean boolean31 = cell12.equals((java.lang.Object) position19);
        int int32 = cell12.getValue();
        boolean boolean33 = cell0.canMergeWith(cell12);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 1 + "'", int29 == 1);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test775");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) 10);
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test776");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test777");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell1.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean35 = position33.equals((java.lang.Object) (-1.0d));
        int int36 = position33.col();
        cn.edu.gtiit.game2048.Board.Direction direction37 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean38 = position33.equals((java.lang.Object) direction37);
        boolean boolean40 = position33.equals((java.lang.Object) 0);
        int int41 = position33.row();
        boolean boolean42 = cell23.equals((java.lang.Object) position33);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str49 = cell48.toString();
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean53 = cell51.equals((java.lang.Object) (-1L));
        boolean boolean54 = cell48.canMergeWith(cell51);
        java.lang.String str55 = cell51.toString();
        boolean boolean56 = cell51.isEmpty();
        boolean boolean57 = cell44.equals((java.lang.Object) cell51);
        boolean boolean58 = position33.equals((java.lang.Object) cell51);
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str61 = cell60.toString();
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean65 = cell63.equals((java.lang.Object) (-1L));
        boolean boolean66 = cell60.canMergeWith(cell63);
        java.lang.Object obj67 = null;
        boolean boolean68 = cell63.equals(obj67);
        boolean boolean69 = position33.equals(obj67);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 10 + "'", int36 == 10);
        org.junit.Assert.assertTrue("'" + direction37 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction37.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 35 + "'", int41 == 35);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test778");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.moveLeft();
        int int12 = board2.getMaxValue();
        boolean boolean13 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test779");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean12 = board11.moveUp();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.moveDown();
        int int15 = board11.getMaxValue();
        boolean boolean16 = board2.equals((java.lang.Object) board11);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test780");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        boolean boolean20 = cell9.canMergeWith(cell14);
        boolean boolean21 = cell1.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell1.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean35 = position33.equals((java.lang.Object) (-1.0d));
        int int36 = position33.col();
        cn.edu.gtiit.game2048.Board.Direction direction37 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean38 = position33.equals((java.lang.Object) direction37);
        boolean boolean40 = position33.equals((java.lang.Object) 0);
        int int41 = position33.row();
        boolean boolean42 = cell23.equals((java.lang.Object) position33);
        boolean boolean43 = cell23.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 10 + "'", int36 == 10);
        org.junit.Assert.assertTrue("'" + direction37 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction37.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 35 + "'", int41 == 35);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test781");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell20.canMergeWith(cell22);
        boolean boolean26 = cell15.canMergeWith(cell20);
        boolean boolean27 = cell7.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell29.canMergeWith(cell32);
        boolean boolean36 = cell7.canMergeWith(cell29);
        boolean boolean37 = cell1.canMergeWith(cell29);
        boolean boolean38 = cell29.isEmpty();
        java.lang.String str39 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        boolean boolean48 = cell41.canMergeWith(cell45);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell50.canMergeWith(cell52);
        boolean boolean56 = cell45.canMergeWith(cell50);
        boolean boolean57 = cell29.canMergeWith(cell50);
        boolean boolean58 = cell50.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test782");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, (long) (-1));
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test783");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test784");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test785");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        boolean boolean30 = cell19.canMergeWith(cell24);
        boolean boolean31 = cell11.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell33.canMergeWith(cell36);
        boolean boolean40 = cell11.canMergeWith(cell33);
        boolean boolean41 = cell4.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell47.canMergeWith(cell50);
        java.lang.String str54 = cell50.toString();
        boolean boolean55 = cell50.isEmpty();
        boolean boolean56 = cell43.equals((java.lang.Object) cell50);
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str59 = cell58.toString();
        cn.edu.gtiit.game2048.Board.Direction direction60 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean61 = cell58.equals((java.lang.Object) direction60);
        java.lang.String str62 = cell58.toString();
        boolean boolean63 = cell50.canMergeWith(cell58);
        boolean boolean64 = cell4.canMergeWith(cell50);
        java.lang.String str65 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell67 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell4.canMergeWith(cell67);
        java.lang.String str69 = cell67.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + direction60 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction60.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
    }
}

