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
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        int int14 = cell4.getValue();
        java.lang.String str15 = cell4.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str42 = position41.toString();
        int int43 = position41.row();
        boolean boolean44 = cell36.equals((java.lang.Object) position41);
        boolean boolean45 = cell1.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell46 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str49 = cell48.toString();
        cn.edu.gtiit.game2048.Board.Direction direction50 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean51 = cell48.equals((java.lang.Object) direction50);
        java.lang.String str52 = cell48.toString();
        boolean boolean53 = cell48.isEmpty();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str56 = cell55.toString();
        cn.edu.gtiit.game2048.Board.Direction direction57 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean58 = cell55.equals((java.lang.Object) direction57);
        java.lang.Class<?> wildcardClass59 = direction57.getClass();
        boolean boolean60 = cell48.equals((java.lang.Object) direction57);
        boolean boolean61 = cell46.canMergeWith(cell48);
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str64 = cell63.toString();
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell66.equals((java.lang.Object) (-1L));
        boolean boolean69 = cell63.canMergeWith(cell66);
        java.lang.String str70 = cell66.toString();
        cn.edu.gtiit.game2048.Cell cell72 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str73 = cell72.toString();
        cn.edu.gtiit.game2048.Cell cell75 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean77 = cell75.equals((java.lang.Object) (-1L));
        boolean boolean78 = cell72.canMergeWith(cell75);
        java.lang.Object obj79 = null;
        boolean boolean80 = cell75.equals(obj79);
        boolean boolean81 = cell75.isEmpty();
        boolean boolean82 = cell66.canMergeWith(cell75);
        boolean boolean83 = cell46.canMergeWith(cell66);
        boolean boolean84 = cell36.canMergeWith(cell66);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(35, 0)" + "'", str42, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 35 + "'", int43 == 35);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + direction50 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction50.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + direction57 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction57.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(wildcardClass59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + true + "'", boolean81 == true);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        java.lang.String str7 = position2.toString();
        int int8 = position2.col();
        int int9 = position2.row();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, 35);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1073741824, 35)" + "'", str3, "(1073741824, 35)");
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        int int12 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str12 = position11.toString();
        int int13 = position11.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board2.equals((java.lang.Object) int13);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "(35, 10)" + "'", str12, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 32);
        boolean boolean3 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        boolean boolean11 = cell5.isEmpty();
        int int12 = cell5.getValue();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell14.canMergeWith(cell17);
        java.lang.String str21 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell26.equals(obj30);
        boolean boolean32 = cell26.isEmpty();
        boolean boolean33 = cell17.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean36 = cell17.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell38.canMergeWith(cell40);
        java.lang.String str44 = cell40.toString();
        boolean boolean45 = cell35.canMergeWith(cell40);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell46 = cell5.mergeWith(cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Double cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Double is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveUp();
        int int6 = board2.getScore();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        boolean boolean3 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.isLosingBoard();
        boolean boolean12 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) -1, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isWinningBoard();
        boolean boolean11 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 0);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell1.toString();
        java.lang.String str9 = cell1.toString();
        java.lang.Class<?> wildcardClass10 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        int int17 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.Class<?> wildcardClass31 = direction29.getClass();
        boolean boolean32 = cell20.equals((java.lang.Object) direction29);
        boolean boolean33 = cell18.canMergeWith(cell20);
        boolean boolean34 = cell20.isEmpty();
        int int35 = cell20.getValue();
        boolean boolean36 = cell2.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell((int) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position44 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        int int45 = position44.row();
        boolean boolean46 = position41.equals((java.lang.Object) int45);
        boolean boolean47 = cell38.equals((java.lang.Object) boolean46);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell48 = cell2.mergeWith(cell38);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(wildcardClass31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 52 + "'", int45 == 52);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        int int12 = board11.getMaxValue();
        boolean boolean13 = board11.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveDown();
        boolean boolean7 = board5.moveDown();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        java.lang.String str11 = cell1.toString();
        java.lang.String str12 = cell1.toString();
        java.lang.String str13 = cell1.toString();
        int int14 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        java.lang.Object obj7 = null;
        boolean boolean8 = position2.equals(obj7);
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
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean27 = cell19.canMergeWith(cell26);
        boolean boolean28 = cell19.isEmpty();
        boolean boolean29 = position2.equals((java.lang.Object) cell19);
        int int30 = position2.row();
        java.lang.String str31 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 35 + "'", int30 == 35);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "(35, 10)" + "'", str31, "(35, 10)");
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) (byte) 1);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        java.lang.String str16 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell18.canMergeWith(cell21);
        java.lang.Object obj25 = null;
        boolean boolean26 = cell21.equals(obj25);
        boolean boolean27 = cell21.isEmpty();
        boolean boolean28 = cell12.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean31 = cell12.canMergeWith(cell30);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 4, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 4) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board6);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board6.getCell(100, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', 1L);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveDown();
        boolean boolean14 = board10.moveRight();
        int int15 = board10.getScore();
        int int16 = board10.getSize();
        boolean boolean17 = board10.isWinningBoard();
        boolean boolean18 = board2.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean20 = board10.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) ' ');
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 32 + "'", int5 == 32);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, 0);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell1.equals((java.lang.Object) cell10);
        java.lang.String str16 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.moveRight();
        boolean boolean13 = board2.isLosingBoard();
        boolean boolean14 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) '#');
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board6);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board10);
        int int13 = board10.getScore();
        int int14 = board10.getSize();
        int int15 = board10.getMaxValue();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean19 = board18.moveLeft();
        int int20 = board18.getScore();
        boolean boolean21 = board18.moveRight();
        boolean boolean22 = board10.equals((java.lang.Object) board18);
        boolean boolean23 = board2.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Board.Position position26 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str27 = position26.toString();
        boolean boolean29 = position26.equals((java.lang.Object) 10L);
        int int30 = position26.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean31 = board2.equals((java.lang.Object) position26);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "(35, 0)" + "'", str27, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean14 = board13.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveUp();
        int int18 = board13.getScore();
        boolean boolean19 = board13.moveLeft();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean21 = board2.equals((java.lang.Object) board20);
        boolean boolean22 = board20.addRandomTile();
        boolean boolean23 = board20.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (byte) 0);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.moveRight();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position(1, (int) (short) 100);
        java.lang.Class<?> wildcardClass11 = position10.getClass();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board6.equals((java.lang.Object) wildcardClass11);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Class cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Class is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) 1073741824);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        boolean boolean10 = board2.moveDown();
        boolean boolean11 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        java.lang.String str18 = cell12.toString();
        boolean boolean20 = cell12.equals((java.lang.Object) 1L);
        java.lang.String str21 = cell12.toString();
        boolean boolean22 = cell5.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell27.canMergeWith(cell31);
        java.lang.Object obj35 = null;
        boolean boolean36 = cell31.equals(obj35);
        boolean boolean37 = cell24.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell38 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean39 = cell31.equals((java.lang.Object) cell38);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell41.canMergeWith(cell43);
        int int47 = cell43.getValue();
        boolean boolean48 = cell38.canMergeWith(cell43);
        boolean boolean49 = cell5.canMergeWith(cell43);
        java.lang.String str50 = cell5.toString();
        int int51 = cell5.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.isFull();
        int int13 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.String str7 = cell3.toString();
        int int8 = cell3.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.col();
        int int6 = position2.col();
        int int7 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.moveLeft();
        int int12 = board10.getScore();
        boolean boolean13 = board10.moveRight();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        boolean boolean15 = board10.isWinningBoard();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean19 = board18.addRandomTile();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board18);
        boolean boolean21 = board18.isFull();
        boolean boolean22 = board18.moveUp();
        int int23 = board18.getScore();
        boolean boolean24 = board18.moveLeft();
        boolean boolean25 = board10.equals((java.lang.Object) board18);
        java.lang.Object obj26 = null;
        boolean boolean27 = board18.equals(obj26);
        boolean boolean28 = board18.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        int int16 = cell12.getValue();
        boolean boolean17 = cell5.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell26.equals(obj30);
        boolean boolean32 = cell19.canMergeWith(cell26);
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
        boolean boolean51 = cell38.equals((java.lang.Object) (short) 0);
        boolean boolean52 = cell19.canMergeWith(cell38);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position59 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str60 = position59.toString();
        int int61 = position59.row();
        boolean boolean62 = cell54.equals((java.lang.Object) position59);
        boolean boolean63 = cell19.canMergeWith(cell54);
        boolean boolean64 = cell12.canMergeWith(cell19);
        int int65 = cell12.getValue();
        int int66 = cell12.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "(35, 0)" + "'", str60, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 35 + "'", int61 == 35);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int3 = position2.col();
        int int4 = position2.col();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = cell6.equals((java.lang.Object) direction8);
        int int10 = cell6.getValue();
        boolean boolean11 = position2.equals((java.lang.Object) int10);
        int int12 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        java.lang.String str11 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean14 = cell5.canMergeWith(cell13);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveDown();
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
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean27 = cell19.canMergeWith(cell26);
        int int28 = cell19.getValue();
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell30.canMergeWith(cell33);
        java.lang.String str37 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell42.canMergeWith(cell46);
        java.lang.Object obj50 = null;
        boolean boolean51 = cell46.equals(obj50);
        boolean boolean52 = cell39.canMergeWith(cell46);
        cn.edu.gtiit.game2048.Cell cell53 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean54 = cell46.equals((java.lang.Object) cell53);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell56.canMergeWith(cell58);
        int int62 = cell58.getValue();
        boolean boolean63 = cell53.canMergeWith(cell58);
        boolean boolean64 = cell30.canMergeWith(cell53);
        boolean boolean65 = cell19.canMergeWith(cell53);
        java.lang.String str66 = cell19.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean67 = board2.equals((java.lang.Object) cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) (short) -1);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(2048, -1)" + "'", str3, "(2048, -1)");
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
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
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean23 = cell15.canMergeWith(cell22);
        boolean boolean24 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell26.canMergeWith(cell30);
        java.lang.Object obj34 = null;
        boolean boolean35 = cell30.equals(obj34);
        boolean boolean36 = cell15.canMergeWith(cell30);
        boolean boolean37 = cell1.canMergeWith(cell15);
        java.lang.String str38 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell39 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell40 = cell15.mergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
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
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        java.lang.Object obj29 = null;
        boolean boolean30 = cell25.equals(obj29);
        boolean boolean31 = cell18.canMergeWith(cell25);
        cn.edu.gtiit.game2048.Cell cell32 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean33 = cell25.equals((java.lang.Object) cell32);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Board.Direction direction37 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean38 = cell35.equals((java.lang.Object) direction37);
        java.lang.String str39 = cell35.toString();
        boolean boolean40 = cell35.isEmpty();
        boolean boolean41 = cell25.canMergeWith(cell35);
        java.lang.String str42 = cell35.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell43 = cell10.mergeWith(cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + direction37 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction37.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        java.lang.String str11 = cell5.toString();
        java.lang.String str12 = cell5.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int3 = position2.col();
        int int4 = position2.col();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = cell6.equals((java.lang.Object) direction8);
        int int10 = cell6.getValue();
        boolean boolean11 = position2.equals((java.lang.Object) int10);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int16 = position15.col();
        java.lang.Object obj17 = null;
        boolean boolean18 = position15.equals(obj17);
        cn.edu.gtiit.game2048.Board.Position position21 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean22 = position15.equals((java.lang.Object) 1073741824);
        boolean boolean23 = cell12.equals((java.lang.Object) 1073741824);
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Board.Direction direction28 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean29 = cell26.equals((java.lang.Object) direction28);
        java.lang.String str30 = cell26.toString();
        boolean boolean31 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Board.Direction direction35 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean36 = cell33.equals((java.lang.Object) direction35);
        java.lang.Class<?> wildcardClass37 = direction35.getClass();
        boolean boolean38 = cell26.equals((java.lang.Object) direction35);
        boolean boolean39 = cell24.canMergeWith(cell26);
        boolean boolean40 = cell26.isEmpty();
        int int41 = cell26.getValue();
        cn.edu.gtiit.game2048.Cell cell42 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Board.Direction direction46 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean47 = cell44.equals((java.lang.Object) direction46);
        java.lang.String str48 = cell44.toString();
        boolean boolean49 = cell44.isEmpty();
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Board.Direction direction53 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean54 = cell51.equals((java.lang.Object) direction53);
        java.lang.Class<?> wildcardClass55 = direction53.getClass();
        boolean boolean56 = cell44.equals((java.lang.Object) direction53);
        boolean boolean57 = cell42.canMergeWith(cell44);
        boolean boolean58 = cell44.isEmpty();
        int int59 = cell44.getValue();
        boolean boolean60 = cell26.canMergeWith(cell44);
        boolean boolean61 = cell12.canMergeWith(cell44);
        boolean boolean62 = position2.equals((java.lang.Object) cell12);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + direction28 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction28.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + direction35 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction35.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(wildcardClass37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + direction46 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction46.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertTrue("'" + direction53 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction53.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(wildcardClass55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isFull();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int14 = board13.getScore();
        boolean boolean15 = board13.moveUp();
        boolean boolean16 = board13.moveDown();
        boolean boolean17 = board13.moveRight();
        int int18 = board13.getScore();
        cn.edu.gtiit.game2048.Board board21 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean22 = board21.addRandomTile();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board(board21);
        int int24 = board21.getScore();
        int int25 = board21.getSize();
        int int26 = board21.getMaxValue();
        cn.edu.gtiit.game2048.Board board29 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean30 = board29.moveLeft();
        int int31 = board29.getScore();
        boolean boolean32 = board29.moveRight();
        boolean boolean33 = board21.equals((java.lang.Object) board29);
        boolean boolean34 = board13.equals((java.lang.Object) board21);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean35 = board2.equals((java.lang.Object) boolean34);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 35 + "'", int25 == 35);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 2 + "'", int26 == 2);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        boolean boolean11 = board9.addRandomTile();
        boolean boolean12 = board9.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.hasEmptyCells();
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
        boolean boolean25 = cell12.equals((java.lang.Object) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, 1073741824, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 1073741824) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        java.lang.String str14 = position12.toString();
        int int15 = position12.col();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "(1073741824, 97)" + "'", str14, "(1073741824, 97)");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 97 + "'", int15 == 97);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        int int12 = board11.getMaxValue();
        int int13 = board11.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean14 = cell9.equals((java.lang.Object) direction13);
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean18 = cell9.equals((java.lang.Object) position17);
        int int19 = cell9.getValue();
        boolean boolean20 = position2.equals((java.lang.Object) cell9);
        int int21 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + direction13 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction13.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveLeft();
        boolean boolean6 = board4.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean9 = board8.addRandomTile();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board8);
        boolean boolean11 = board8.isFull();
        boolean boolean12 = board8.moveUp();
        boolean boolean13 = board8.moveUp();
        int int14 = board8.getScore();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board8);
        int int16 = board15.getSize();
        boolean boolean17 = board15.moveRight();
        boolean boolean18 = board15.isLosingBoard();
        int int19 = board15.getMaxValue();
        boolean boolean20 = board2.equals((java.lang.Object) board15);
        boolean boolean21 = board2.moveRight();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 35 + "'", int16 == 35);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.addRandomTile();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        java.lang.String str5 = board2.toString();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n" + "'", str5, "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        int int12 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int13 = position12.col();
        int int14 = position12.col();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell16.canMergeWith(cell20);
        java.lang.Object obj24 = null;
        boolean boolean25 = cell20.equals(obj24);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        int int31 = cell27.getValue();
        boolean boolean32 = cell20.canMergeWith(cell27);
        boolean boolean33 = position12.equals((java.lang.Object) boolean32);
        int int34 = position12.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean35 = board2.equals((java.lang.Object) position12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 35 + "'", int34 == 35);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.addRandomTile();
        boolean boolean12 = board2.moveLeft();
        boolean boolean13 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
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
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean23 = cell15.canMergeWith(cell22);
        int int24 = cell15.getValue();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell26.canMergeWith(cell29);
        java.lang.String str33 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell38.canMergeWith(cell42);
        java.lang.Object obj46 = null;
        boolean boolean47 = cell42.equals(obj46);
        boolean boolean48 = cell35.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell49 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean50 = cell42.equals((java.lang.Object) cell49);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell52.canMergeWith(cell54);
        int int58 = cell54.getValue();
        boolean boolean59 = cell49.canMergeWith(cell54);
        boolean boolean60 = cell26.canMergeWith(cell49);
        boolean boolean61 = cell15.canMergeWith(cell49);
        int int62 = cell15.getValue();
        boolean boolean63 = cell1.canMergeWith(cell15);
        java.lang.String str64 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean13 = board12.moveDown();
        int int14 = board12.getScore();
        boolean boolean15 = board12.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean17 = board2.equals((java.lang.Object) board12);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int3 = board2.getMaxValue();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.row();
        int int4 = position2.row();
        int int5 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        java.lang.String str7 = position2.toString();
        java.lang.String str8 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 52);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 0);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.hasEmptyCells();
        int int10 = board2.getScore();
        boolean boolean11 = board2.isLosingBoard();
        int int12 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        java.lang.Object obj7 = null;
        boolean boolean8 = position2.equals(obj7);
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
        cn.edu.gtiit.game2048.Cell cell26 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean27 = cell19.canMergeWith(cell26);
        boolean boolean28 = cell19.isEmpty();
        boolean boolean29 = position2.equals((java.lang.Object) cell19);
        java.lang.String str30 = cell19.toString();
        java.lang.String str31 = cell19.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean12 = position10.equals((java.lang.Object) (-1.0d));
        int int13 = position10.col();
        int int14 = position10.row();
        java.lang.String str15 = position10.toString();
        int int16 = position10.col();
        int int17 = position10.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board2.equals((java.lang.Object) position10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(35, 10)" + "'", str15, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 10 + "'", int17 == 10);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.addRandomTile();
        int int6 = board4.getScore();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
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
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        java.lang.String str14 = cell10.toString();
        java.lang.String str15 = cell10.toString();
        boolean boolean16 = cell4.canMergeWith(cell10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell1.equals((java.lang.Object) cell10);
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean20 = position18.equals((java.lang.Object) (-1.0d));
        int int21 = position18.col();
        int int22 = position18.row();
        int int23 = position18.col();
        boolean boolean25 = position18.equals((java.lang.Object) (byte) -1);
        boolean boolean26 = cell1.equals((java.lang.Object) position18);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 35 + "'", int22 == 35);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 10 + "'", int23 == 10);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getSize();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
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
        boolean boolean23 = cell10.equals((java.lang.Object) (short) 0);
        int int24 = cell10.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1, 52, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board4.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(32);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str10 = position9.toString();
        int int11 = position9.row();
        boolean boolean12 = cell4.equals((java.lang.Object) position9);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = cell1.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "32" + "'", str2, "32");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 0)" + "'", str10, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) (short) -1);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(2048, -1)" + "'", str4, "(2048, -1)");
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveDown();
        boolean boolean14 = board10.moveRight();
        int int15 = board10.getScore();
        int int16 = board10.getSize();
        boolean boolean17 = board10.isWinningBoard();
        boolean boolean18 = board2.equals((java.lang.Object) board10);
        boolean boolean19 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = cell18.equals((java.lang.Object) direction20);
        java.lang.String str22 = cell18.toString();
        java.lang.String str23 = cell18.toString();
        int int24 = cell18.getValue();
        java.lang.String str25 = cell18.toString();
        boolean boolean26 = cell2.canMergeWith(cell18);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        int int17 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.Class<?> wildcardClass31 = direction29.getClass();
        boolean boolean32 = cell20.equals((java.lang.Object) direction29);
        boolean boolean33 = cell18.canMergeWith(cell20);
        boolean boolean34 = cell20.isEmpty();
        int int35 = cell20.getValue();
        boolean boolean36 = cell2.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell38.canMergeWith(cell41);
        java.lang.String str45 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell50.canMergeWith(cell54);
        java.lang.Object obj58 = null;
        boolean boolean59 = cell54.equals(obj58);
        boolean boolean60 = cell47.canMergeWith(cell54);
        cn.edu.gtiit.game2048.Cell cell61 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean62 = cell54.equals((java.lang.Object) cell61);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell66.equals((java.lang.Object) (-1L));
        boolean boolean69 = cell64.canMergeWith(cell66);
        int int70 = cell66.getValue();
        boolean boolean71 = cell61.canMergeWith(cell66);
        boolean boolean72 = cell38.canMergeWith(cell61);
        java.lang.String str73 = cell61.toString();
        boolean boolean74 = cell20.canMergeWith(cell61);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(wildcardClass31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + int70 + "' != '" + 0 + "'", int70 == 0);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        boolean boolean10 = board2.moveDown();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        int int17 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.Class<?> wildcardClass31 = direction29.getClass();
        boolean boolean32 = cell20.equals((java.lang.Object) direction29);
        boolean boolean33 = cell18.canMergeWith(cell20);
        boolean boolean34 = cell20.isEmpty();
        int int35 = cell20.getValue();
        boolean boolean36 = cell2.canMergeWith(cell20);
        int int37 = cell2.getValue();
        java.lang.String str38 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        boolean boolean47 = cell40.canMergeWith(cell44);
        boolean boolean49 = cell44.equals((java.lang.Object) 100.0f);
        java.lang.String str50 = cell44.toString();
        boolean boolean51 = cell44.isEmpty();
        boolean boolean52 = cell44.isEmpty();
        boolean boolean53 = cell2.canMergeWith(cell44);
        boolean boolean54 = cell44.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(wildcardClass31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell9.canMergeWith(cell13);
        java.lang.Object obj17 = null;
        boolean boolean18 = cell13.equals(obj17);
        boolean boolean19 = cell6.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = board2.equals((java.lang.Object) boolean19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        java.lang.String str5 = board2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean11 = cell8.equals((java.lang.Object) direction10);
        java.lang.Class<?> wildcardClass12 = direction10.getClass();
        boolean boolean13 = cell1.equals((java.lang.Object) direction10);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        boolean boolean23 = cell1.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str26 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell25.canMergeWith(cell28);
        boolean boolean32 = cell1.canMergeWith(cell25);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        int int16 = cell12.getValue();
        boolean boolean17 = cell5.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell26.equals(obj30);
        boolean boolean32 = cell19.canMergeWith(cell26);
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
        boolean boolean51 = cell38.equals((java.lang.Object) (short) 0);
        boolean boolean52 = cell19.canMergeWith(cell38);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position59 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str60 = position59.toString();
        int int61 = position59.row();
        boolean boolean62 = cell54.equals((java.lang.Object) position59);
        boolean boolean63 = cell19.canMergeWith(cell54);
        boolean boolean64 = cell12.canMergeWith(cell19);
        int int65 = cell12.getValue();
        java.lang.String str66 = cell12.toString();
        boolean boolean67 = cell12.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "(35, 0)" + "'", str60, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 35 + "'", int61 == 35);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.addRandomTile();
        boolean boolean12 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int16 = board15.getScore();
        int int17 = board15.getMaxValue();
        boolean boolean18 = board15.isLosingBoard();
        boolean boolean19 = board15.isWinningBoard();
        boolean boolean20 = board15.moveRight();
        boolean boolean21 = board2.equals((java.lang.Object) board15);
        int int22 = board2.getMaxValue();
        boolean boolean23 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 2 + "'", int17 == 2);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 2 + "'", int22 == 2);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.isLosingBoard();
        boolean boolean12 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getMaxValue();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        int int9 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveDown();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) 2048);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        java.lang.String str4 = cell1.toString();
        int int5 = cell1.getValue();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.Object obj17 = null;
        boolean boolean18 = cell13.equals(obj17);
        boolean boolean19 = cell13.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean23 = cell4.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str26 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell25.canMergeWith(cell28);
        java.lang.Object obj32 = null;
        boolean boolean33 = cell28.equals(obj32);
        int int34 = cell28.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell35 = cell4.mergeWith(cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        int int3 = board2.getSize();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        java.lang.String str7 = cell1.toString();
        boolean boolean8 = cell1.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str4, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        boolean boolean8 = cell1.isEmpty();
        int int9 = cell1.getValue();
        java.lang.String str10 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1, (int) (short) 100, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveRight();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str4, "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell(32, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.isFull();
        boolean boolean13 = board2.moveDown();
        boolean boolean14 = board2.moveLeft();
        boolean boolean15 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean11 = cell4.equals((java.lang.Object) '4');
        int int12 = cell4.getValue();
        int int13 = cell4.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.isFull();
        boolean boolean7 = board5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position3 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int4 = position3.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position3.equals(obj5);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean10 = position3.equals((java.lang.Object) 1073741824);
        boolean boolean11 = cell0.equals((java.lang.Object) 1073741824);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell13.isEmpty();
        java.lang.String str17 = cell13.toString();
        int int18 = cell13.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell19 = cell0.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (short) 0);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        java.lang.String str14 = position12.toString();
        java.lang.String str15 = position12.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "(1073741824, 97)" + "'", str14, "(1073741824, 97)");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(1073741824, 97)" + "'", str15, "(1073741824, 97)");
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        java.lang.String str8 = board2.toString();
        java.lang.String str9 = board2.toString();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str9, "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.Object obj17 = null;
        boolean boolean18 = cell13.equals(obj17);
        boolean boolean19 = cell13.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell13);
        java.lang.String str21 = cell4.toString();
        java.lang.String str22 = cell4.toString();
        boolean boolean23 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position26 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int27 = position26.col();
        java.lang.Object obj28 = null;
        boolean boolean29 = position26.equals(obj28);
        java.lang.String str30 = position26.toString();
        int int31 = position26.col();
        int int32 = position26.col();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        boolean boolean40 = cell34.canMergeWith(cell37);
        java.lang.String str41 = cell34.toString();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell46.canMergeWith(cell50);
        java.lang.Object obj54 = null;
        boolean boolean55 = cell50.equals(obj54);
        boolean boolean56 = cell43.canMergeWith(cell50);
        cn.edu.gtiit.game2048.Cell cell57 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean58 = cell50.equals((java.lang.Object) cell57);
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean64 = cell62.equals((java.lang.Object) (-1L));
        boolean boolean65 = cell60.canMergeWith(cell62);
        int int66 = cell62.getValue();
        boolean boolean67 = cell57.canMergeWith(cell62);
        boolean boolean68 = cell34.canMergeWith(cell57);
        java.lang.String str69 = cell57.toString();
        cn.edu.gtiit.game2048.Cell cell71 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str72 = cell71.toString();
        boolean boolean73 = cell71.isEmpty();
        java.lang.String str74 = cell71.toString();
        boolean boolean75 = cell71.isEmpty();
        boolean boolean76 = cell57.equals((java.lang.Object) cell71);
        boolean boolean77 = position26.equals((java.lang.Object) cell57);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell78 = cell4.mergeWith(cell57);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 10 + "'", int27 == 10);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "(35, 10)" + "'", str30, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 10 + "'", int31 == 10);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 10 + "'", int32 == 10);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "." + "'", str72, ".");
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        java.lang.Object obj9 = null;
        boolean boolean10 = cell5.equals(obj9);
        java.lang.String str11 = cell5.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        java.lang.Object obj7 = null;
        boolean boolean8 = position2.equals(obj7);
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(97, (long) (byte) 10);
        int int3 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        boolean boolean11 = board9.moveDown();
        boolean boolean12 = board9.moveUp();
        boolean boolean13 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean14 = board13.addRandomTile();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean16 = board13.isFull();
        boolean boolean17 = board13.moveUp();
        int int18 = board13.getScore();
        boolean boolean19 = board13.moveLeft();
        cn.edu.gtiit.game2048.Board board20 = new cn.edu.gtiit.game2048.Board(board13);
        boolean boolean21 = board2.equals((java.lang.Object) board20);
        int int22 = board20.getMaxValue();
        boolean boolean23 = board20.isFull();
        boolean boolean24 = board20.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (short) 10);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int11 = board10.getMaxValue();
        boolean boolean12 = board10.isLosingBoard();
        java.lang.String str13 = board10.toString();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str18 = board17.toString();
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean20 = board19.addRandomTile();
        boolean boolean21 = board19.moveDown();
        boolean boolean22 = board19.moveDown();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board(board19);
        boolean boolean24 = board10.equals((java.lang.Object) board23);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 0\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |      |\n+------+------+------+\n" + "'", str13, "Score: 0\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |      |\n+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str18, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(2048);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) ' ');
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(100, 32)" + "'", str4, "(100, 32)");
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveLeft();
        int int12 = board2.getSize();
        boolean boolean13 = board2.moveLeft();
        boolean boolean14 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(97, (long) 97);
        int int3 = board2.getMaxValue();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        int int35 = cell20.getValue();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell37.canMergeWith(cell40);
        java.lang.String str44 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell46.canMergeWith(cell50);
        boolean boolean55 = cell46.equals((java.lang.Object) (byte) 100);
        java.lang.String str56 = cell46.toString();
        java.lang.String str57 = cell46.toString();
        boolean boolean58 = cell46.isEmpty();
        boolean boolean59 = cell37.canMergeWith(cell46);
        boolean boolean60 = cell37.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell61 = cell20.mergeWith(cell37);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean9 = position7.equals((java.lang.Object) (-1.0d));
        int int10 = position7.col();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean12 = position7.equals((java.lang.Object) direction11);
        boolean boolean13 = position2.equals((java.lang.Object) position7);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.moveLeft();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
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
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean18 = cell10.canMergeWith(cell17);
        int int19 = cell10.getValue();
        java.lang.String str20 = cell10.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell16.canMergeWith(cell19);
        java.lang.Object obj23 = null;
        boolean boolean24 = cell19.equals(obj23);
        int int25 = cell19.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(3, 10, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (3, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 32);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean6 = board5.isFull();
        boolean boolean7 = board5.moveDown();
        boolean boolean8 = board5.moveRight();
        int int9 = board5.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board5);
        boolean boolean11 = board2.equals((java.lang.Object) board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.moveDown();
        boolean boolean13 = board2.moveDown();
        boolean boolean14 = board2.isLosingBoard();
        boolean boolean15 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str42 = position41.toString();
        int int43 = position41.row();
        boolean boolean44 = cell36.equals((java.lang.Object) position41);
        boolean boolean45 = cell1.canMergeWith(cell36);
        int int46 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell47 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell48 = cell1.mergeWith(cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(35, 0)" + "'", str42, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 35 + "'", int43 == 35);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) (short) 100);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str11 = position10.toString();
        int int12 = position10.row();
        boolean boolean13 = cell1.equals((java.lang.Object) int12);
        boolean boolean14 = cell1.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.isFull();
        java.lang.String str13 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n" + "'", str13, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|      |     4|\n+------+------+\n");
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell12.canMergeWith(cell16);
        java.lang.Object obj20 = null;
        boolean boolean21 = cell16.equals(obj20);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Board.Direction direction25 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean26 = cell23.equals((java.lang.Object) direction25);
        int int27 = cell23.getValue();
        boolean boolean28 = cell16.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        boolean boolean40 = cell33.canMergeWith(cell37);
        java.lang.Object obj41 = null;
        boolean boolean42 = cell37.equals(obj41);
        boolean boolean43 = cell30.canMergeWith(cell37);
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
        boolean boolean62 = cell49.equals((java.lang.Object) (short) 0);
        boolean boolean63 = cell30.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position70 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str71 = position70.toString();
        int int72 = position70.row();
        boolean boolean73 = cell65.equals((java.lang.Object) position70);
        boolean boolean74 = cell30.canMergeWith(cell65);
        boolean boolean75 = cell23.canMergeWith(cell30);
        int int76 = cell23.getValue();
        java.lang.String str77 = cell23.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean78 = board2.equals((java.lang.Object) str77);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + direction25 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction25.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "(35, 0)" + "'", str71, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 35 + "'", int72 == 35);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean12 = board9.addRandomTile();
        boolean boolean13 = board9.moveUp();
        boolean boolean14 = board9.moveDown();
        boolean boolean15 = board9.isWinningBoard();
        boolean boolean16 = board2.equals((java.lang.Object) board9);
        boolean boolean17 = board9.isLosingBoard();
        boolean boolean18 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        int int7 = board6.getMaxValue();
        boolean boolean8 = board6.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) 52);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getMaxValue();
        int int6 = board2.getMaxValue();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (short) 10, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell12.canMergeWith(cell16);
        java.lang.Object obj20 = null;
        boolean boolean21 = cell16.equals(obj20);
        boolean boolean22 = cell9.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean24 = cell16.equals((java.lang.Object) cell23);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Board.Direction direction28 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean29 = cell26.equals((java.lang.Object) direction28);
        java.lang.String str30 = cell26.toString();
        boolean boolean31 = cell26.isEmpty();
        boolean boolean32 = cell16.canMergeWith(cell26);
        java.lang.String str33 = cell26.toString();
        int int34 = cell26.getValue();
        boolean boolean35 = cell3.canMergeWith(cell26);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + direction28 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction28.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (-1));
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) ' ');
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean16 = cell8.equals((java.lang.Object) cell15);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell((int) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position21 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position24 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        int int25 = position24.row();
        boolean boolean26 = position21.equals((java.lang.Object) int25);
        boolean boolean27 = cell18.equals((java.lang.Object) boolean26);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell15.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 52 + "'", int25 == 52);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        boolean boolean11 = board9.addRandomTile();
        int int12 = board9.getMaxValue();
        boolean boolean13 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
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
        cn.edu.gtiit.game2048.Cell cell22 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean23 = cell15.canMergeWith(cell22);
        int int24 = cell15.getValue();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell26.canMergeWith(cell29);
        java.lang.String str33 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell38.canMergeWith(cell42);
        java.lang.Object obj46 = null;
        boolean boolean47 = cell42.equals(obj46);
        boolean boolean48 = cell35.canMergeWith(cell42);
        cn.edu.gtiit.game2048.Cell cell49 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean50 = cell42.equals((java.lang.Object) cell49);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell52.canMergeWith(cell54);
        int int58 = cell54.getValue();
        boolean boolean59 = cell49.canMergeWith(cell54);
        boolean boolean60 = cell26.canMergeWith(cell49);
        boolean boolean61 = cell15.canMergeWith(cell49);
        int int62 = cell15.getValue();
        boolean boolean63 = cell1.canMergeWith(cell15);
        boolean boolean64 = cell1.isEmpty();
        java.lang.String str65 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell21.canMergeWith(cell24);
        java.lang.String str28 = cell24.toString();
        boolean boolean29 = cell17.canMergeWith(cell24);
        boolean boolean30 = cell0.canMergeWith(cell24);
        boolean boolean31 = cell0.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell33.canMergeWith(cell36);
        boolean boolean40 = cell33.isEmpty();
        boolean boolean41 = cell0.equals((java.lang.Object) cell33);
        cn.edu.gtiit.game2048.Board.Position position44 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) ' ');
        java.lang.String str45 = position44.toString();
        boolean boolean46 = cell0.equals((java.lang.Object) position44);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "(2048, 32)" + "'", str45, "(2048, 32)");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.addRandomTile();
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) -1, (int) '4');
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getMaxValue();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveRight();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (-1));
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, -1)" + "'", str3, "(97, -1)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(97, -1)" + "'", str6, "(97, -1)");
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean13 = board12.addRandomTile();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board12);
        boolean boolean15 = board2.equals((java.lang.Object) board14);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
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
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell10.canMergeWith(cell14);
        boolean boolean19 = cell10.equals((java.lang.Object) (byte) 100);
        java.lang.String str20 = cell10.toString();
        java.lang.String str21 = cell10.toString();
        boolean boolean22 = cell10.isEmpty();
        boolean boolean23 = cell1.canMergeWith(cell10);
        boolean boolean24 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell26.canMergeWith(cell29);
        java.lang.String str33 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str36 = cell35.toString();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell35.canMergeWith(cell38);
        java.lang.Object obj42 = null;
        boolean boolean43 = cell38.equals(obj42);
        boolean boolean44 = cell38.isEmpty();
        boolean boolean45 = cell29.canMergeWith(cell38);
        java.lang.String str46 = cell29.toString();
        java.lang.String str47 = cell29.toString();
        boolean boolean48 = cell1.canMergeWith(cell29);
        int int49 = cell29.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.String str7 = cell3.toString();
        java.lang.String str8 = cell3.toString();
        int int9 = cell3.getValue();
        int int10 = cell3.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.String str7 = cell1.toString();
        int int8 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.hasEmptyCells();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isLosingBoard();
        boolean boolean8 = board6.moveRight();
        int int9 = board6.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean2 = cell1.isEmpty();
        java.lang.Object obj3 = null;
        boolean boolean4 = cell1.equals(obj3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(97, (long) 10);
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean16 = cell8.equals((java.lang.Object) cell15);
        boolean boolean17 = cell15.isEmpty();
        cn.edu.gtiit.game2048.Board.Position position20 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int21 = position20.col();
        java.lang.Object obj22 = null;
        boolean boolean23 = position20.equals(obj22);
        cn.edu.gtiit.game2048.Board.Position position26 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean27 = position20.equals((java.lang.Object) 1073741824);
        java.lang.String str28 = position20.toString();
        java.lang.String str29 = position20.toString();
        boolean boolean30 = cell15.equals((java.lang.Object) str29);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "(35, 10)" + "'", str28, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "(35, 10)" + "'", str29, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveUp();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str42 = position41.toString();
        int int43 = position41.row();
        boolean boolean44 = cell36.equals((java.lang.Object) position41);
        boolean boolean45 = cell1.canMergeWith(cell36);
        int int46 = cell1.getValue();
        boolean boolean47 = cell1.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(35, 0)" + "'", str42, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 35 + "'", int43 == 35);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean18 = cell13.equals((java.lang.Object) direction17);
        cn.edu.gtiit.game2048.Board.Position position21 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean22 = cell13.equals((java.lang.Object) position21);
        int int23 = cell13.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell24 = cell4.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isFull();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board10);
        int int13 = board10.getScore();
        int int14 = board10.getSize();
        int int15 = board10.getMaxValue();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean19 = board18.moveLeft();
        int int20 = board18.getScore();
        boolean boolean21 = board18.moveRight();
        boolean boolean22 = board10.equals((java.lang.Object) board18);
        boolean boolean23 = board18.isWinningBoard();
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean27 = board26.addRandomTile();
        cn.edu.gtiit.game2048.Board board28 = new cn.edu.gtiit.game2048.Board(board26);
        boolean boolean29 = board26.isFull();
        boolean boolean30 = board26.moveUp();
        int int31 = board26.getScore();
        boolean boolean32 = board26.moveLeft();
        boolean boolean33 = board18.equals((java.lang.Object) board26);
        boolean boolean34 = board2.equals((java.lang.Object) board18);
        int int35 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2 + "'", int15 == 2);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 52 + "'", int35 == 52);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell13.canMergeWith(cell16);
        java.lang.String str20 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        boolean boolean31 = cell22.equals((java.lang.Object) (byte) 100);
        java.lang.String str32 = cell22.toString();
        java.lang.String str33 = cell22.toString();
        boolean boolean34 = cell22.isEmpty();
        boolean boolean35 = cell13.canMergeWith(cell22);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, 10, cell22);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(32, (long) 52);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, 1);
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test735");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (short) 10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test736");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test737");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.moveDown();
        boolean boolean10 = board8.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test738");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.addRandomTile();
        java.lang.String str7 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test739");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, (int) (byte) 1);
        cn.edu.gtiit.game2048.Cell cell3 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int7 = position6.col();
        java.lang.Object obj8 = null;
        boolean boolean9 = position6.equals(obj8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = position6.equals((java.lang.Object) 1073741824);
        boolean boolean14 = cell3.equals((java.lang.Object) 1073741824);
        int int15 = cell3.getValue();
        boolean boolean16 = position2.equals((java.lang.Object) cell3);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test740");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        int int6 = position2.col();
        int int7 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test741");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) -1);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test742");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, (int) '4');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 52)" + "'", str3, "(35, 52)");
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test743");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(97, (int) (short) 100);
        int int3 = position2.col();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test744");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test745");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test746");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        java.lang.String str8 = cell3.toString();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test747");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean7 = board6.addRandomTile();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board6);
        int int9 = board6.getMaxValue();
        boolean boolean10 = board2.equals((java.lang.Object) board6);
        boolean boolean11 = board2.addRandomTile();
        boolean boolean12 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test748");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        int int8 = position2.col();
        int int9 = position2.col();
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        int int12 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test749");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 10);
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test750");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test751");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean8 = board7.isLosingBoard();
        boolean boolean9 = board2.equals((java.lang.Object) board7);
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int15 = board14.getScore();
        boolean boolean16 = board14.moveUp();
        boolean boolean17 = board14.moveDown();
        boolean boolean18 = board14.moveRight();
        int int19 = board14.getScore();
        int int20 = board14.getSize();
        boolean boolean21 = board14.isLosingBoard();
        boolean boolean22 = board14.moveUp();
        cn.edu.gtiit.game2048.Board board23 = new cn.edu.gtiit.game2048.Board(board14);
        int int24 = board14.getMaxValue();
        boolean boolean25 = board2.equals((java.lang.Object) board14);
        boolean boolean26 = board2.hasEmptyCells();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 2 + "'", int20 == 2);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 2 + "'", int24 == 2);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test752");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell7 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.String str13 = cell9.toString();
        boolean boolean14 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean19 = cell16.equals((java.lang.Object) direction18);
        java.lang.Class<?> wildcardClass20 = direction18.getClass();
        boolean boolean21 = cell9.equals((java.lang.Object) direction18);
        boolean boolean22 = cell7.canMergeWith(cell9);
        boolean boolean23 = cell9.isEmpty();
        int int24 = cell9.getValue();
        cn.edu.gtiit.game2048.Cell cell25 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.String str31 = cell27.toString();
        boolean boolean32 = cell27.isEmpty();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str35 = cell34.toString();
        cn.edu.gtiit.game2048.Board.Direction direction36 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean37 = cell34.equals((java.lang.Object) direction36);
        java.lang.Class<?> wildcardClass38 = direction36.getClass();
        boolean boolean39 = cell27.equals((java.lang.Object) direction36);
        boolean boolean40 = cell25.canMergeWith(cell27);
        boolean boolean41 = cell27.isEmpty();
        int int42 = cell27.getValue();
        boolean boolean43 = cell9.canMergeWith(cell27);
        int int44 = cell9.getValue();
        boolean boolean45 = position2.equals((java.lang.Object) cell9);
        boolean boolean46 = cell9.isEmpty();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 0)" + "'", str3, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(10, 0)" + "'", str4, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(10, 0)" + "'", str5, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(10, 0)" + "'", str6, "(10, 0)");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + direction18 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction18.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(wildcardClass20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + direction36 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction36.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(wildcardClass38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
    }

    @Test
    public void test753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test753");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), 1);
    }

    @Test
    public void test754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test754");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str42 = position41.toString();
        int int43 = position41.row();
        boolean boolean44 = cell36.equals((java.lang.Object) position41);
        boolean boolean45 = cell1.canMergeWith(cell36);
        int int46 = cell1.getValue();
        java.lang.String str47 = cell1.toString();
        java.lang.String str48 = cell1.toString();
        java.lang.String str49 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(35, 0)" + "'", str42, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 35 + "'", int43 == 35);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
    }

    @Test
    public void test755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test755");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test756");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test757");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, 32);
    }

    @Test
    public void test758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test758");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 32);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
    }

    @Test
    public void test759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test759");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.moveDown();
        boolean boolean12 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test760");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((-1), 0, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test761");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(35, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 4) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test762");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveDown();
        boolean boolean7 = board5.moveLeft();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test763");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getMaxValue();
        int int6 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test764");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell((int) (byte) 0, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 52) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test765");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, (int) (short) 1);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test766");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        int int17 = cell2.getValue();
        cn.edu.gtiit.game2048.Cell cell18 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        java.lang.String str24 = cell20.toString();
        boolean boolean25 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Board.Direction direction29 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean30 = cell27.equals((java.lang.Object) direction29);
        java.lang.Class<?> wildcardClass31 = direction29.getClass();
        boolean boolean32 = cell20.equals((java.lang.Object) direction29);
        boolean boolean33 = cell18.canMergeWith(cell20);
        boolean boolean34 = cell20.isEmpty();
        int int35 = cell20.getValue();
        boolean boolean36 = cell2.canMergeWith(cell20);
        int int37 = cell2.getValue();
        java.lang.String str38 = cell2.toString();
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        boolean boolean47 = cell40.canMergeWith(cell44);
        boolean boolean49 = cell44.equals((java.lang.Object) 100.0f);
        java.lang.String str50 = cell44.toString();
        boolean boolean51 = cell44.isEmpty();
        boolean boolean52 = cell44.isEmpty();
        boolean boolean53 = cell2.canMergeWith(cell44);
        int int54 = cell2.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + direction29 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction29.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(wildcardClass31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
    }

    @Test
    public void test767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test767");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean11 = cell4.equals((java.lang.Object) '4');
        int int12 = cell4.getValue();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell((int) ' ');
        boolean boolean15 = cell4.canMergeWith(cell14);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test768");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test769");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test770");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
        boolean boolean9 = cell1.equals((java.lang.Object) 1L);
        java.lang.String str10 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        java.lang.String str17 = cell12.toString();
        int int18 = cell12.getValue();
        java.lang.String str19 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        java.lang.Object obj29 = null;
        boolean boolean30 = cell25.equals(obj29);
        boolean boolean31 = cell12.canMergeWith(cell25);
        boolean boolean32 = cell1.canMergeWith(cell12);
        boolean boolean33 = cell12.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test771");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (short) 1);
        int int3 = position2.col();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell17.canMergeWith(cell21);
        java.lang.Object obj25 = null;
        boolean boolean26 = cell21.equals(obj25);
        boolean boolean27 = cell14.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean29 = cell21.equals((java.lang.Object) cell28);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell31.canMergeWith(cell33);
        int int37 = cell33.getValue();
        boolean boolean38 = cell28.canMergeWith(cell33);
        boolean boolean39 = cell5.canMergeWith(cell28);
        java.lang.String str40 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str43 = cell42.toString();
        boolean boolean44 = cell42.isEmpty();
        java.lang.String str45 = cell42.toString();
        boolean boolean46 = cell42.isEmpty();
        boolean boolean47 = cell28.equals((java.lang.Object) cell42);
        boolean boolean48 = position2.equals((java.lang.Object) boolean47);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test772");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test773");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(97, 10);
        int int3 = position2.col();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test774");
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
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean18 = cell10.canMergeWith(cell17);
        java.lang.String str19 = cell17.toString();
        boolean boolean20 = cell17.isEmpty();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Board.Direction direction24 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean25 = cell22.equals((java.lang.Object) direction24);
        java.lang.String str26 = cell22.toString();
        boolean boolean27 = cell22.isEmpty();
        boolean boolean28 = cell22.isEmpty();
        boolean boolean29 = cell17.canMergeWith(cell22);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + direction24 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction24.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test775");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.moveLeft();
        int int12 = board2.getSize();
        boolean boolean13 = board2.moveLeft();
        java.lang.String str14 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n" + "'", str14, "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test776");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) '#');
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test777");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test778");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        int int8 = position2.col();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.String str17 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell26.equals(obj30);
        boolean boolean32 = cell19.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean34 = cell26.equals((java.lang.Object) cell33);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell36.canMergeWith(cell38);
        int int42 = cell38.getValue();
        boolean boolean43 = cell33.canMergeWith(cell38);
        boolean boolean44 = cell10.canMergeWith(cell33);
        java.lang.String str45 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell47.isEmpty();
        java.lang.String str50 = cell47.toString();
        boolean boolean51 = cell47.isEmpty();
        boolean boolean52 = cell33.equals((java.lang.Object) cell47);
        boolean boolean53 = position2.equals((java.lang.Object) cell33);
        cn.edu.gtiit.game2048.Board.Position position56 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (-1));
        java.lang.String str57 = position56.toString();
        int int58 = position56.row();
        int int59 = position56.col();
        int int60 = position56.col();
        boolean boolean61 = position2.equals((java.lang.Object) position56);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "(97, -1)" + "'", str57, "(97, -1)");
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 97 + "'", int58 == 97);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + (-1) + "'", int59 == (-1));
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + (-1) + "'", int60 == (-1));
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
    }

    @Test
    public void test779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test779");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test780");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        java.lang.String str4 = cell1.toString();
        boolean boolean5 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test781");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test782");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell7.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell16.canMergeWith(cell18);
        boolean boolean22 = cell11.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell23 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean24 = cell16.canMergeWith(cell23);
        boolean boolean25 = cell16.isEmpty();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell27.canMergeWith(cell31);
        java.lang.Object obj35 = null;
        boolean boolean36 = cell31.equals(obj35);
        boolean boolean37 = cell16.canMergeWith(cell31);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(10, (int) (short) 100, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test783");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
        boolean boolean9 = cell1.equals((java.lang.Object) 1L);
        java.lang.String str10 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        java.lang.String str17 = cell12.toString();
        int int18 = cell12.getValue();
        java.lang.String str19 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        java.lang.Object obj29 = null;
        boolean boolean30 = cell25.equals(obj29);
        boolean boolean31 = cell12.canMergeWith(cell25);
        boolean boolean32 = cell1.canMergeWith(cell12);
        boolean boolean33 = cell1.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test784");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        java.lang.String str8 = board2.toString();
        java.lang.String str9 = board2.toString();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str9, "Score: 4\n+------+------+\n|     2|     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test785");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) (byte) 0);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(1, 0)" + "'", str4, "(1, 0)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test786");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell5.canMergeWith(cell9);
        java.lang.Class<?> wildcardClass13 = cell5.getClass();
        boolean boolean14 = position2.equals((java.lang.Object) wildcardClass13);
        int int15 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test787");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        java.lang.String str8 = board2.toString();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test788");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean11 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test789");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test790");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test791");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 3 + "'", int5 == 3);
    }

    @Test
    public void test792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test792");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (short) 1, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test793");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.moveLeft();
        int int12 = board10.getScore();
        boolean boolean13 = board10.moveRight();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        boolean boolean15 = board10.isWinningBoard();
        int int16 = board10.getSize();
        boolean boolean17 = board10.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell20 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Board.Direction direction24 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean25 = cell22.equals((java.lang.Object) direction24);
        java.lang.String str26 = cell22.toString();
        boolean boolean27 = cell22.isEmpty();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Board.Direction direction31 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean32 = cell29.equals((java.lang.Object) direction31);
        java.lang.Class<?> wildcardClass33 = direction31.getClass();
        boolean boolean34 = cell22.equals((java.lang.Object) direction31);
        boolean boolean35 = cell20.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell37.canMergeWith(cell40);
        java.lang.String str44 = cell40.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell46.canMergeWith(cell49);
        java.lang.Object obj53 = null;
        boolean boolean54 = cell49.equals(obj53);
        boolean boolean55 = cell49.isEmpty();
        boolean boolean56 = cell40.canMergeWith(cell49);
        boolean boolean57 = cell20.canMergeWith(cell40);
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell((int) (byte) 0, (int) '4', cell40);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 35 + "'", int16 == 35);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + direction24 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction24.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + direction31 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction31.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(wildcardClass33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
    }

    @Test
    public void test794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test794");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        int int8 = position2.col();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.String str17 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell26.equals(obj30);
        boolean boolean32 = cell19.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell33 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean34 = cell26.equals((java.lang.Object) cell33);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell36.canMergeWith(cell38);
        int int42 = cell38.getValue();
        boolean boolean43 = cell33.canMergeWith(cell38);
        boolean boolean44 = cell10.canMergeWith(cell33);
        java.lang.String str45 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell47.isEmpty();
        java.lang.String str50 = cell47.toString();
        boolean boolean51 = cell47.isEmpty();
        boolean boolean52 = cell33.equals((java.lang.Object) cell47);
        boolean boolean53 = position2.equals((java.lang.Object) cell33);
        int int54 = cell33.getValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
    }

    @Test
    public void test795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test795");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 32);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
    }

    @Test
    public void test796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test796");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 1);
    }

    @Test
    public void test797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test797");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean12 = board11.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test798");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test799");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int3 = position2.col();
        int int4 = position2.col();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test800");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test801");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.moveLeft();
        int int12 = board10.getScore();
        boolean boolean13 = board10.moveRight();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        boolean boolean15 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test802");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test803");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test804");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        int int9 = board2.getSize();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test805");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getScore();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test806");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        int int9 = board2.getSize();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test807");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        java.lang.String str11 = position10.toString();
        int int12 = position10.row();
        boolean boolean13 = cell3.equals((java.lang.Object) int12);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        java.lang.String str18 = cell15.toString();
        int int19 = cell15.getValue();
        boolean boolean20 = cell15.isEmpty();
        boolean boolean21 = cell3.canMergeWith(cell15);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(10, 0)" + "'", str11, "(10, 0)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test808");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean16 = cell8.equals((java.lang.Object) cell15);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = cell18.equals((java.lang.Object) direction20);
        java.lang.String str22 = cell18.toString();
        boolean boolean23 = cell18.isEmpty();
        boolean boolean24 = cell8.canMergeWith(cell18);
        int int25 = cell8.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
    }

    @Test
    public void test809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test809");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.moveLeft();
        int int12 = board10.getScore();
        boolean boolean13 = board10.moveRight();
        boolean boolean14 = board2.equals((java.lang.Object) board10);
        boolean boolean15 = board10.isWinningBoard();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean17 = board10.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test810");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test811");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 35);
    }

    @Test
    public void test812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test812");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test813");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test814");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        boolean boolean11 = board9.addRandomTile();
        boolean boolean12 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test815");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test816");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
    }

    @Test
    public void test817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test817");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test818");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.Object obj17 = null;
        boolean boolean18 = cell13.equals(obj17);
        boolean boolean19 = cell13.isEmpty();
        boolean boolean20 = cell4.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell25.canMergeWith(cell29);
        java.lang.Object obj33 = null;
        boolean boolean34 = cell29.equals(obj33);
        boolean boolean35 = cell22.canMergeWith(cell29);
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
        boolean boolean54 = cell41.equals((java.lang.Object) (short) 0);
        boolean boolean55 = cell22.canMergeWith(cell41);
        boolean boolean56 = cell4.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell57 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str60 = cell59.toString();
        cn.edu.gtiit.game2048.Board.Direction direction61 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean62 = cell59.equals((java.lang.Object) direction61);
        java.lang.String str63 = cell59.toString();
        boolean boolean64 = cell59.isEmpty();
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str67 = cell66.toString();
        cn.edu.gtiit.game2048.Board.Direction direction68 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean69 = cell66.equals((java.lang.Object) direction68);
        java.lang.Class<?> wildcardClass70 = direction68.getClass();
        boolean boolean71 = cell59.equals((java.lang.Object) direction68);
        boolean boolean72 = cell57.canMergeWith(cell59);
        boolean boolean73 = cell59.isEmpty();
        int int74 = cell59.getValue();
        boolean boolean75 = cell4.canMergeWith(cell59);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + direction61 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction61.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + direction68 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction68.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertNotNull(wildcardClass70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 0 + "'", int74 == 0);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
    }

    @Test
    public void test819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test819");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isWinningBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test820");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) (short) 100);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test821");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
        boolean boolean9 = cell1.equals((java.lang.Object) 1L);
        java.lang.String str10 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        java.lang.String str17 = cell12.toString();
        int int18 = cell12.getValue();
        java.lang.String str19 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell21.canMergeWith(cell25);
        java.lang.Object obj29 = null;
        boolean boolean30 = cell25.equals(obj29);
        boolean boolean31 = cell12.canMergeWith(cell25);
        boolean boolean32 = cell1.canMergeWith(cell12);
        int int33 = cell12.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test822");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board9.getCell(52, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test823");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        int int3 = board2.getSize();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int7 = board6.getScore();
        int int8 = board6.getMaxValue();
        boolean boolean9 = board2.equals((java.lang.Object) board6);
        int int10 = board6.getMaxValue();
        boolean boolean11 = board6.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test824");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        java.lang.String str18 = cell12.toString();
        boolean boolean20 = cell12.equals((java.lang.Object) 1L);
        java.lang.String str21 = cell12.toString();
        boolean boolean22 = cell5.canMergeWith(cell12);
        boolean boolean23 = cell12.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test825");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell10.isEmpty();
        java.lang.String str16 = cell10.toString();
        boolean boolean18 = cell10.equals((java.lang.Object) 1L);
        java.lang.String str19 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Board.Direction direction23 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean24 = cell21.equals((java.lang.Object) direction23);
        java.lang.String str25 = cell21.toString();
        java.lang.String str26 = cell21.toString();
        int int27 = cell21.getValue();
        java.lang.String str28 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell30.canMergeWith(cell34);
        java.lang.Object obj38 = null;
        boolean boolean39 = cell34.equals(obj38);
        boolean boolean40 = cell21.canMergeWith(cell34);
        boolean boolean41 = cell10.canMergeWith(cell21);
        boolean boolean42 = cell1.canMergeWith(cell10);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + direction23 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction23.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test826");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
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
        boolean boolean33 = cell20.equals((java.lang.Object) (short) 0);
        boolean boolean34 = cell1.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str42 = position41.toString();
        int int43 = position41.row();
        boolean boolean44 = cell36.equals((java.lang.Object) position41);
        boolean boolean45 = cell1.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        boolean boolean53 = cell47.canMergeWith(cell50);
        java.lang.String str54 = cell47.toString();
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean62 = cell60.equals((java.lang.Object) (-1L));
        boolean boolean63 = cell56.canMergeWith(cell60);
        boolean boolean65 = cell56.equals((java.lang.Object) (byte) 100);
        java.lang.String str66 = cell56.toString();
        java.lang.String str67 = cell56.toString();
        boolean boolean68 = cell56.isEmpty();
        boolean boolean69 = cell47.canMergeWith(cell56);
        cn.edu.gtiit.game2048.Cell cell71 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean73 = cell71.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell75 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean77 = cell75.equals((java.lang.Object) (-1L));
        boolean boolean78 = cell71.canMergeWith(cell75);
        boolean boolean80 = cell75.equals((java.lang.Object) 100.0f);
        java.lang.String str81 = cell75.toString();
        boolean boolean82 = cell47.canMergeWith(cell75);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell83 = cell36.mergeWith(cell75);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "(35, 0)" + "'", str42, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 35 + "'", int43 == 35);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
    }

    @Test
    public void test827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test827");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, (int) (byte) 100);
    }

    @Test
    public void test828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test828");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.isLosingBoard();
        boolean boolean5 = board2.hasEmptyCells();
        java.lang.String str6 = board2.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell10.isEmpty();
        java.lang.String str16 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', 3, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 3) is out of bounds for a board of size 3");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |      |\n+------+------+------+\n" + "'", str6, "Score: 0\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |     2|\n+------+------+------+\n|      |      |      |\n+------+------+------+\n");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test829");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test830");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isFull();
        java.lang.String str8 = board6.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board6.getCell((int) 'a', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str8, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
    }

    @Test
    public void test831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test831");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board10);
        int int13 = board10.getScore();
        boolean boolean14 = board10.isFull();
        int int15 = board10.getScore();
        boolean boolean16 = board10.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board2.equals((java.lang.Object) boolean16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test832");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test833");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', 97);
    }

    @Test
    public void test834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test834");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test835");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test836");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getMaxValue();
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test837");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveRight();
        int int11 = board2.getScore();
        boolean boolean12 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test838");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test839");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.isLosingBoard();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test840");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(97, (long) 97);
        int int3 = board2.getMaxValue();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test841");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell10 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Board.Direction direction21 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean22 = cell19.equals((java.lang.Object) direction21);
        java.lang.Class<?> wildcardClass23 = direction21.getClass();
        boolean boolean24 = cell12.equals((java.lang.Object) direction21);
        boolean boolean25 = cell10.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        java.lang.String str38 = cell34.toString();
        boolean boolean39 = cell27.canMergeWith(cell34);
        boolean boolean40 = cell10.canMergeWith(cell34);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) ' ', 100, cell34);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + direction21 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction21.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(wildcardClass23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test842");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(2048, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 52) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test843");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test844");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test845");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test846");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(100, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 2) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test847");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test848");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell2 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str3 = cell2.toString();
        cn.edu.gtiit.game2048.Board.Direction direction4 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean5 = cell2.equals((java.lang.Object) direction4);
        java.lang.String str6 = cell2.toString();
        boolean boolean7 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.Class<?> wildcardClass13 = direction11.getClass();
        boolean boolean14 = cell2.equals((java.lang.Object) direction11);
        boolean boolean15 = cell0.canMergeWith(cell2);
        boolean boolean16 = cell2.isEmpty();
        boolean boolean17 = cell2.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(32);
        java.lang.String str20 = cell19.toString();
        boolean boolean21 = cell2.canMergeWith(cell19);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + direction4 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction4.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(wildcardClass13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "32" + "'", str20, "32");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test849");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveDown();
        boolean boolean14 = board10.moveRight();
        int int15 = board10.getScore();
        int int16 = board10.getSize();
        boolean boolean17 = board10.isWinningBoard();
        boolean boolean18 = board2.equals((java.lang.Object) board10);
        boolean boolean19 = board10.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell24.canMergeWith(cell28);
        java.lang.Object obj32 = null;
        boolean boolean33 = cell28.equals(obj32);
        boolean boolean34 = cell21.canMergeWith(cell28);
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
        boolean boolean53 = cell40.equals((java.lang.Object) (short) 0);
        boolean boolean54 = cell21.canMergeWith(cell40);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position61 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str62 = position61.toString();
        int int63 = position61.row();
        boolean boolean64 = cell56.equals((java.lang.Object) position61);
        boolean boolean65 = cell21.canMergeWith(cell56);
        int int66 = cell21.getValue();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean67 = board10.equals((java.lang.Object) int66);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "(35, 0)" + "'", str62, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 35 + "'", int63 == 35);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
    }

    @Test
    public void test850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test850");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int11 = board10.getScore();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveDown();
        boolean boolean14 = board10.moveRight();
        int int15 = board10.getScore();
        int int16 = board10.getSize();
        boolean boolean17 = board10.isWinningBoard();
        boolean boolean18 = board2.equals((java.lang.Object) board10);
        cn.edu.gtiit.game2048.Board board19 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean20 = board19.isLosingBoard();
        boolean boolean21 = board19.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test851");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        java.lang.String str6 = board2.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.String str17 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell19.canMergeWith(cell22);
        java.lang.Object obj26 = null;
        boolean boolean27 = cell22.equals(obj26);
        boolean boolean28 = cell22.isEmpty();
        boolean boolean29 = cell13.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean32 = cell13.canMergeWith(cell31);
        int int33 = cell31.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '4', 35, cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 1073741824 + "'", int33 == 1073741824);
    }

    @Test
    public void test852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test852");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean12 = board11.addRandomTile();
        int int13 = board11.getSize();
        int int14 = board11.getSize();
        boolean boolean15 = board11.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test853");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        java.lang.Object obj12 = null;
        boolean boolean13 = cell8.equals(obj12);
        boolean boolean14 = cell1.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell15 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean16 = cell8.equals((java.lang.Object) cell15);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell18.canMergeWith(cell20);
        int int24 = cell20.getValue();
        boolean boolean25 = cell15.canMergeWith(cell20);
        boolean boolean26 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell28.canMergeWith(cell31);
        java.lang.String str35 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean39 = cell37.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell37.canMergeWith(cell41);
        boolean boolean46 = cell37.equals((java.lang.Object) (byte) 100);
        java.lang.String str47 = cell37.toString();
        java.lang.String str48 = cell37.toString();
        boolean boolean49 = cell37.isEmpty();
        boolean boolean50 = cell28.canMergeWith(cell37);
        boolean boolean51 = cell28.isEmpty();
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        boolean boolean59 = cell53.canMergeWith(cell56);
        java.lang.String str60 = cell56.toString();
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str63 = cell62.toString();
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        boolean boolean68 = cell62.canMergeWith(cell65);
        java.lang.Object obj69 = null;
        boolean boolean70 = cell65.equals(obj69);
        boolean boolean71 = cell65.isEmpty();
        boolean boolean72 = cell56.canMergeWith(cell65);
        java.lang.String str73 = cell56.toString();
        java.lang.String str74 = cell56.toString();
        boolean boolean75 = cell28.canMergeWith(cell56);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell76 = cell20.mergeWith(cell56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
    }

    @Test
    public void test854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test854");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, (int) (byte) -1);
    }

    @Test
    public void test855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test855");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, (long) 97);
    }

    @Test
    public void test856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test856");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        java.lang.Object obj7 = null;
        boolean boolean8 = position2.equals(obj7);
        int int9 = position2.row();
        java.lang.String str10 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
    }

    @Test
    public void test857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test857");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test858");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(97, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test859");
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
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean18 = cell10.canMergeWith(cell17);
        boolean boolean19 = cell10.isEmpty();
        java.lang.String str20 = cell10.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test860");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }
}

