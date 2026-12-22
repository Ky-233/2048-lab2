package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test001");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        int int0 = cn.edu.gtiit.game2048.Cell.MAX_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1073741824 + "'", int0 == 1073741824);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        cn.edu.gtiit.game2048.Board board0 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board1 = new cn.edu.gtiit.game2048.Board(board0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read field \"size\" because \"other\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        int int0 = cn.edu.gtiit.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        int int0 = cn.edu.gtiit.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = cell1.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        boolean boolean9 = cell4.canMergeWith(cell6);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell1.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        java.lang.Class<?> wildcardClass10 = cell4.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = cell1.canMergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell4.canMergeWith(cell8);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) (short) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.Class<?> wildcardClass8 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) (short) 0, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 2048) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.Class<?> wildcardClass7 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((-1), (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 52) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, 1073741824);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell8.canMergeWith(cell12);
        boolean boolean17 = cell8.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) '4', (int) (byte) -1, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board4.isFull();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board4.equals((java.lang.Object) "");
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.String cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.String is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 10, 2048, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) '#', 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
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
        java.lang.Class<?> wildcardClass17 = cell10.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        java.lang.Class<?> wildcardClass8 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(2048, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 2) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(52, 100)" + "'", str4, "(52, 100)");
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell1 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean2 = cell0.canMergeWith(cell1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell6.canMergeWith(cell10);
        java.lang.Object obj14 = null;
        boolean boolean15 = cell10.equals(obj14);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 10, 2, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 2) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int9 = position8.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) int9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.equals((java.lang.Object) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Character cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Character is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, (int) (short) -1, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(2048, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 3) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position14 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str15 = position14.toString();
        int int16 = position14.row();
        boolean boolean17 = cell9.equals((java.lang.Object) position14);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(52, (int) (short) 1, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(35, 0)" + "'", str15, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 35 + "'", int16 == 35);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) '#', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell(0, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 3) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(100, (int) 'a');
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board9);
        int int12 = board9.getScore();
        int int13 = board9.getSize();
        int int14 = board9.getScore();
        boolean boolean15 = board9.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board6.equals((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell12.canMergeWith(cell15);
        java.lang.String str19 = cell15.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) '4', cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        java.lang.Class<?> wildcardClass7 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int9 = position8.col();
        java.lang.Object obj10 = null;
        boolean boolean11 = position8.equals(obj10);
        cn.edu.gtiit.game2048.Board.Position position14 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean15 = position8.equals((java.lang.Object) 1073741824);
        java.lang.String str16 = position8.toString();
        int int17 = position8.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board2.equals((java.lang.Object) int17);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 10)" + "'", str16, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Direction direction12 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean13 = cell10.equals((java.lang.Object) direction12);
        java.lang.String str14 = cell10.toString();
        java.lang.String str15 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell5.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + direction12 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction12.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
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
        cn.edu.gtiit.game2048.Cell cell21 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean22 = cell14.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board2.equals((java.lang.Object) cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 0);
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        boolean boolean19 = cell1.equals((java.lang.Object) boolean18);
        int int20 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell22.canMergeWith(cell26);
        boolean boolean31 = cell22.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell32 = cell1.mergeWith(cell22);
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
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(1073741824, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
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
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell26 = cell5.mergeWith(cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) (byte) 1, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.equals((java.lang.Object) direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Direction cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Direction and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell12.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell21.canMergeWith(cell23);
        boolean boolean27 = cell16.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell1.mergeWith(cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        boolean boolean19 = cell1.equals((java.lang.Object) boolean18);
        java.lang.Class<?> wildcardClass20 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell9.isEmpty();
        java.lang.String str13 = cell9.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 1, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        java.lang.Class<?> wildcardClass8 = cell3.getClass();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str18 = position17.toString();
        int int19 = position17.row();
        boolean boolean20 = cell12.equals((java.lang.Object) position17);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell5.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(35, 0)" + "'", str18, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 35 + "'", int19 == 35);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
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
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        int int24 = cell20.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell25 = cell10.mergeWith(cell20);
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
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, 100L);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        java.lang.Class<?> wildcardClass14 = cell4.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.isLosingBoard();
        int int4 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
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
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Board.Direction direction31 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean32 = cell29.equals((java.lang.Object) direction31);
        java.lang.String str33 = cell29.toString();
        boolean boolean34 = cell29.isEmpty();
        boolean boolean35 = cell29.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Board.Direction direction39 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean40 = cell37.equals((java.lang.Object) direction39);
        java.lang.String str41 = cell37.toString();
        java.lang.String str42 = cell37.toString();
        int int43 = cell37.getValue();
        java.lang.String str44 = cell37.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position51 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str52 = position51.toString();
        int int53 = position51.row();
        boolean boolean54 = cell46.equals((java.lang.Object) position51);
        boolean boolean55 = cell37.equals((java.lang.Object) boolean54);
        int int56 = cell37.getValue();
        boolean boolean57 = cell29.canMergeWith(cell37);
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell((int) 'a', (int) (byte) 1, cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 1) is out of bounds for a board of size 35");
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + direction31 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction31.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + direction39 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction39.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "(35, 0)" + "'", str52, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 35 + "'", int53 == 35);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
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
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell18.canMergeWith(cell22);
        boolean boolean27 = cell22.equals((java.lang.Object) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell15.mergeWith(cell22);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) '#', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 100) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        java.lang.String str4 = board2.toString();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str4, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell7.canMergeWith(cell11);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell1.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell10.isEmpty();
        java.lang.String str14 = cell10.toString();
        java.lang.String str15 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean17 = cell12.equals((java.lang.Object) direction16);
        cn.edu.gtiit.game2048.Board.Position position20 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean21 = cell12.equals((java.lang.Object) position20);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 10, 35, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction16.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 35);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.addRandomTile();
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
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 0)" + "'", str3, "(10, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        int int3 = position2.row();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        boolean boolean18 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Board.Direction direction22 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean23 = cell20.equals((java.lang.Object) direction22);
        java.lang.String str24 = cell20.toString();
        java.lang.String str25 = cell20.toString();
        int int26 = cell20.getValue();
        java.lang.String str27 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position34 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str35 = position34.toString();
        int int36 = position34.row();
        boolean boolean37 = cell29.equals((java.lang.Object) position34);
        boolean boolean38 = cell20.equals((java.lang.Object) boolean37);
        int int39 = cell20.getValue();
        boolean boolean40 = cell12.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 10, (int) (short) 100, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + direction22 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction22.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "(35, 0)" + "'", str35, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 35 + "'", int36 == 35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) 2048);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell12.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, (int) (byte) -1, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getMaxValue();
        boolean boolean11 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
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
        boolean boolean64 = cell12.canMergeWith(cell49);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell65 = cell1.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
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
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) 52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell14.isEmpty();
        java.lang.String str18 = cell14.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, 10, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str11 = position10.toString();
        int int12 = position10.row();
        java.lang.String str13 = position10.toString();
        java.lang.String str14 = position10.toString();
        int int15 = position10.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) position10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 35 + "'", int12 == 35);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(35, 0)" + "'", str13, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "(35, 0)" + "'", str14, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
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
        boolean boolean24 = cell15.equals((java.lang.Object) (byte) 100);
        boolean boolean25 = cell1.equals((java.lang.Object) boolean24);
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board9);
        boolean boolean12 = board9.addRandomTile();
        int int13 = board9.getSize();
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
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        int int14 = position12.row();
        int int15 = position12.col();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1073741824 + "'", int14 == 1073741824);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 97 + "'", int15 == 97);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell19 = cell1.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(52, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 1073741824) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 35);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean9 = position7.equals((java.lang.Object) (-1.0d));
        int int10 = position7.col();
        int int11 = position7.row();
        int int12 = position7.col();
        boolean boolean13 = position2.equals((java.lang.Object) int12);
        int int14 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 0);
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean9 = position7.equals((java.lang.Object) (-1.0d));
        int int10 = position7.col();
        int int11 = position7.row();
        int int12 = position7.col();
        boolean boolean13 = position2.equals((java.lang.Object) int12);
        cn.edu.gtiit.game2048.Board.Position position16 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int17 = position16.col();
        java.lang.String str18 = position16.toString();
        java.lang.String str19 = position16.toString();
        int int20 = position16.col();
        java.lang.Class<?> wildcardClass21 = position16.getClass();
        boolean boolean22 = position2.equals((java.lang.Object) position16);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 10 + "'", int17 == 10);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(35, 10)" + "'", str18, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "(35, 10)" + "'", str19, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
        org.junit.Assert.assertNotNull(wildcardClass21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1073741824, 97)" + "'", str3, "(1073741824, 97)");
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str7 = position6.toString();
        int int8 = position6.row();
        boolean boolean9 = cell1.equals((java.lang.Object) position6);
        boolean boolean10 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 0)" + "'", str7, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position14 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        boolean boolean15 = position2.equals((java.lang.Object) (byte) 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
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
        boolean boolean12 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int3 = position2.col();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        boolean boolean7 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Board.Direction direction11 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean12 = cell9.equals((java.lang.Object) direction11);
        java.lang.String str13 = cell9.toString();
        java.lang.String str14 = cell9.toString();
        int int15 = cell9.getValue();
        java.lang.String str16 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position23 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str24 = position23.toString();
        int int25 = position23.row();
        boolean boolean26 = cell18.equals((java.lang.Object) position23);
        boolean boolean27 = cell9.equals((java.lang.Object) boolean26);
        int int28 = cell9.getValue();
        boolean boolean29 = cell1.canMergeWith(cell9);
        java.lang.String str30 = cell9.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction11.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "(35, 0)" + "'", str24, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 35 + "'", int25 == 35);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Board.Direction direction7 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean8 = cell5.equals((java.lang.Object) direction7);
        java.lang.String str9 = cell5.toString();
        java.lang.String str10 = cell5.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = cell1.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + direction7 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction7.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        int int7 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell15.canMergeWith(cell18);
        java.lang.Object obj22 = null;
        boolean boolean23 = cell18.equals(obj22);
        boolean boolean24 = cell18.isEmpty();
        boolean boolean25 = cell9.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean28 = cell9.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell29 = cell1.mergeWith(cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) 0.0d);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str9 = position8.toString();
        int int10 = position8.row();
        java.lang.String str11 = position8.toString();
        boolean boolean12 = position2.equals((java.lang.Object) position8);
        java.lang.String str13 = position8.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 0)" + "'", str9, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(35, 0)" + "'", str13, "(35, 0)");
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean14 = cell11.equals((java.lang.Object) direction13);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        boolean boolean17 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Board.Direction direction21 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean22 = cell19.equals((java.lang.Object) direction21);
        java.lang.String str23 = cell19.toString();
        java.lang.String str24 = cell19.toString();
        int int25 = cell19.getValue();
        java.lang.String str26 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position33 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str34 = position33.toString();
        int int35 = position33.row();
        boolean boolean36 = cell28.equals((java.lang.Object) position33);
        boolean boolean37 = cell19.equals((java.lang.Object) boolean36);
        int int38 = cell19.getValue();
        boolean boolean39 = cell11.canMergeWith(cell19);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(35, 32, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 32) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + direction13 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction13.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + direction21 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction21.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "(35, 0)" + "'", str34, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 35 + "'", int35 == 35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell9.canMergeWith(cell13);
        boolean boolean18 = cell9.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) (byte) 100, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 10);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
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
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getMaxValue();
        boolean boolean11 = board9.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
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
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        java.lang.String str38 = cell34.toString();
        boolean boolean39 = cell27.canMergeWith(cell34);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell40 = cell20.mergeWith(cell27);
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
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        int int8 = position2.col();
        boolean boolean10 = position2.equals((java.lang.Object) "(52, 100)");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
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
        boolean boolean12 = board11.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        boolean boolean11 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getSize();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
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
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Board.Direction direction34 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean35 = cell32.equals((java.lang.Object) direction34);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell36 = cell0.mergeWith(cell32);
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + direction34 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction34.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board9.getCell((int) (byte) 100, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.moveUp();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveRight();
        java.lang.String str8 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) (byte) 0);
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.moveDown();
        boolean boolean10 = board8.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 2048);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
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
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell15.canMergeWith(cell18);
        java.lang.String str22 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell24.canMergeWith(cell27);
        java.lang.Object obj31 = null;
        boolean boolean32 = cell27.equals(obj31);
        boolean boolean33 = cell27.isEmpty();
        boolean boolean34 = cell18.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell39.canMergeWith(cell43);
        java.lang.Object obj47 = null;
        boolean boolean48 = cell43.equals(obj47);
        boolean boolean49 = cell36.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean53 = cell51.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell51.canMergeWith(cell55);
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean64 = cell62.equals((java.lang.Object) (-1L));
        boolean boolean65 = cell60.canMergeWith(cell62);
        boolean boolean66 = cell55.canMergeWith(cell60);
        boolean boolean68 = cell55.equals((java.lang.Object) (short) 0);
        boolean boolean69 = cell36.canMergeWith(cell55);
        boolean boolean70 = cell18.canMergeWith(cell55);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) ' ', 1073741824, cell55);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 1073741824) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) 10L);
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', (-1), cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        boolean boolean11 = board9.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board5.equals((java.lang.Object) boolean11);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position3 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int4 = position3.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position3.equals(obj5);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean10 = position3.equals((java.lang.Object) 1073741824);
        boolean boolean11 = cell0.equals((java.lang.Object) 1073741824);
        java.lang.Class<?> wildcardClass12 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.hasEmptyCells();
        int int10 = board2.getScore();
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (byte) 1, cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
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
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean8 = board7.isLosingBoard();
        boolean boolean9 = board2.equals((java.lang.Object) board7);
        int int10 = board7.getSize();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        java.lang.String str11 = cell1.toString();
        boolean boolean12 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean17 = cell14.equals((java.lang.Object) direction16);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Board.Direction direction23 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean24 = cell21.equals((java.lang.Object) direction23);
        java.lang.Class<?> wildcardClass25 = direction23.getClass();
        boolean boolean26 = cell14.equals((java.lang.Object) direction23);
        boolean boolean27 = cell12.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell33.canMergeWith(cell36);
        java.lang.String str40 = cell36.toString();
        boolean boolean41 = cell29.canMergeWith(cell36);
        boolean boolean42 = cell12.canMergeWith(cell36);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(35, (int) (short) 10, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction16.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + direction23 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction23.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(wildcardClass25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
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
        boolean boolean19 = board10.moveRight();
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
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str7 = position6.toString();
        int int8 = position6.row();
        boolean boolean9 = cell1.equals((java.lang.Object) position6);
        int int10 = position6.row();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 0)" + "'", str7, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.hasEmptyCells();
        int int10 = board8.getSize();
        int int11 = board8.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) ' ');
        int int3 = position2.col();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getMaxValue();
        int int7 = board2.getScore();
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
        boolean boolean28 = cell15.equals((java.lang.Object) (short) 0);
        boolean boolean29 = cell15.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 100, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) (short) -1);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = cell6.equals((java.lang.Object) direction8);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, 100, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 100");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        int int12 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str6 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        boolean boolean11 = cell5.canMergeWith(cell8);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell1.canMergeWith(cell8);
        boolean boolean14 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (short) 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 10) is out of bounds for a board of size 2");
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
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.hasEmptyCells();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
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
        int int15 = cell1.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 0)" + "'", str3, "(-1, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(-1, 0)" + "'", str4, "(-1, 0)");
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isWinningBoard();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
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
        boolean boolean20 = board19.isFull();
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
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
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
        boolean boolean18 = cell5.equals((java.lang.Object) (short) 0);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell23.canMergeWith(cell27);
        java.lang.Object obj31 = null;
        boolean boolean32 = cell27.equals(obj31);
        boolean boolean33 = cell20.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell35.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell44.canMergeWith(cell46);
        boolean boolean50 = cell39.canMergeWith(cell44);
        boolean boolean52 = cell39.equals((java.lang.Object) (short) 0);
        boolean boolean53 = cell20.canMergeWith(cell39);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position60 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str61 = position60.toString();
        int int62 = position60.row();
        boolean boolean63 = cell55.equals((java.lang.Object) position60);
        boolean boolean64 = cell20.canMergeWith(cell55);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell65 = cell5.mergeWith(cell55);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "(35, 0)" + "'", str61, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 35 + "'", int62 == 35);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str18 = position17.toString();
        int int19 = position17.row();
        boolean boolean20 = cell12.equals((java.lang.Object) position17);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, 0, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(35, 0)" + "'", str18, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 35 + "'", int19 == 35);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        boolean boolean11 = board9.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell15.canMergeWith(cell19);
        boolean boolean24 = cell19.equals((java.lang.Object) 100.0f);
        java.lang.String str25 = cell19.toString();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (byte) -1, (int) (byte) 0, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(32, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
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
        cn.edu.gtiit.game2048.Cell cell24 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean25 = cell17.canMergeWith(cell24);
        boolean boolean26 = cell17.isEmpty();
        boolean boolean27 = cell17.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell1.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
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
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell17.isEmpty();
        int int19 = cell17.getValue();
        boolean boolean20 = cell17.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell1.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1073741824);
        cn.edu.gtiit.game2048.Cell cell2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = cell1.canMergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, 32);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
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
        cn.edu.gtiit.game2048.Cell cell17 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Board.Direction direction21 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean22 = cell19.equals((java.lang.Object) direction21);
        java.lang.String str23 = cell19.toString();
        boolean boolean24 = cell19.isEmpty();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Board.Direction direction28 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean29 = cell26.equals((java.lang.Object) direction28);
        java.lang.Class<?> wildcardClass30 = direction28.getClass();
        boolean boolean31 = cell19.equals((java.lang.Object) direction28);
        boolean boolean32 = cell17.canMergeWith(cell19);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell33 = cell2.mergeWith(cell17);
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
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + direction21 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction21.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + direction28 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction28.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(wildcardClass30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1, (int) (short) 100);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 100)" + "'", str3, "(1, 100)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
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
        java.lang.Class<?> wildcardClass24 = cell22.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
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
        java.lang.Object obj35 = null;
        boolean boolean36 = cell31.equals(obj35);
        boolean boolean37 = cell31.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell38 = cell20.mergeWith(cell31);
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
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        boolean boolean11 = board9.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        boolean boolean22 = cell17.equals((java.lang.Object) 100.0f);
        java.lang.String str23 = cell17.toString();
        boolean boolean24 = cell17.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 1, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int6 = position5.row();
        boolean boolean7 = position2.equals((java.lang.Object) position5);
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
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
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell18.canMergeWith(cell22);
        boolean boolean27 = cell22.equals((java.lang.Object) 100.0f);
        java.lang.String str28 = cell22.toString();
        boolean boolean29 = cell22.isEmpty();
        boolean boolean30 = cell22.isEmpty();
        java.lang.String str31 = cell22.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell32 = cell2.mergeWith(cell22);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getScore();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.moveRight();
        boolean boolean4 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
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
        boolean boolean18 = cell5.equals((java.lang.Object) (short) 0);
        java.lang.String str19 = cell5.toString();
        cn.edu.gtiit.game2048.Cell cell20 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = cell5.canMergeWith(cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean10 = board9.addRandomTile();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board9);
        int int12 = board9.getScore();
        int int13 = board9.getSize();
        int int14 = board9.getSize();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int18 = board17.getScore();
        boolean boolean19 = board17.moveUp();
        boolean boolean20 = board17.moveDown();
        boolean boolean21 = board17.moveRight();
        int int22 = board17.getScore();
        int int23 = board17.getSize();
        boolean boolean24 = board17.isWinningBoard();
        boolean boolean25 = board9.equals((java.lang.Object) board17);
        cn.edu.gtiit.game2048.Board board26 = new cn.edu.gtiit.game2048.Board(board17);
        boolean boolean27 = board2.equals((java.lang.Object) board17);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell32.canMergeWith(cell36);
        java.lang.Object obj40 = null;
        boolean boolean41 = cell36.equals(obj40);
        boolean boolean42 = cell29.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell43 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean44 = cell36.equals((java.lang.Object) cell43);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell46.canMergeWith(cell48);
        int int52 = cell48.getValue();
        boolean boolean53 = cell43.canMergeWith(cell48);
        boolean boolean54 = cell48.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean55 = board17.equals((java.lang.Object) cell48);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 2 + "'", int23 == 2);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.isWinningBoard();
        boolean boolean11 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) 'a', 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 3) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        boolean boolean19 = cell1.equals((java.lang.Object) boolean18);
        int int20 = cell1.getValue();
        int int21 = cell1.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell7.canMergeWith(cell11);
        boolean boolean16 = cell7.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, 10, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 10) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        boolean boolean11 = board9.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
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
        java.lang.Class<?> wildcardClass36 = cell20.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass36);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(2048, 0)" + "'", str3, "(2048, 0)");
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position2.equals(obj5);
        int int7 = position2.row();
        boolean boolean9 = position2.equals((java.lang.Object) "(52, 100)");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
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
        boolean boolean17 = cell8.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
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
        int int22 = board2.getSize();
        int int23 = board2.getScore();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 35 + "'", int22 == 35);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        java.lang.String str14 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        java.lang.Object obj27 = null;
        boolean boolean28 = cell23.equals(obj27);
        boolean boolean29 = cell16.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean31 = cell23.equals((java.lang.Object) cell30);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell33.canMergeWith(cell35);
        int int39 = cell35.getValue();
        boolean boolean40 = cell30.canMergeWith(cell35);
        boolean boolean41 = cell7.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Board.Direction direction45 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean46 = cell43.equals((java.lang.Object) direction45);
        int int47 = cell43.getValue();
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str50 = cell49.toString();
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        boolean boolean55 = cell49.canMergeWith(cell52);
        java.lang.String str56 = cell52.toString();
        boolean boolean57 = cell43.equals((java.lang.Object) cell52);
        boolean boolean58 = cell7.canMergeWith(cell43);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell59 = cell1.mergeWith(cell43);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + direction45 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction45.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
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
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str59 = cell58.toString();
        cn.edu.gtiit.game2048.Board.Direction direction60 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean61 = cell58.equals((java.lang.Object) direction60);
        int int62 = cell58.getValue();
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str65 = cell64.toString();
        cn.edu.gtiit.game2048.Cell cell67 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean69 = cell67.equals((java.lang.Object) (-1L));
        boolean boolean70 = cell64.canMergeWith(cell67);
        java.lang.String str71 = cell67.toString();
        boolean boolean72 = cell58.equals((java.lang.Object) cell67);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell73 = cell41.mergeWith(cell58);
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
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + direction60 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction60.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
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
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str15 = board14.toString();
        int int16 = board14.getSize();
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean18 = board14.moveRight();
        boolean boolean19 = board14.moveUp();
        boolean boolean20 = board2.equals((java.lang.Object) board14);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str15, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 2 + "'", int16 == 2);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) (byte) 0);
        int int5 = position2.col();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) (short) -1);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 2048);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int6 = position5.row();
        boolean boolean7 = position2.equals((java.lang.Object) position5);
        java.lang.String str8 = position2.toString();
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(0, 2048)" + "'", str8, "(0, 2048)");
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.col();
        int int7 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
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
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell32.canMergeWith(cell36);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell41.canMergeWith(cell43);
        boolean boolean47 = cell36.canMergeWith(cell41);
        boolean boolean49 = cell36.equals((java.lang.Object) (short) 0);
        int int50 = cell36.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell51 = cell0.mergeWith(cell36);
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell5 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean10 = cell7.equals((java.lang.Object) direction9);
        java.lang.String str11 = cell7.toString();
        boolean boolean12 = cell7.isEmpty();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean17 = cell14.equals((java.lang.Object) direction16);
        java.lang.Class<?> wildcardClass18 = direction16.getClass();
        boolean boolean19 = cell7.equals((java.lang.Object) direction16);
        boolean boolean20 = cell5.canMergeWith(cell7);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell26.canMergeWith(cell29);
        java.lang.String str33 = cell29.toString();
        boolean boolean34 = cell22.canMergeWith(cell29);
        boolean boolean35 = cell5.canMergeWith(cell29);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean36 = board2.equals((java.lang.Object) cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + direction9 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction9.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction16.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(wildcardClass18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), (long) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        cn.edu.gtiit.game2048.Board.Direction direction0 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        java.lang.Class<?> wildcardClass1 = direction0.getClass();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction0.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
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
        boolean boolean17 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell19.canMergeWith(cell23);
        boolean boolean28 = cell19.equals((java.lang.Object) (byte) 100);
        java.lang.String str29 = cell19.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell30 = cell10.mergeWith(cell19);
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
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
        cn.edu.gtiit.game2048.Cell cell16 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position19 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int20 = position19.col();
        java.lang.Object obj21 = null;
        boolean boolean22 = position19.equals(obj21);
        cn.edu.gtiit.game2048.Board.Position position25 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean26 = position19.equals((java.lang.Object) 1073741824);
        boolean boolean27 = cell16.equals((java.lang.Object) 1073741824);
        cn.edu.gtiit.game2048.Cell cell28 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Board.Direction direction32 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean33 = cell30.equals((java.lang.Object) direction32);
        java.lang.String str34 = cell30.toString();
        boolean boolean35 = cell30.isEmpty();
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str38 = cell37.toString();
        cn.edu.gtiit.game2048.Board.Direction direction39 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean40 = cell37.equals((java.lang.Object) direction39);
        java.lang.Class<?> wildcardClass41 = direction39.getClass();
        boolean boolean42 = cell30.equals((java.lang.Object) direction39);
        boolean boolean43 = cell28.canMergeWith(cell30);
        boolean boolean44 = cell30.isEmpty();
        int int45 = cell30.getValue();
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
        boolean boolean62 = cell48.isEmpty();
        int int63 = cell48.getValue();
        boolean boolean64 = cell30.canMergeWith(cell48);
        boolean boolean65 = cell16.canMergeWith(cell48);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell66 = cell0.mergeWith(cell48);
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
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + direction32 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction32.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + direction39 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction39.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(wildcardClass41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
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
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        int int7 = position2.col();
        java.lang.String str8 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 0)" + "'", str6, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 0)" + "'", str8, "(35, 0)");
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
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
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean28 = cell20.canMergeWith(cell27);
        java.lang.String str29 = cell27.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 0, cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str16 = position15.toString();
        int int17 = position15.row();
        boolean boolean18 = cell10.equals((java.lang.Object) position15);
        boolean boolean19 = cell1.equals((java.lang.Object) boolean18);
        int int20 = cell1.getValue();
        java.lang.Class<?> wildcardClass21 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "(35, 0)" + "'", str16, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 35 + "'", int17 == 35);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board9.getCell(2048, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) (short) -1);
        boolean boolean3 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean9 = position2.equals((java.lang.Object) 1073741824);
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        java.lang.String str12 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "(35, 10)" + "'", str12, "(35, 10)");
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 10L);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveUp();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell14.canMergeWith(cell17);
        java.lang.String str21 = cell17.toString();
        boolean boolean22 = cell17.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, (int) (short) 10, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) 2048);
        boolean boolean3 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell10.canMergeWith(cell14);
        java.lang.Object obj18 = null;
        boolean boolean19 = cell14.equals(obj18);
        boolean boolean20 = cell7.canMergeWith(cell14);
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
        boolean boolean39 = cell26.equals((java.lang.Object) (short) 0);
        boolean boolean40 = cell7.canMergeWith(cell26);
        boolean boolean41 = cell26.isEmpty();
        java.lang.String str42 = cell26.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', (int) (byte) 10, cell26);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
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
        boolean boolean15 = board10.hasEmptyCells();
        boolean boolean16 = board10.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell19 = board10.getCell((int) 'a', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 10) is out of bounds for a board of size 35");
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (short) 1);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        int int4 = board2.getScore();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str8 = position7.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) position7);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) '4', 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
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
        boolean boolean26 = board18.isWinningBoard();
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
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell14.canMergeWith(cell17);
        java.lang.String str21 = cell17.toString();
        boolean boolean22 = cell10.canMergeWith(cell17);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board2.equals((java.lang.Object) cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) '#', 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 2) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean13 = cell4.equals((java.lang.Object) position12);
        int int14 = position12.row();
        java.lang.String str15 = position12.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1073741824 + "'", int14 == 1073741824);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(1073741824, 97)" + "'", str15, "(1073741824, 97)");
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.row();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getScore();
        boolean boolean11 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isLosingBoard();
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
        boolean boolean28 = cell15.equals((java.lang.Object) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) (byte) 100, 32, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 32) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int13 = position12.col();
        java.lang.Object obj14 = null;
        boolean boolean15 = position12.equals(obj14);
        cn.edu.gtiit.game2048.Board.Position position18 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean19 = position12.equals((java.lang.Object) 1073741824);
        boolean boolean20 = cell9.equals((java.lang.Object) 1073741824);
        int int21 = cell9.getValue();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        boolean boolean30 = cell9.canMergeWith(cell23);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean31 = board2.equals((java.lang.Object) cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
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
        int int16 = cell2.getValue();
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isLosingBoard();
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
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell26.canMergeWith(cell28);
        int int32 = cell28.getValue();
        boolean boolean33 = cell23.canMergeWith(cell28);
        boolean boolean34 = cell28.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean35 = board2.equals((java.lang.Object) cell28);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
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
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board(board2);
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
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getScore();
        boolean boolean6 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 32) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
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
        int int26 = board10.getScore();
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
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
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
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position23 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str24 = position23.toString();
        int int25 = position23.row();
        boolean boolean26 = cell18.equals((java.lang.Object) position23);
        java.lang.Class<?> wildcardClass27 = cell18.getClass();
        boolean boolean28 = cell5.equals((java.lang.Object) wildcardClass27);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "(35, 0)" + "'", str24, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 35 + "'", int25 == 35);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(wildcardClass27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getScore();
        boolean boolean11 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(100, 0);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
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
        java.lang.String str31 = cell0.toString();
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
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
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
        int int14 = board2.getMaxValue();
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 2 + "'", int14 == 2);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(32);
        cn.edu.gtiit.game2048.Cell cell2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = cell1.canMergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board9.getCell((int) 'a', 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.isLosingBoard();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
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
        boolean boolean15 = board10.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean19 = board18.isFull();
        boolean boolean20 = board18.moveDown();
        java.lang.String str21 = board18.toString();
        boolean boolean22 = board18.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board10.equals((java.lang.Object) boolean22);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n" + "'", str21, "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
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
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean18 = cell15.equals((java.lang.Object) direction17);
        java.lang.String str19 = cell15.toString();
        java.lang.String str20 = cell15.toString();
        int int21 = cell15.getValue();
        java.lang.String str22 = cell15.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position29 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str30 = position29.toString();
        int int31 = position29.row();
        boolean boolean32 = cell24.equals((java.lang.Object) position29);
        boolean boolean33 = cell15.equals((java.lang.Object) boolean32);
        int int34 = cell15.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 10, (int) (byte) -1, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, -1) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "(35, 0)" + "'", str30, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 35 + "'", int31 == 35);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        int int12 = board11.getScore();
        boolean boolean13 = board11.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        boolean boolean5 = cell1.isEmpty();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        java.lang.String str8 = board2.toString();
        java.lang.String str9 = board2.toString();
        boolean boolean10 = board2.isFull();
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
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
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
        int int37 = cell20.getValue();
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
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2048, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        java.lang.String str8 = position2.toString();
        int int9 = position2.row();
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        java.lang.Class<?> wildcardClass12 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 0)" + "'", str8, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 0)" + "'", str10, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        int int5 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell7.canMergeWith(cell11);
        boolean boolean16 = cell7.equals((java.lang.Object) (byte) 100);
        java.lang.String str17 = cell7.toString();
        java.lang.String str18 = cell7.toString();
        boolean boolean19 = cell1.canMergeWith(cell7);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        java.lang.String str7 = cell1.toString();
        boolean boolean9 = cell1.equals((java.lang.Object) 1L);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean14 = cell11.equals((java.lang.Object) direction13);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = cell18.equals((java.lang.Object) direction20);
        java.lang.Class<?> wildcardClass22 = direction20.getClass();
        boolean boolean23 = cell11.equals((java.lang.Object) direction20);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell24 = cell1.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + direction13 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction13.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(wildcardClass22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (short) -1);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.hasEmptyCells();
        boolean boolean12 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) 0.0d);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str9 = position8.toString();
        int int10 = position8.row();
        java.lang.String str11 = position8.toString();
        boolean boolean12 = position2.equals((java.lang.Object) position8);
        int int13 = position2.col();
        java.lang.String str14 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 0)" + "'", str9, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "(35, 10)" + "'", str14, "(35, 10)");
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean17 = cell14.equals((java.lang.Object) direction16);
        java.lang.String str18 = cell14.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(32, 2048, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction16.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position3 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int4 = position3.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position3.equals(obj5);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean10 = position3.equals((java.lang.Object) 1073741824);
        boolean boolean11 = cell0.equals((java.lang.Object) 1073741824);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        boolean boolean23 = cell16.canMergeWith(cell20);
        java.lang.Object obj24 = null;
        boolean boolean25 = cell20.equals(obj24);
        boolean boolean26 = cell13.canMergeWith(cell20);
        cn.edu.gtiit.game2048.Cell cell27 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean28 = cell20.equals((java.lang.Object) cell27);
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell30.canMergeWith(cell32);
        int int36 = cell32.getValue();
        boolean boolean37 = cell27.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell38 = cell0.mergeWith(cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.moveRight();
        boolean boolean11 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board14 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean15 = board14.addRandomTile();
        cn.edu.gtiit.game2048.Board board16 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean17 = board14.moveRight();
        cn.edu.gtiit.game2048.Board board18 = new cn.edu.gtiit.game2048.Board(board14);
        boolean boolean19 = board14.isLosingBoard();
        boolean boolean20 = board14.moveDown();
        boolean boolean21 = board14.hasEmptyCells();
        int int22 = board14.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = board2.equals((java.lang.Object) int22);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean11 = cell4.equals((java.lang.Object) '4');
        boolean boolean12 = cell4.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        boolean boolean9 = position2.equals((java.lang.Object) direction8);
        int int10 = position2.row();
        int int11 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.DOWN + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        int int3 = board2.getSize();
        boolean boolean4 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) ' ');
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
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
        cn.edu.gtiit.game2048.Board.Direction direction40 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean41 = cell38.equals((java.lang.Object) direction40);
        java.lang.String str42 = cell38.toString();
        boolean boolean43 = cell38.isEmpty();
        boolean boolean44 = cell38.isEmpty();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Board.Direction direction48 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean49 = cell46.equals((java.lang.Object) direction48);
        java.lang.String str50 = cell46.toString();
        java.lang.String str51 = cell46.toString();
        int int52 = cell46.getValue();
        java.lang.String str53 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position60 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str61 = position60.toString();
        int int62 = position60.row();
        boolean boolean63 = cell55.equals((java.lang.Object) position60);
        boolean boolean64 = cell46.equals((java.lang.Object) boolean63);
        int int65 = cell46.getValue();
        boolean boolean66 = cell38.canMergeWith(cell46);
        boolean boolean67 = cell20.canMergeWith(cell38);
        boolean boolean68 = cell38.isEmpty();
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
        org.junit.Assert.assertTrue("'" + direction40 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction40.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + direction48 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction48.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "(35, 0)" + "'", str61, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 35 + "'", int62 == 35);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveUp();
        boolean boolean13 = board9.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, (-1L));
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.row();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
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
        cn.edu.gtiit.game2048.Board.Direction direction40 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean41 = cell38.equals((java.lang.Object) direction40);
        java.lang.String str42 = cell38.toString();
        boolean boolean43 = cell38.isEmpty();
        boolean boolean44 = cell38.isEmpty();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Board.Direction direction48 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean49 = cell46.equals((java.lang.Object) direction48);
        java.lang.String str50 = cell46.toString();
        java.lang.String str51 = cell46.toString();
        int int52 = cell46.getValue();
        java.lang.String str53 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position60 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str61 = position60.toString();
        int int62 = position60.row();
        boolean boolean63 = cell55.equals((java.lang.Object) position60);
        boolean boolean64 = cell46.equals((java.lang.Object) boolean63);
        int int65 = cell46.getValue();
        boolean boolean66 = cell38.canMergeWith(cell46);
        boolean boolean67 = cell20.canMergeWith(cell38);
        int int68 = cell38.getValue();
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
        org.junit.Assert.assertTrue("'" + direction40 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction40.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + direction48 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction48.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "(35, 0)" + "'", str61, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 35 + "'", int62 == 35);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (byte) 10, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        boolean boolean10 = cell4.isEmpty();
        java.lang.String str11 = cell4.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell8.canMergeWith(cell11);
        java.lang.Object obj15 = null;
        boolean boolean16 = cell11.equals(obj15);
        boolean boolean17 = cell11.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, (-1), cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (byte) 1);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (byte) 10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str21 = cell20.toString();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell23.canMergeWith(cell27);
        java.lang.Object obj31 = null;
        boolean boolean32 = cell27.equals(obj31);
        boolean boolean33 = cell20.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell34 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean35 = cell27.equals((java.lang.Object) cell34);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell37.canMergeWith(cell39);
        int int43 = cell39.getValue();
        boolean boolean44 = cell34.canMergeWith(cell39);
        boolean boolean45 = cell11.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str48 = cell47.toString();
        cn.edu.gtiit.game2048.Board.Direction direction49 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean50 = cell47.equals((java.lang.Object) direction49);
        int int51 = cell47.getValue();
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        boolean boolean59 = cell53.canMergeWith(cell56);
        java.lang.String str60 = cell56.toString();
        boolean boolean61 = cell47.equals((java.lang.Object) cell56);
        boolean boolean62 = cell11.canMergeWith(cell47);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell63 = cell4.mergeWith(cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + direction49 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction49.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        java.lang.String str11 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        boolean boolean22 = cell17.equals((java.lang.Object) 100.0f);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Board.Direction direction26 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean27 = cell24.equals((java.lang.Object) direction26);
        java.lang.String str28 = cell24.toString();
        boolean boolean29 = cell24.isEmpty();
        java.lang.String str30 = cell24.toString();
        boolean boolean32 = cell24.equals((java.lang.Object) 1L);
        java.lang.String str33 = cell24.toString();
        boolean boolean34 = cell17.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell39.canMergeWith(cell43);
        java.lang.Object obj47 = null;
        boolean boolean48 = cell43.equals(obj47);
        boolean boolean49 = cell36.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Cell cell50 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean51 = cell43.equals((java.lang.Object) cell50);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell53.canMergeWith(cell55);
        int int59 = cell55.getValue();
        boolean boolean60 = cell50.canMergeWith(cell55);
        boolean boolean61 = cell17.canMergeWith(cell55);
        java.lang.String str62 = cell17.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell63 = cell1.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + direction26 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction26.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), (long) 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveUp();
        boolean boolean11 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        java.lang.Class<?> wildcardClass3 = cell1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        int int7 = board6.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(52, (int) (byte) 10);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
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
        boolean boolean13 = board2.moveRight();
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
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) (byte) 10);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell(97, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) 'a', (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        int int4 = position2.row();
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 1, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        java.lang.Object obj19 = null;
        boolean boolean20 = cell15.equals(obj19);
        boolean boolean21 = cell8.canMergeWith(cell15);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Board.Position position32 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean33 = cell26.equals((java.lang.Object) '4');
        boolean boolean34 = cell15.canMergeWith(cell26);
        boolean boolean35 = position2.equals((java.lang.Object) cell26);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 0)" + "'", str3, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(10, 0)" + "'", str4, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(10, 0)" + "'", str5, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(10, 0)" + "'", str6, "(10, 0)");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        java.lang.String str11 = cell5.toString();
        boolean boolean12 = cell5.isEmpty();
        boolean boolean13 = cell5.isEmpty();
        java.lang.String str14 = cell5.toString();
        java.lang.String str15 = cell5.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        java.lang.String str5 = board2.toString();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n" + "'", str5, "Score: 4\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     4|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.moveRight();
        boolean boolean4 = board2.moveUp();
        java.lang.String str5 = board2.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 4\n+------+------+------+------+\n|      |      |      |     4|\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n" + "'", str5, "Score: 4\n+------+------+------+------+\n|      |      |      |     4|\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n");
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveRight();
        int int9 = board2.getSize();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (-1));
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, -1)" + "'", str3, "(97, -1)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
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
        int int20 = cell17.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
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
        boolean boolean39 = cell2.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, 52);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        int int8 = board7.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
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
        boolean boolean27 = cell20.isEmpty();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean34 = cell32.equals((java.lang.Object) (-1L));
        boolean boolean35 = cell29.canMergeWith(cell32);
        java.lang.String str36 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str39 = cell38.toString();
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell38.canMergeWith(cell41);
        java.lang.Object obj45 = null;
        boolean boolean46 = cell41.equals(obj45);
        boolean boolean47 = cell41.isEmpty();
        boolean boolean48 = cell32.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str51 = cell50.toString();
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean55 = cell53.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean59 = cell57.equals((java.lang.Object) (-1L));
        boolean boolean60 = cell53.canMergeWith(cell57);
        java.lang.Object obj61 = null;
        boolean boolean62 = cell57.equals(obj61);
        boolean boolean63 = cell50.canMergeWith(cell57);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean71 = cell69.equals((java.lang.Object) (-1L));
        boolean boolean72 = cell65.canMergeWith(cell69);
        cn.edu.gtiit.game2048.Cell cell74 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell76 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean78 = cell76.equals((java.lang.Object) (-1L));
        boolean boolean79 = cell74.canMergeWith(cell76);
        boolean boolean80 = cell69.canMergeWith(cell74);
        boolean boolean82 = cell69.equals((java.lang.Object) (short) 0);
        boolean boolean83 = cell50.canMergeWith(cell69);
        boolean boolean84 = cell32.canMergeWith(cell69);
        boolean boolean85 = cell20.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', 97, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 97) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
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
        boolean boolean26 = cell15.isEmpty();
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
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Board.Direction direction9 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean10 = cell7.equals((java.lang.Object) direction9);
        boolean boolean11 = position2.equals((java.lang.Object) direction9);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + direction9 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction9.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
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
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean18 = cell1.equals((java.lang.Object) 'a');
        boolean boolean20 = cell1.equals((java.lang.Object) "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position2.equals(obj5);
        int int7 = position2.row();
        int int8 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) (byte) 0);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(1, 0)" + "'", str4, "(1, 0)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) ' ');
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 0);
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2 + "'", int3 == 2);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getMaxValue();
        int int11 = board9.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board5.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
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
        cn.edu.gtiit.game2048.Cell cell18 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean19 = cell2.canMergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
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
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean8 = board7.isLosingBoard();
        boolean boolean9 = board2.equals((java.lang.Object) board7);
        java.lang.String str10 = board2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str10, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        int int8 = board2.getSize();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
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
        java.lang.String str65 = cell12.toString();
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
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        java.lang.String str6 = board2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        cn.edu.gtiit.game2048.Board board12 = new cn.edu.gtiit.game2048.Board(board10);
        int int13 = board10.getScore();
        int int14 = board10.getSize();
        cn.edu.gtiit.game2048.Board board15 = new cn.edu.gtiit.game2048.Board(board10);
        boolean boolean16 = board2.equals((java.lang.Object) board15);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 35 + "'", int14 == 35);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 1073741824);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell11.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board7.setCell(97, (int) (short) 0, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 0) is out of bounds for a board of size 52");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        java.lang.String str3 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getSize();
        cn.edu.gtiit.game2048.Cell cell13 = null;
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell(3, 2048, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (3, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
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
        boolean boolean12 = board2.moveUp();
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
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean8 = board7.isWinningBoard();
        boolean boolean9 = board7.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) boolean9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, (int) (short) -1);
        int int3 = position2.row();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getScore();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(100, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position2.equals(obj5);
        int int7 = position2.row();
        int int8 = position2.col();
        java.lang.String str9 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 0)" + "'", str9, "(35, 0)");
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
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
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell32.canMergeWith(cell35);
        java.lang.String str39 = cell32.toString();
        java.lang.String str40 = cell32.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell41 = cell0.mergeWith(cell32);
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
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
        boolean boolean12 = board11.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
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
        cn.edu.gtiit.game2048.Board board17 = new cn.edu.gtiit.game2048.Board(board10);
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
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveUp();
        boolean boolean12 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) -1);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, (int) (short) 0);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (long) (short) 10);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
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
        boolean boolean18 = cell5.equals((java.lang.Object) (short) 0);
        boolean boolean19 = cell5.isEmpty();
        int int20 = cell5.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.moveLeft();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean14 = board13.addRandomTile();
        boolean boolean15 = board13.isLosingBoard();
        boolean boolean16 = board13.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board10.equals((java.lang.Object) boolean16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean9 = cell6.equals((java.lang.Object) direction8);
        java.lang.String str10 = cell6.toString();
        boolean boolean11 = cell6.isEmpty();
        java.lang.String str12 = cell6.toString();
        boolean boolean14 = cell6.equals((java.lang.Object) 1L);
        java.lang.String str15 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str18 = cell17.toString();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean20 = cell17.equals((java.lang.Object) direction19);
        java.lang.String str21 = cell17.toString();
        java.lang.String str22 = cell17.toString();
        int int23 = cell17.getValue();
        java.lang.String str24 = cell17.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell26.canMergeWith(cell30);
        java.lang.Object obj34 = null;
        boolean boolean35 = cell30.equals(obj34);
        boolean boolean36 = cell17.canMergeWith(cell30);
        boolean boolean37 = cell6.canMergeWith(cell17);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean38 = board2.equals((java.lang.Object) boolean37);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test434");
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
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell25.canMergeWith(cell29);
        java.lang.Object obj33 = null;
        boolean boolean34 = cell29.equals(obj33);
        boolean boolean35 = cell29.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell36 = cell4.mergeWith(cell29);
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
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 52);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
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
        boolean boolean12 = board2.hasEmptyCells();
        boolean boolean13 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int6 = board5.getScore();
        boolean boolean7 = board5.moveUp();
        boolean boolean8 = board5.moveDown();
        boolean boolean9 = board5.moveRight();
        int int10 = board5.getScore();
        boolean boolean11 = board5.moveLeft();
        boolean boolean12 = board2.equals((java.lang.Object) board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveRight();
        boolean boolean9 = board2.moveRight();
        boolean boolean10 = board2.moveDown();
        boolean boolean11 = board2.isWinningBoard();
        boolean boolean12 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) 0.0d);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str9 = position8.toString();
        int int10 = position8.row();
        java.lang.String str11 = position8.toString();
        boolean boolean12 = position2.equals((java.lang.Object) position8);
        int int13 = position2.row();
        int int14 = position2.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 0)" + "'", str9, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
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
        boolean boolean28 = board18.isLosingBoard();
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
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell6 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean11 = cell8.equals((java.lang.Object) direction10);
        java.lang.String str12 = cell8.toString();
        boolean boolean13 = cell8.isEmpty();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean18 = cell15.equals((java.lang.Object) direction17);
        java.lang.Class<?> wildcardClass19 = direction17.getClass();
        boolean boolean20 = cell8.equals((java.lang.Object) direction17);
        boolean boolean21 = cell6.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str28 = cell27.toString();
        cn.edu.gtiit.game2048.Cell cell30 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean32 = cell30.equals((java.lang.Object) (-1L));
        boolean boolean33 = cell27.canMergeWith(cell30);
        java.lang.String str34 = cell30.toString();
        boolean boolean35 = cell23.canMergeWith(cell30);
        boolean boolean36 = cell6.canMergeWith(cell30);
        boolean boolean37 = cell6.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell39.canMergeWith(cell42);
        boolean boolean46 = cell39.isEmpty();
        boolean boolean47 = cell6.equals((java.lang.Object) cell39);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', (int) (short) -1, cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, -1) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        int int5 = position2.col();
        int int6 = position2.row();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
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
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean21 = cell19.equals((java.lang.Object) (-1L));
        boolean boolean22 = cell16.canMergeWith(cell19);
        cn.edu.gtiit.game2048.Board.Position position25 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean26 = cell19.equals((java.lang.Object) '4');
        boolean boolean27 = cell8.canMergeWith(cell19);
        int int28 = cell19.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveDown();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) 'a', (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 32) is out of bounds for a board of size 2");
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
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test451");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell9 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean14 = cell11.equals((java.lang.Object) direction13);
        java.lang.String str15 = cell11.toString();
        boolean boolean16 = cell11.isEmpty();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = cell18.equals((java.lang.Object) direction20);
        java.lang.Class<?> wildcardClass22 = direction20.getClass();
        boolean boolean23 = cell11.equals((java.lang.Object) direction20);
        boolean boolean24 = cell9.canMergeWith(cell11);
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
        boolean boolean46 = cell9.canMergeWith(cell29);
        java.lang.String str47 = cell29.toString();
        boolean boolean48 = cell1.equals((java.lang.Object) str47);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + direction13 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction13.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(wildcardClass22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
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
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        boolean boolean6 = cell1.isEmpty();
        boolean boolean7 = cell1.isEmpty();
        java.lang.String str8 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        java.lang.String str3 = board2.toString();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        cn.edu.gtiit.game2048.Board board7 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean8 = board7.isLosingBoard();
        boolean boolean9 = board2.equals((java.lang.Object) board7);
        int int10 = board2.getScore();
        boolean boolean11 = board2.addRandomTile();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str3, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getSize();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        int int10 = board9.getScore();
        boolean boolean11 = board9.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 0);
        cn.edu.gtiit.game2048.Board board3 = new cn.edu.gtiit.game2048.Board(board2);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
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
        boolean boolean12 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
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
        java.lang.Object obj38 = null;
        boolean boolean39 = cell15.equals(obj38);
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
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveUp();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean10 = board9.isLosingBoard();
        int int11 = board9.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell5.equals((java.lang.Object) 100.0f);
        java.lang.String str11 = cell5.toString();
        boolean boolean12 = cell5.isEmpty();
        boolean boolean13 = cell5.isEmpty();
        java.lang.String str14 = cell5.toString();
        int int15 = cell5.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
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
        java.lang.String str23 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str26 = cell25.toString();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell25.canMergeWith(cell28);
        java.lang.Object obj32 = null;
        boolean boolean33 = cell28.equals(obj32);
        boolean boolean34 = cell28.isEmpty();
        boolean boolean35 = cell19.canMergeWith(cell28);
        cn.edu.gtiit.game2048.Cell cell37 = new cn.edu.gtiit.game2048.Cell(1073741824);
        boolean boolean38 = cell19.canMergeWith(cell37);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 0, (-1), cell37);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, -1) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) ' ');
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 32);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.isWinningBoard();
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 1073741824);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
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
        int int24 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str27 = cell26.toString();
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell26.canMergeWith(cell29);
        boolean boolean33 = cell26.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell34 = cell1.mergeWith(cell26);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        boolean boolean5 = position2.equals((java.lang.Object) 0.0d);
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str9 = position8.toString();
        int int10 = position8.row();
        java.lang.String str11 = position8.toString();
        boolean boolean12 = position2.equals((java.lang.Object) position8);
        int int13 = position8.col();
        int int14 = position8.col();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 0)" + "'", str9, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 0)" + "'", str11, "(35, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getSize();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveRight();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board6.isLosingBoard();
        boolean boolean8 = board6.moveRight();
        boolean boolean9 = board6.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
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
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell21.canMergeWith(cell24);
        java.lang.String str28 = cell21.toString();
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
        cn.edu.gtiit.game2048.Cell cell44 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean45 = cell37.equals((java.lang.Object) cell44);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell47.canMergeWith(cell49);
        int int53 = cell49.getValue();
        boolean boolean54 = cell44.canMergeWith(cell49);
        boolean boolean55 = cell21.canMergeWith(cell44);
        boolean boolean56 = cell10.canMergeWith(cell44);
        int int57 = cell10.getValue();
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean65 = cell63.equals((java.lang.Object) (-1L));
        boolean boolean66 = cell59.canMergeWith(cell63);
        boolean boolean68 = cell63.equals((java.lang.Object) 100.0f);
        java.lang.String str69 = cell63.toString();
        boolean boolean70 = cell63.isEmpty();
        boolean boolean71 = cell63.isEmpty();
        boolean boolean72 = cell10.canMergeWith(cell63);
        java.lang.Class<?> wildcardClass73 = cell63.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(wildcardClass73);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Board.Position position3 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int4 = position3.col();
        java.lang.Object obj5 = null;
        boolean boolean6 = position3.equals(obj5);
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position(1073741824, (int) 'a');
        boolean boolean10 = position3.equals((java.lang.Object) 1073741824);
        boolean boolean11 = cell0.equals((java.lang.Object) 1073741824);
        cn.edu.gtiit.game2048.Cell cell12 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Board.Direction direction16 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean17 = cell14.equals((java.lang.Object) direction16);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Board.Direction direction23 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean24 = cell21.equals((java.lang.Object) direction23);
        java.lang.Class<?> wildcardClass25 = direction23.getClass();
        boolean boolean26 = cell14.equals((java.lang.Object) direction23);
        boolean boolean27 = cell12.canMergeWith(cell14);
        boolean boolean28 = cell14.isEmpty();
        int int29 = cell14.getValue();
        cn.edu.gtiit.game2048.Cell cell30 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Board.Direction direction34 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean35 = cell32.equals((java.lang.Object) direction34);
        java.lang.String str36 = cell32.toString();
        boolean boolean37 = cell32.isEmpty();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Board.Direction direction41 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean42 = cell39.equals((java.lang.Object) direction41);
        java.lang.Class<?> wildcardClass43 = direction41.getClass();
        boolean boolean44 = cell32.equals((java.lang.Object) direction41);
        boolean boolean45 = cell30.canMergeWith(cell32);
        boolean boolean46 = cell32.isEmpty();
        int int47 = cell32.getValue();
        boolean boolean48 = cell14.canMergeWith(cell32);
        boolean boolean49 = cell0.canMergeWith(cell32);
        cn.edu.gtiit.game2048.Cell cell50 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str53 = cell52.toString();
        cn.edu.gtiit.game2048.Board.Direction direction54 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean55 = cell52.equals((java.lang.Object) direction54);
        java.lang.String str56 = cell52.toString();
        boolean boolean57 = cell52.isEmpty();
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str60 = cell59.toString();
        cn.edu.gtiit.game2048.Board.Direction direction61 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean62 = cell59.equals((java.lang.Object) direction61);
        java.lang.Class<?> wildcardClass63 = direction61.getClass();
        boolean boolean64 = cell52.equals((java.lang.Object) direction61);
        boolean boolean65 = cell50.canMergeWith(cell52);
        boolean boolean66 = cell52.isEmpty();
        int int67 = cell52.getValue();
        cn.edu.gtiit.game2048.Cell cell68 = cn.edu.gtiit.game2048.Cell.EMPTY;
        cn.edu.gtiit.game2048.Cell cell70 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str71 = cell70.toString();
        cn.edu.gtiit.game2048.Board.Direction direction72 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean73 = cell70.equals((java.lang.Object) direction72);
        java.lang.String str74 = cell70.toString();
        boolean boolean75 = cell70.isEmpty();
        cn.edu.gtiit.game2048.Cell cell77 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str78 = cell77.toString();
        cn.edu.gtiit.game2048.Board.Direction direction79 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean80 = cell77.equals((java.lang.Object) direction79);
        java.lang.Class<?> wildcardClass81 = direction79.getClass();
        boolean boolean82 = cell70.equals((java.lang.Object) direction79);
        boolean boolean83 = cell68.canMergeWith(cell70);
        boolean boolean84 = cell70.isEmpty();
        int int85 = cell70.getValue();
        boolean boolean86 = cell52.canMergeWith(cell70);
        boolean boolean87 = cell0.equals((java.lang.Object) boolean86);
        cn.edu.gtiit.game2048.Cell cell89 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str90 = cell89.toString();
        boolean boolean91 = cell89.isEmpty();
        java.lang.String str92 = cell89.toString();
        boolean boolean93 = cell0.equals((java.lang.Object) str92);
        cn.edu.gtiit.game2048.Cell cell95 = new cn.edu.gtiit.game2048.Cell(32);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell96 = cell0.mergeWith(cell95);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction16.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + direction23 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction23.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(wildcardClass25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + direction34 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction34.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + direction41 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction41.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(wildcardClass43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + direction54 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction54.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + direction61 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction61.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(wildcardClass63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertTrue("'" + direction72 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction72.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + direction79 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction79.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(wildcardClass81);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertTrue("'" + int85 + "' != '" + 0 + "'", int85 == 0);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "." + "'", str90, ".");
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + true + "'", boolean91 == true);
        org.junit.Assert.assertEquals("'" + str92 + "' != '" + "." + "'", str92, ".");
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n" + "'", str4, "Score: 0\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|      |      |      |      |\n+------+------+------+------+\n|     2|      |      |      |\n+------+------+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (short) -1);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveRight();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        int int6 = board2.getSize();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell5 = board2.getCell(1, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, -1) is out of bounds for a board of size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.hasEmptyCells();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        int int9 = board2.getSize();
        boolean boolean10 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str15 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell14.canMergeWith(cell17);
        java.lang.String str21 = cell14.toString();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell23.canMergeWith(cell27);
        boolean boolean32 = cell23.equals((java.lang.Object) (byte) 100);
        java.lang.String str33 = cell23.toString();
        java.lang.String str34 = cell23.toString();
        boolean boolean35 = cell23.isEmpty();
        boolean boolean36 = cell14.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell38.canMergeWith(cell42);
        boolean boolean47 = cell42.equals((java.lang.Object) 100.0f);
        java.lang.String str48 = cell42.toString();
        boolean boolean49 = cell14.canMergeWith(cell42);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, 0, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 0) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board board5 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.moveUp();
        java.lang.String str8 = board2.toString();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|      |     4|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '4', (long) 52);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.moveRight();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        int int12 = position11.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) int12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board8 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean9 = board8.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getScore();
        int int9 = board2.getSize();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Position position10 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 100);
        boolean boolean11 = cell4.equals((java.lang.Object) '4');
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell13.isEmpty();
        java.lang.String str17 = cell13.toString();
        boolean boolean18 = cell4.canMergeWith(cell13);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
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
        int int15 = cell4.getValue();
        java.lang.String str16 = cell4.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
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
        boolean boolean12 = board2.hasEmptyCells();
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
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell29.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell38.canMergeWith(cell40);
        boolean boolean44 = cell33.canMergeWith(cell38);
        boolean boolean46 = cell33.equals((java.lang.Object) (short) 0);
        boolean boolean47 = cell14.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Board.Position position54 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str55 = position54.toString();
        int int56 = position54.row();
        boolean boolean57 = cell49.equals((java.lang.Object) position54);
        boolean boolean58 = cell14.canMergeWith(cell49);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean59 = board2.equals((java.lang.Object) boolean58);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "(35, 0)" + "'", str55, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 35 + "'", int56 == 35);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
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
        boolean boolean18 = cell5.equals((java.lang.Object) (short) 0);
        boolean boolean19 = cell5.isEmpty();
        java.lang.Class<?> wildcardClass20 = cell5.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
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
        boolean boolean19 = cell12.isEmpty();
        int int20 = cell12.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell1.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean5 = board2.moveRight();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board(board2);
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.hasEmptyCells();
        int int10 = board2.getScore();
        boolean boolean11 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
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
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str22 = cell21.toString();
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell21.canMergeWith(cell24);
        java.lang.String str28 = cell21.toString();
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
        cn.edu.gtiit.game2048.Cell cell44 = cn.edu.gtiit.game2048.Cell.EMPTY;
        boolean boolean45 = cell37.equals((java.lang.Object) cell44);
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell47.canMergeWith(cell49);
        int int53 = cell49.getValue();
        boolean boolean54 = cell44.canMergeWith(cell49);
        boolean boolean55 = cell21.canMergeWith(cell44);
        boolean boolean56 = cell10.canMergeWith(cell44);
        java.lang.String str57 = cell44.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        java.lang.String str7 = position2.toString();
        int int8 = position2.col();
        int int9 = position2.col();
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
        boolean boolean26 = cell12.isEmpty();
        int int27 = cell12.getValue();
        boolean boolean28 = position2.equals((java.lang.Object) cell12);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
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
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Board board4 = new cn.edu.gtiit.game2048.Board(board2);
        int int5 = board2.getScore();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }
}

