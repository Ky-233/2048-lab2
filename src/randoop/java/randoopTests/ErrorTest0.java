package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ErrorTest0 {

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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test01");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board4", board4.repOK());
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test02");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test03");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test04");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test05");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board6", board6.repOK());
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test06");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board6", board6.repOK());
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test07");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean18 = cell13.equals((java.lang.Object) direction17);
        boolean boolean19 = board2.move(direction17);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test08");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test09");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test10");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean13 = cell8.equals((java.lang.Object) direction12);
        boolean boolean14 = board2.move(direction12);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test11");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board9", board9.repOK());
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test12");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test13");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test14");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test15");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isLosingBoard();
        java.lang.String str7 = board2.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean17 = cell12.equals((java.lang.Object) direction16);
        boolean boolean18 = board2.move(direction16);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test16");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell10.canMergeWith(cell14);
        board2.setCell(0, (int) (byte) 10, cell10);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test17");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test18");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean14 = cell9.equals((java.lang.Object) direction13);
        boolean boolean15 = board2.move(direction13);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test19");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test20");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board4", board4.repOK());
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test21");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean8 = board2.move(direction7);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test22");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test23");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board11", board11.repOK());
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test24");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test25");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test26");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test27");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test28");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getScore();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test29");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test30");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean19 = cell14.equals((java.lang.Object) direction18);
        boolean boolean20 = board2.move(direction18);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test31");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test32");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test33");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test34");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test35");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test36");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test37");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board10", board10.repOK());
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test38");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board9", board9.repOK());
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test39");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test40");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test41");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test42");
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
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board13", board13.repOK());
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test43");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) 'a', 10L);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board3", board3.repOK());
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test44");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test45");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test46");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isWinningBoard();
        java.lang.String str6 = board2.toString();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test47");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test48");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getScore();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board11", board11.repOK());
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test49");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isWinningBoard();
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
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell27.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell36.canMergeWith(cell38);
        boolean boolean42 = cell31.canMergeWith(cell36);
        boolean boolean44 = cell31.equals((java.lang.Object) 1.0f);
        boolean boolean45 = cell19.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str52 = cell51.toString();
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell51.canMergeWith(cell54);
        java.lang.String str58 = cell54.toString();
        boolean boolean59 = cell54.isEmpty();
        boolean boolean60 = cell47.equals((java.lang.Object) cell54);
        boolean boolean61 = cell19.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str64 = cell63.toString();
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean68 = cell66.equals((java.lang.Object) (-1L));
        boolean boolean69 = cell63.canMergeWith(cell66);
        boolean boolean70 = cell19.canMergeWith(cell63);
        board2.setCell((int) (short) 1, 0, cell19);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test50");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test51");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test52");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test53");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board12", board12.repOK());
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test54");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test55");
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
        boolean boolean20 = board13.moveDown();
        boolean boolean21 = board13.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board13", board13.repOK());
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test56");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test57");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board11", board11.repOK());
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test58");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board9", board9.repOK());
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test59");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test60");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test61");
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
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board12", board12.repOK());
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test62");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test63");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test64");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board9", board9.repOK());
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test65");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.moveDown();
        java.lang.String str6 = board2.toString();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean14 = position12.equals((java.lang.Object) (-1.0d));
        int int15 = position12.row();
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int19 = position18.col();
        java.lang.String str20 = position18.toString();
        int int21 = position18.col();
        java.lang.Object obj22 = null;
        boolean boolean23 = position18.equals(obj22);
        boolean boolean24 = position12.equals((java.lang.Object) boolean23);
        java.lang.String str25 = position12.toString();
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
        boolean boolean43 = position12.equals((java.lang.Object) cell36);
        boolean boolean44 = cell36.isEmpty();
        board2.setCell((int) (byte) 1, (int) (short) 0, cell36);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test66");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test67");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 0);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board3", board3.repOK());
    }

    @Test
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test68");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (-1L));
        boolean boolean3 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board4", board4.repOK());
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test69");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test70() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test70");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        int int9 = board2.getMaxValue();
        int int10 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board11", board11.repOK());
    }

    @Test
    public void test71() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test71");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test72() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test72");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = cell10.equals((java.lang.Object) direction14);
        boolean boolean16 = board2.move(direction14);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test73() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test73");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 'a');
        boolean boolean3 = board2.moveRight();
        int int4 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board5", board5.repOK());
    }

    @Test
    public void test74() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test74");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.addRandomTile();
        boolean boolean12 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test75() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test75");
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
        boolean boolean20 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell24.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Board.Direction direction31 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean32 = cell27.equals((java.lang.Object) direction31);
        java.lang.Object obj33 = null;
        boolean boolean34 = cell27.equals(obj33);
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
        boolean boolean70 = cell27.canMergeWith(cell40);
        board2.setCell(1, 0, cell27);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test76() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test76");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test77() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test77");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        int int6 = board2.getSize();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test78() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test78");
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
        boolean boolean20 = board2.isFull();
        boolean boolean21 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test79() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test79");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test80() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test80");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean6 = board2.move(direction5);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test81() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test81");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board6", board6.repOK());
    }

    @Test
    public void test82() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test82");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test83() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test83");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test84() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test84");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 1);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board3", board3.repOK());
    }

    @Test
    public void test85() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test85");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test86() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test86");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test87() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test87");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean19 = cell14.equals((java.lang.Object) direction18);
        boolean boolean20 = board2.move(direction18);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test88() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test88");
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
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board13", board13.repOK());
    }

    @Test
    public void test89() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test89");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test90() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test90");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board9", board9.repOK());
    }

    @Test
    public void test91() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test91");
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
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board12", board12.repOK());
    }

    @Test
    public void test92() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test92");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean19 = cell14.equals((java.lang.Object) direction18);
        boolean boolean20 = board2.move(direction18);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test93() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test93");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isFull();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test94() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test94");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test95() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test95");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveRight();
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }

    @Test
    public void test96() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test96");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board8", board8.repOK());
    }

    @Test
    public void test97() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test97");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board5", board5.repOK());
    }

    @Test
    public void test98() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test98");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board7", board7.repOK());
    }

    @Test
    public void test99() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "ErrorTest0.test99");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = cell10.equals((java.lang.Object) direction14);
        boolean boolean16 = board2.move(direction14);
        // Check representation invariant.
        org.junit.Assert.assertTrue("Representation invariant failed: Check rep invariant (method repOK) for board2", board2.repOK());
    }
}

