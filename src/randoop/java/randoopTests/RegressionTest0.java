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
        cn.edu.gtiit.game2048.Board.Direction direction0 = cn.edu.gtiit.game2048.Board.Direction.DOWN;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.DOWN + "'", direction0.equals(cn.edu.gtiit.game2048.Board.Direction.DOWN));
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        int int0 = cn.edu.gtiit.game2048.Cell.MAX_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 1073741824 + "'", int0 == 1073741824);
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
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
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        int int0 = cn.edu.gtiit.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        int int0 = cn.edu.gtiit.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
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
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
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
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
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
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        java.lang.Class<?> wildcardClass9 = cell1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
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
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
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
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.Class<?> wildcardClass5 = direction3.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell9.canMergeWith(cell11);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell1.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean11 = cell8.equals((java.lang.Object) direction10);
        java.lang.String str12 = cell8.toString();
        java.lang.String str13 = cell8.toString();
        int int14 = cell8.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1, (int) '#', cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (short) 1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.equals((java.lang.Object) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Long cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Long is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((-1), (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 52) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Board.Direction direction13 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean14 = cell11.equals((java.lang.Object) direction13);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((-1), (int) (short) 0, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + direction13 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction13.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = cell3.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell12.canMergeWith(cell15);
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell15.isEmpty();
        boolean boolean21 = cell8.equals((java.lang.Object) cell15);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) (byte) 100, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = board2.equals((java.lang.Object) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Long cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Long is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell10.canMergeWith(cell12);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 10, 2048, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 2048) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 0, (long) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, (int) 'a');
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(2048, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean11 = cell8.equals((java.lang.Object) direction10);
        java.lang.String str12 = cell8.toString();
        java.lang.String str13 = cell8.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, (int) (short) 100, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Direction direction5 = cn.edu.gtiit.game2048.Board.Direction.UP;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.equals((java.lang.Object) direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Direction cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Direction and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + direction5 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction5.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int6 = position5.row();
        boolean boolean7 = position2.equals((java.lang.Object) int6);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.Class<?> wildcardClass7 = position6.getClass();
        boolean boolean8 = position2.equals((java.lang.Object) position6);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertNotNull(wildcardClass7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell12.canMergeWith(cell14);
        int int18 = cell14.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, 1073741824, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 1073741824) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0f));
        boolean boolean6 = position2.equals((java.lang.Object) 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        int int7 = board2.getScore();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell9.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell16.canMergeWith(cell18);
        boolean boolean22 = cell9.canMergeWith(cell16);
        int int23 = cell9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(35, (int) (short) 1, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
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
        java.lang.Class<?> wildcardClass21 = cell14.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(10, (int) 'a');
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(100, (int) (byte) -1);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.equals((java.lang.Object) 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell11.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell4.mergeWith(cell11);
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int8 = position7.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) int8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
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
        java.lang.String str17 = cell10.toString();
        boolean boolean18 = cell10.isEmpty();
        java.lang.Class<?> wildcardClass19 = cell10.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell5 = null;
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = cell1.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(1073741824);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) '4');
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, 52)" + "'", str3, "(97, 52)");
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.col();
        int int9 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = cell10.equals((java.lang.Object) direction14);
        java.lang.Object obj16 = null;
        boolean boolean17 = cell10.equals(obj16);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell1.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.equals((java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Short cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Short is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.equals((java.lang.Object) 100.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Float cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Float is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.row();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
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
        java.lang.String str17 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell19.canMergeWith(cell22);
        java.lang.String str26 = cell22.toString();
        boolean boolean27 = cell22.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell28 = cell10.mergeWith(cell22);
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) ' ', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 97) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean8 = cell6.equals((java.lang.Object) (-1L));
        boolean boolean9 = cell4.canMergeWith(cell6);
        int int10 = cell6.getValue();
        boolean boolean11 = cell6.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) boolean11);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.moveRight();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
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
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell23.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell32.canMergeWith(cell34);
        boolean boolean38 = cell27.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell39 = cell1.mergeWith(cell27);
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell(0, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int12 = board11.getScore();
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
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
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
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str23 = cell22.toString();
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell22.canMergeWith(cell25);
        java.lang.String str29 = cell25.toString();
        boolean boolean30 = cell25.isEmpty();
        boolean boolean31 = cell18.equals((java.lang.Object) cell25);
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
        boolean boolean50 = cell37.equals((java.lang.Object) 1.0f);
        boolean boolean51 = cell25.canMergeWith(cell37);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean55 = cell53.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell57 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str58 = cell57.toString();
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean62 = cell60.equals((java.lang.Object) (-1L));
        boolean boolean63 = cell57.canMergeWith(cell60);
        java.lang.String str64 = cell60.toString();
        boolean boolean65 = cell60.isEmpty();
        boolean boolean66 = cell53.equals((java.lang.Object) cell60);
        boolean boolean67 = cell25.canMergeWith(cell53);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell68 = cell10.mergeWith(cell25);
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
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
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2, 0, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 1073741824);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0f));
        java.lang.Class<?> wildcardClass5 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str9 = cell8.toString();
        cn.edu.gtiit.game2048.Board.Direction direction10 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean11 = cell8.equals((java.lang.Object) direction10);
        int int12 = cell8.getValue();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell18.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell27.canMergeWith(cell29);
        boolean boolean33 = cell22.canMergeWith(cell27);
        boolean boolean34 = cell14.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str37 = cell36.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        boolean boolean42 = cell36.canMergeWith(cell39);
        boolean boolean43 = cell14.canMergeWith(cell36);
        boolean boolean44 = cell8.canMergeWith(cell36);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (byte) 10, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + direction10 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction10.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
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
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell33 = cell23.mergeWith(cell32);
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
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        java.lang.String str7 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell8.canMergeWith(cell12);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell16 = cell3.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        java.lang.Class<?> wildcardClass5 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        java.lang.Class<?> wildcardClass11 = cell1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        int int10 = cell7.getValue();
        boolean boolean11 = cell7.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, (int) (short) 100, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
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
            board2.setCell((int) (short) -1, 1073741824, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1073741824) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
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
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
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
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell24.canMergeWith(cell26);
        java.lang.Object obj30 = null;
        boolean boolean31 = cell24.equals(obj30);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell32 = cell8.mergeWith(cell24);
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
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) (byte) 1, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 3) is out of bounds for a board of size 2");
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
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Board.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board2.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Direction should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position8 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean10 = position8.equals((java.lang.Object) (-1.0d));
        int int11 = position8.col();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board2.equals((java.lang.Object) position8);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Board$Position cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Board$Position and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 10 + "'", int11 == 10);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        java.lang.String str9 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean19 = cell14.equals((java.lang.Object) direction18);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell20 = cell4.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + direction18 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction18.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        boolean boolean9 = position2.equals((java.lang.Object) 0);
        java.lang.String str10 = position2.toString();
        int int11 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell(0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 4) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        int int6 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        java.lang.String str17 = cell13.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (short) 1, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getScore();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        boolean boolean9 = position2.equals((java.lang.Object) 0);
        java.lang.String str10 = position2.toString();
        java.lang.String str11 = position2.toString();
        int int12 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) '4');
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
        java.lang.String str5 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) ' ', (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 0)" + "'", str4, "(35, 0)");
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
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
        boolean boolean36 = cell20.equals((java.lang.Object) (byte) 10);
        java.lang.String str37 = cell20.toString();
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
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        int int6 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        boolean boolean19 = cell11.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) (byte) 1, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveDown();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isLosingBoard();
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
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(1073741824);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2, (int) '4', cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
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
        boolean boolean16 = cell7.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = cell1.mergeWith(cell7);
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1);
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
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveDown();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean18 = cell13.equals((java.lang.Object) direction17);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) '#', cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 35) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.lang.String str6 = board2.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(2048, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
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
        java.lang.String str34 = cell4.toString();
        java.lang.Class<?> wildcardClass35 = cell4.getClass();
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
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(wildcardClass35);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveRight();
        int int6 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        boolean boolean9 = cell4.isEmpty();
        java.lang.Class<?> wildcardClass10 = cell4.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int10 = board9.getScore();
        int int11 = board9.getScore();
        int int12 = board9.getMaxValue();
        boolean boolean13 = board9.isFull();
        java.lang.String str14 = board9.toString();
        boolean boolean15 = board9.addRandomTile();
        boolean boolean16 = board9.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board2.equals((java.lang.Object) boolean16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str14, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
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
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell43.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell52.canMergeWith(cell54);
        boolean boolean58 = cell47.canMergeWith(cell52);
        boolean boolean59 = cell39.canMergeWith(cell52);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell60 = cell29.mergeWith(cell52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str4, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (short) -1, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        java.lang.Object obj10 = null;
        boolean boolean11 = cell4.equals(obj10);
        boolean boolean12 = cell4.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, 1073741824);
        int int3 = position2.col();
        int int4 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1073741824 + "'", int3 == 1073741824);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1073741824 + "'", int4 == 1073741824);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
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
        java.lang.String str30 = cell26.toString();
        boolean boolean31 = cell26.isEmpty();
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
        boolean boolean54 = cell26.equals((java.lang.Object) boolean53);
        int int55 = cell26.getValue();
        java.lang.String str56 = cell26.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell57 = cell1.mergeWith(cell26);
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
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        java.lang.String str9 = board2.toString();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str9, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', 2048);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int12 = board11.getScore();
        int int13 = board11.getScore();
        int int14 = board11.getMaxValue();
        boolean boolean15 = board11.isFull();
        java.lang.String str16 = board11.toString();
        boolean boolean17 = board11.addRandomTile();
        boolean boolean18 = board11.isLosingBoard();
        boolean boolean19 = board11.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = board2.equals((java.lang.Object) boolean19);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 2 + "'", int14 == 2);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str16, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        boolean boolean20 = cell7.equals((java.lang.Object) cell14);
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
        boolean boolean39 = cell26.equals((java.lang.Object) 1.0f);
        boolean boolean40 = cell14.canMergeWith(cell26);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str47 = cell46.toString();
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        boolean boolean52 = cell46.canMergeWith(cell49);
        java.lang.String str53 = cell49.toString();
        boolean boolean54 = cell49.isEmpty();
        boolean boolean55 = cell42.equals((java.lang.Object) cell49);
        boolean boolean56 = cell14.canMergeWith(cell42);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell57 = cell1.mergeWith(cell42);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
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
        java.lang.Class<?> wildcardClass42 = cell11.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass42);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(35, (long) (-1));
        int int3 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, 100L);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getSize();
        cn.edu.gtiit.game2048.Board.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Direction should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell22.canMergeWith(cell24);
        boolean boolean28 = cell17.canMergeWith(cell22);
        boolean boolean29 = cell9.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        boolean boolean38 = cell9.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Board.Position position41 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean43 = position41.equals((java.lang.Object) (-1.0d));
        int int44 = position41.col();
        cn.edu.gtiit.game2048.Board.Direction direction45 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean46 = position41.equals((java.lang.Object) direction45);
        boolean boolean48 = position41.equals((java.lang.Object) 0);
        int int49 = position41.row();
        boolean boolean50 = cell31.equals((java.lang.Object) position41);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean54 = cell52.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str57 = cell56.toString();
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        boolean boolean62 = cell56.canMergeWith(cell59);
        java.lang.String str63 = cell59.toString();
        boolean boolean64 = cell59.isEmpty();
        boolean boolean65 = cell52.equals((java.lang.Object) cell59);
        boolean boolean66 = position41.equals((java.lang.Object) cell59);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2, (int) 'a', cell59);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2, 97) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 10 + "'", int44 == 10);
        org.junit.Assert.assertTrue("'" + direction45 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction45.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 35 + "'", int49 == 35);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((-1), 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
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
        boolean boolean12 = board2.addRandomTile();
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
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.isLosingBoard();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        boolean boolean4 = cell1.isEmpty();
        java.lang.Class<?> wildcardClass5 = cell1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getScore();
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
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
        boolean boolean15 = cell8.isEmpty();
        java.lang.Class<?> wildcardClass16 = cell8.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) '4');
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.col();
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        int int7 = cell3.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(2048);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = cell3.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        int int6 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (byte) 0);
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        boolean boolean10 = cell4.canMergeWith(cell7);
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        boolean boolean13 = position2.equals(obj11);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveRight();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (byte) 100, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 32) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.Object obj4 = null;
        boolean boolean5 = position2.equals(obj4);
        int int6 = position2.col();
        int int7 = position2.row();
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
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
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell32.canMergeWith(cell35);
        java.lang.String str39 = cell35.toString();
        boolean boolean40 = cell35.isEmpty();
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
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
        boolean boolean62 = cell42.canMergeWith(cell55);
        boolean boolean63 = cell35.equals((java.lang.Object) boolean62);
        int int64 = cell35.getValue();
        java.lang.String str65 = cell35.toString();
        boolean boolean66 = cell23.equals((java.lang.Object) str65);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell(2048, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 4) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell14.canMergeWith(cell18);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell25 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean27 = cell25.equals((java.lang.Object) (-1L));
        boolean boolean28 = cell23.canMergeWith(cell25);
        boolean boolean29 = cell18.canMergeWith(cell23);
        boolean boolean30 = cell10.canMergeWith(cell23);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str33 = cell32.toString();
        cn.edu.gtiit.game2048.Cell cell35 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean37 = cell35.equals((java.lang.Object) (-1L));
        boolean boolean38 = cell32.canMergeWith(cell35);
        boolean boolean39 = cell10.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, 35, cell32);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) -1, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.Class<?> wildcardClass4 = position2.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 0)" + "'", str3, "(-1, 0)");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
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
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell10.canMergeWith(cell14);
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell19.canMergeWith(cell21);
        boolean boolean25 = cell14.canMergeWith(cell19);
        boolean boolean27 = cell14.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell29.canMergeWith(cell31);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        boolean boolean41 = cell36.canMergeWith(cell38);
        boolean boolean42 = cell29.canMergeWith(cell36);
        boolean boolean43 = cell14.equals((java.lang.Object) cell36);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell44 = cell1.mergeWith(cell14);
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell13 = null;
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (short) 0, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for a board of size 2");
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
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell(0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        java.lang.String str8 = position2.toString();
        int int9 = position2.col();
        int int10 = position2.col();
        int int11 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 35 + "'", int11 == 35);
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.row();
        java.lang.String str4 = position2.toString();
        int int5 = position2.row();
        java.lang.String str6 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(0, 1)" + "'", str4, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 1)" + "'", str6, "(0, 1)");
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveDown();
        boolean boolean4 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.row();
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveDown();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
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
        boolean boolean21 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str24 = cell23.toString();
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean28 = cell26.equals((java.lang.Object) (-1L));
        boolean boolean29 = cell23.canMergeWith(cell26);
        java.lang.String str30 = cell26.toString();
        boolean boolean31 = cell26.isEmpty();
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str34 = cell33.toString();
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell33.canMergeWith(cell36);
        java.lang.String str40 = cell36.toString();
        boolean boolean41 = cell36.isEmpty();
        boolean boolean42 = cell26.canMergeWith(cell36);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell43 = cell4.mergeWith(cell26);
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.lang.String str6 = board2.toString();
        int int7 = board2.getSize();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str12 = cell11.toString();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        boolean boolean17 = cell11.canMergeWith(cell14);
        java.lang.String str18 = cell14.toString();
        java.lang.String str19 = cell14.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, 4, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 4) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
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
        java.lang.Class<?> wildcardClass43 = position33.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass43);
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) (byte) 0);
        int int3 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) 35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = position2.equals((java.lang.Object) boolean7);
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isLosingBoard();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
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
        boolean boolean42 = cell11.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.Object obj7 = null;
        boolean boolean8 = cell1.equals(obj7);
        java.lang.Class<?> wildcardClass9 = cell1.getClass();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getMaxValue();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell11.canMergeWith(cell15);
        boolean boolean19 = cell11.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 100, (int) ' ', cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 32) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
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
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str67 = cell66.toString();
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean71 = cell69.equals((java.lang.Object) (-1L));
        boolean boolean72 = cell66.canMergeWith(cell69);
        boolean boolean73 = cell22.canMergeWith(cell66);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell74 = cell1.mergeWith(cell66);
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
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        int int5 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        boolean boolean14 = cell9.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', (int) (short) 0, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 0) is out of bounds for a board of size 10");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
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
        java.lang.String str32 = cell25.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell33 = cell8.mergeWith(cell25);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        java.lang.String str4 = board2.toString();
        boolean boolean5 = board2.moveDown();
        java.lang.String str6 = board2.toString();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str4, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        boolean boolean8 = cell1.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 1, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        java.lang.String str8 = position2.toString();
        java.lang.String str9 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 10)" + "'", str9, "(35, 10)");
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int12 = board11.getScore();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.addRandomTile();
        boolean boolean15 = board11.isLosingBoard();
        boolean boolean16 = board11.hasEmptyCells();
        boolean boolean17 = board11.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board2.equals((java.lang.Object) boolean17);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        java.lang.String str16 = cell12.toString();
        boolean boolean17 = cell12.isEmpty();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell19.canMergeWith(cell22);
        java.lang.String str26 = cell22.toString();
        boolean boolean27 = cell22.isEmpty();
        boolean boolean28 = cell12.canMergeWith(cell22);
        int int29 = cell22.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, (int) (byte) 100, cell22);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(2048);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '4', (int) '4', cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 52) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, 1073741824);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(0, (long) 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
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
        java.lang.String str17 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell19 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell19.canMergeWith(cell21);
        cn.edu.gtiit.game2048.Cell cell26 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean30 = cell28.equals((java.lang.Object) (-1L));
        boolean boolean31 = cell26.canMergeWith(cell28);
        boolean boolean32 = cell19.canMergeWith(cell26);
        int int33 = cell26.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell34 = cell10.mergeWith(cell26);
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, (int) (byte) 0);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        java.lang.String str7 = board2.toString();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell11.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, (-1), cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.isWinningBoard();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 100, (long) 0);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 100);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1073741824);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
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
        boolean boolean23 = cell3.canMergeWith(cell16);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell24 = cell1.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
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
        boolean boolean12 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        boolean boolean7 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell((int) (byte) -1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        cn.edu.gtiit.game2048.Board board10 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean11 = board10.addRandomTile();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.moveUp();
        boolean boolean14 = board10.isWinningBoard();
        boolean boolean15 = board10.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1073741824);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell10.isEmpty();
        boolean boolean16 = cell3.equals((java.lang.Object) cell10);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Board.Direction direction20 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean21 = cell18.equals((java.lang.Object) direction20);
        java.lang.String str22 = cell18.toString();
        boolean boolean23 = cell10.canMergeWith(cell18);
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
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell44.canMergeWith(cell46);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean55 = cell53.equals((java.lang.Object) (-1L));
        boolean boolean56 = cell51.canMergeWith(cell53);
        boolean boolean57 = cell44.canMergeWith(cell51);
        boolean boolean58 = cell29.equals((java.lang.Object) cell51);
        boolean boolean59 = cell18.canMergeWith(cell29);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell60 = cell1.mergeWith(cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + direction20 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction20.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        boolean boolean5 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean13 = cell11.equals((java.lang.Object) (-1L));
        boolean boolean14 = cell9.canMergeWith(cell11);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        boolean boolean21 = cell16.canMergeWith(cell18);
        boolean boolean22 = cell9.canMergeWith(cell16);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 10, 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.addRandomTile();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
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
        int int15 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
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
        java.lang.String str23 = cell1.toString();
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
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        int int9 = board2.getMaxValue();
        boolean boolean10 = board2.isWinningBoard();
        int int11 = board2.getSize();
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
        cn.edu.gtiit.game2048.Cell cell66 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str67 = cell66.toString();
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean71 = cell69.equals((java.lang.Object) (-1L));
        boolean boolean72 = cell66.canMergeWith(cell69);
        boolean boolean73 = cell22.canMergeWith(cell66);
        java.lang.String str74 = cell66.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 100, (int) (short) -1, cell66);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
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
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) ' ', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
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
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell45.canMergeWith(cell48);
        java.lang.String str52 = cell48.toString();
        boolean boolean53 = cell48.isEmpty();
        boolean boolean54 = cell41.equals((java.lang.Object) cell48);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean62 = cell60.equals((java.lang.Object) (-1L));
        boolean boolean63 = cell56.canMergeWith(cell60);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell67 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean69 = cell67.equals((java.lang.Object) (-1L));
        boolean boolean70 = cell65.canMergeWith(cell67);
        boolean boolean71 = cell60.canMergeWith(cell65);
        boolean boolean73 = cell60.equals((java.lang.Object) 1.0f);
        boolean boolean74 = cell48.canMergeWith(cell60);
        boolean boolean76 = cell48.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell77 = cell25.mergeWith(cell48);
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
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveUp();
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
        boolean boolean29 = cell16.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell31.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell38.canMergeWith(cell40);
        boolean boolean44 = cell31.canMergeWith(cell38);
        boolean boolean45 = cell16.equals((java.lang.Object) cell38);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean46 = board2.equals((java.lang.Object) boolean45);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Boolean cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Boolean is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        int int13 = cell10.getValue();
        boolean boolean14 = cell10.isEmpty();
        int int15 = cell10.getValue();
        java.lang.String str16 = cell10.toString();
        cn.edu.gtiit.game2048.Board.Position position19 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int20 = position19.col();
        int int21 = position19.col();
        boolean boolean22 = cell10.equals((java.lang.Object) position19);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell24.canMergeWith(cell27);
        boolean boolean31 = cell10.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(2048, (int) (byte) 1, cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (2048, 1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getScore();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(1073741824, 35);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0f));
        int int5 = position2.col();
        java.lang.String str6 = position2.toString();
        java.lang.String str7 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(0, 1)" + "'", str6, "(0, 1)");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(0, 1)" + "'", str7, "(0, 1)");
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        int int8 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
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
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        int int26 = cell23.getValue();
        cn.edu.gtiit.game2048.Cell cell28 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str29 = cell28.toString();
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell28.canMergeWith(cell31);
        java.lang.String str35 = cell31.toString();
        boolean boolean36 = cell31.isEmpty();
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean40 = cell38.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell42.canMergeWith(cell46);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean55 = cell53.equals((java.lang.Object) (-1L));
        boolean boolean56 = cell51.canMergeWith(cell53);
        boolean boolean57 = cell46.canMergeWith(cell51);
        boolean boolean58 = cell38.canMergeWith(cell51);
        boolean boolean59 = cell31.equals((java.lang.Object) boolean58);
        int int60 = cell31.getValue();
        java.lang.String str61 = cell31.toString();
        boolean boolean62 = cell23.canMergeWith(cell31);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell63 = cell8.mergeWith(cell31);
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(35, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 4) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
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
        boolean boolean40 = cell27.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean46 = cell44.equals((java.lang.Object) (-1L));
        boolean boolean47 = cell42.canMergeWith(cell44);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean53 = cell51.equals((java.lang.Object) (-1L));
        boolean boolean54 = cell49.canMergeWith(cell51);
        boolean boolean55 = cell42.canMergeWith(cell49);
        boolean boolean56 = cell27.equals((java.lang.Object) cell49);
        boolean boolean57 = cell16.canMergeWith(cell27);
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell60 = cell16.mergeWith(cell59);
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
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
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
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board2.equals((java.lang.Object) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Long cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Long is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveLeft();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isFull();
        java.lang.String str6 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isWinningBoard();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        cn.edu.gtiit.game2048.Board.Position position7 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, (int) (byte) 0);
        boolean boolean8 = position2.equals((java.lang.Object) position7);
        int int9 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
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
        int int23 = cell14.getValue();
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
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2048, (long) (byte) 1);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveRight();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean15 = cell10.equals((java.lang.Object) direction14);
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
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
        boolean boolean37 = cell17.canMergeWith(cell30);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str40 = cell39.toString();
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        boolean boolean45 = cell39.canMergeWith(cell42);
        boolean boolean46 = cell17.canMergeWith(cell39);
        boolean boolean47 = cell10.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        boolean boolean59 = cell53.canMergeWith(cell56);
        java.lang.String str60 = cell56.toString();
        boolean boolean61 = cell56.isEmpty();
        boolean boolean62 = cell49.equals((java.lang.Object) cell56);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str65 = cell64.toString();
        cn.edu.gtiit.game2048.Board.Direction direction66 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean67 = cell64.equals((java.lang.Object) direction66);
        java.lang.String str68 = cell64.toString();
        boolean boolean69 = cell56.canMergeWith(cell64);
        boolean boolean70 = cell10.canMergeWith(cell56);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) 10, (int) (short) 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 100) is out of bounds for a board of size 32");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + direction66 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction66.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "." + "'", str68, ".");
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(2048, 0)" + "'", str3, "(2048, 0)");
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.Object obj7 = null;
        boolean boolean8 = cell1.equals(obj7);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean18 = cell13.equals((java.lang.Object) direction17);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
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
        boolean boolean40 = cell20.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str43 = cell42.toString();
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        boolean boolean48 = cell42.canMergeWith(cell45);
        boolean boolean49 = cell20.canMergeWith(cell42);
        boolean boolean50 = cell13.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell51 = cell1.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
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
        boolean boolean12 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.Object obj7 = null;
        boolean boolean8 = cell1.equals(obj7);
        cn.edu.gtiit.game2048.Cell cell9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = cell1.canMergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.hasEmptyCells();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        java.lang.Object obj10 = null;
        boolean boolean11 = cell4.equals(obj10);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        boolean boolean22 = cell13.equals((java.lang.Object) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell23 = cell4.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell7 = board2.getCell((int) (byte) 100, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 4) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (byte) 0);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        cn.edu.gtiit.game2048.Board board6 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean7 = board6.addRandomTile();
        int int8 = board6.getSize();
        int int9 = board6.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = board2.equals((java.lang.Object) int9);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class java.lang.Integer cannot be cast to class cn.edu.gtiit.game2048.Board (java.lang.Integer is in module java.base of loader 'bootstrap'; cn.edu.gtiit.game2048.Board is in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (short) 0);
        boolean boolean2 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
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
        boolean boolean12 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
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
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell13.canMergeWith(cell16);
        java.lang.String str20 = cell16.toString();
        boolean boolean21 = cell16.isEmpty();
        boolean boolean22 = cell9.equals((java.lang.Object) cell16);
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
        boolean boolean42 = cell16.canMergeWith(cell28);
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
        boolean boolean58 = cell16.canMergeWith(cell44);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell59 = cell1.mergeWith(cell44);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getScore();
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
        boolean boolean29 = cell16.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell33 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean35 = cell33.equals((java.lang.Object) (-1L));
        boolean boolean36 = cell31.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell38 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        boolean boolean43 = cell38.canMergeWith(cell40);
        boolean boolean44 = cell31.canMergeWith(cell38);
        boolean boolean45 = cell16.equals((java.lang.Object) cell38);
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean46 = board2.equals((java.lang.Object) cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: class cn.edu.gtiit.game2048.Cell cannot be cast to class cn.edu.gtiit.game2048.Board (cn.edu.gtiit.game2048.Cell and cn.edu.gtiit.game2048.Board are in unnamed module of loader 'app')");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((-1), 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 2) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.row();
        java.lang.Object obj6 = null;
        boolean boolean7 = position2.equals(obj6);
        int int8 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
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
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str41 = cell40.toString();
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        boolean boolean46 = cell40.canMergeWith(cell43);
        java.lang.String str47 = cell43.toString();
        boolean boolean48 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Cell cell50 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean52 = cell50.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell54.canMergeWith(cell58);
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        boolean boolean68 = cell63.canMergeWith(cell65);
        boolean boolean69 = cell58.canMergeWith(cell63);
        boolean boolean70 = cell50.canMergeWith(cell63);
        boolean boolean71 = cell43.equals((java.lang.Object) boolean70);
        int int72 = cell43.getValue();
        java.lang.String str73 = cell43.toString();
        java.lang.String str74 = cell43.toString();
        boolean boolean75 = cell29.canMergeWith(cell43);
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
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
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
        java.lang.Class<?> wildcardClass51 = cell8.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass51);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        java.lang.Object obj7 = null;
        boolean boolean8 = cell1.equals(obj7);
        boolean boolean9 = cell1.isEmpty();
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
        int int29 = cell15.getValue();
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
        boolean boolean47 = cell15.equals((java.lang.Object) cell35);
        java.lang.String str48 = cell35.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell49 = cell1.mergeWith(cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getScore();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell13.canMergeWith(cell16);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 0) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', (int) (byte) 1);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        int int7 = position2.col();
        int int8 = position2.col();
        java.lang.String str9 = position2.toString();
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(35, 10)" + "'", str9, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.hasEmptyCells();
        java.lang.String str6 = board2.toString();
        boolean boolean7 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveUp();
        java.lang.String str5 = board2.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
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
        java.lang.String str18 = cell14.toString();
        boolean boolean19 = cell14.isEmpty();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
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
        boolean boolean41 = cell21.canMergeWith(cell34);
        boolean boolean42 = cell14.equals((java.lang.Object) boolean41);
        int int43 = cell14.getValue();
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean47 = cell45.equals((java.lang.Object) (-1L));
        int int48 = cell45.getValue();
        boolean boolean49 = cell45.isEmpty();
        boolean boolean50 = cell14.canMergeWith(cell45);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell51 = cell4.mergeWith(cell45);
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) ' ', (long) (byte) 1);
        boolean boolean3 = board2.moveLeft();
        int int4 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
    }

    @Test
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Board.Direction direction15 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean16 = cell13.equals((java.lang.Object) direction15);
        java.lang.String str17 = cell13.toString();
        java.lang.String str18 = cell13.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) ' ', (int) (short) 1, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 1) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + direction15 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction15.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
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
        boolean boolean12 = board2.isFull();
        java.lang.String str13 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str13, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveRight();
        boolean boolean12 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        java.lang.String str8 = position2.toString();
        int int9 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        int int8 = position2.row();
        int int9 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.isFull();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) 100, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 52) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean9 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell11 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell11.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell17 = cell1.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell6 = board2.getCell((int) ' ', 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 10) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 'a');
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean7 = position5.equals((java.lang.Object) (-1.0d));
        int int8 = position5.row();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int12 = position11.col();
        java.lang.String str13 = position11.toString();
        int int14 = position11.col();
        java.lang.Object obj15 = null;
        boolean boolean16 = position11.equals(obj15);
        boolean boolean17 = position5.equals((java.lang.Object) boolean16);
        java.lang.String str18 = position5.toString();
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell20.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell29.canMergeWith(cell31);
        boolean boolean35 = cell24.canMergeWith(cell29);
        boolean boolean36 = position5.equals((java.lang.Object) cell29);
        boolean boolean37 = cell29.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean38 = board2.equals((java.lang.Object) cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(35, 10)" + "'", str13, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(35, 10)" + "'", str18, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 0, 32);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) (byte) -1, 1073741824);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 1073741824) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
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
        boolean boolean17 = cell16.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell8.mergeWith(cell16);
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) 'a');
        boolean boolean3 = board2.moveRight();
        int int4 = board2.getMaxValue();
        boolean boolean5 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, (-1L));
        boolean boolean3 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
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
        cn.edu.gtiit.game2048.Cell cell31 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean32 = cell23.canMergeWith(cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: The other cell should not be null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, (int) 'a');
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        boolean boolean10 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean16 = cell14.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell18.canMergeWith(cell21);
        java.lang.String str25 = cell21.toString();
        boolean boolean26 = cell21.isEmpty();
        boolean boolean27 = cell14.equals((java.lang.Object) cell21);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str30 = cell29.toString();
        cn.edu.gtiit.game2048.Board.Direction direction31 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean32 = cell29.equals((java.lang.Object) direction31);
        java.lang.String str33 = cell29.toString();
        boolean boolean34 = cell21.canMergeWith(cell29);
        int int35 = cell21.getValue();
        java.lang.String str36 = cell21.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1073741824, (int) (byte) 1, cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1073741824, 1) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + direction31 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction31.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        int int8 = board2.getSize();
        java.lang.String str9 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str9, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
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
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str19 = cell18.toString();
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
        boolean boolean24 = cell18.canMergeWith(cell21);
        java.lang.String str25 = cell21.toString();
        boolean boolean26 = cell21.isEmpty();
        boolean boolean27 = cell14.equals((java.lang.Object) cell21);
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
        boolean boolean46 = cell33.equals((java.lang.Object) 1.0f);
        boolean boolean47 = cell21.canMergeWith(cell33);
        cn.edu.gtiit.game2048.Cell cell49 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean51 = cell49.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str54 = cell53.toString();
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        boolean boolean59 = cell53.canMergeWith(cell56);
        java.lang.String str60 = cell56.toString();
        boolean boolean61 = cell56.isEmpty();
        boolean boolean62 = cell49.equals((java.lang.Object) cell56);
        boolean boolean63 = cell21.canMergeWith(cell49);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str66 = cell65.toString();
        cn.edu.gtiit.game2048.Cell cell68 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean70 = cell68.equals((java.lang.Object) (-1L));
        boolean boolean71 = cell65.canMergeWith(cell68);
        boolean boolean72 = cell21.canMergeWith(cell65);
        java.lang.String str73 = cell65.toString();
        boolean boolean74 = cell11.equals((java.lang.Object) cell65);
        boolean boolean75 = cell4.canMergeWith(cell65);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "." + "'", str66, ".");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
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
        java.lang.String str39 = cell25.toString();
        java.lang.String str40 = cell25.toString();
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
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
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
        java.lang.String str35 = cell8.toString();
        boolean boolean36 = cell8.isEmpty();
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
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int3 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position6 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean8 = position6.equals((java.lang.Object) (-1.0d));
        int int9 = position6.row();
        java.lang.Object obj10 = null;
        boolean boolean11 = position6.equals(obj10);
        boolean boolean12 = position2.equals(obj10);
        java.lang.String str13 = position2.toString();
        int int14 = position2.row();
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int18 = position17.col();
        java.lang.Object obj19 = null;
        boolean boolean20 = position17.equals(obj19);
        int int21 = position17.col();
        int int22 = position17.col();
        boolean boolean23 = position2.equals((java.lang.Object) position17);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(0, 1)" + "'", str13, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 10 + "'", int21 == 10);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 10 + "'", int22 == 10);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (short) 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 0)" + "'", str3, "(35, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 0)" + "'", str5, "(35, 0)");
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, (long) (-1));
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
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
        java.lang.String str26 = cell19.toString();
        boolean boolean27 = cell19.isEmpty();
        boolean boolean28 = cell4.canMergeWith(cell19);
        boolean boolean29 = cell4.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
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
        int int16 = cell8.getValue();
        int int17 = cell8.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.row();
        int int6 = position2.row();
        int int7 = position2.row();
        int int8 = position2.row();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 35 + "'", int8 == 35);
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', 0);
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) -1, (long) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.moveUp();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), 2048);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 2048)" + "'", str3, "(-1, 2048)");
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(2048);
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
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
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
        boolean boolean23 = cell14.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(1, (long) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell8.canMergeWith(cell10);
        boolean boolean14 = cell1.canMergeWith(cell8);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str17 = cell16.toString();
        cn.edu.gtiit.game2048.Board.Direction direction18 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean19 = cell16.equals((java.lang.Object) direction18);
        int int20 = cell16.getValue();
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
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
        boolean boolean42 = cell22.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell44.canMergeWith(cell47);
        boolean boolean51 = cell22.canMergeWith(cell44);
        boolean boolean52 = cell16.canMergeWith(cell44);
        boolean boolean53 = cell44.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell54 = cell8.mergeWith(cell44);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + direction18 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction18.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.moveLeft();
        boolean boolean5 = board2.hasEmptyCells();
        boolean boolean6 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        boolean boolean4 = board2.isFull();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell3 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean5 = cell3.equals((java.lang.Object) (-1L));
        boolean boolean6 = cell1.canMergeWith(cell3);
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell8.canMergeWith(cell10);
        boolean boolean14 = cell1.canMergeWith(cell8);
        int int15 = cell1.getValue();
        int int16 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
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
        java.lang.String str17 = board2.toString();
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str17, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        int int9 = board2.getScore();
        int int10 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveDown();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) ' ');
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 10);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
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
        int int33 = cell12.getValue();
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
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        boolean boolean14 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell20.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell29.canMergeWith(cell31);
        boolean boolean35 = cell24.canMergeWith(cell29);
        boolean boolean36 = cell16.canMergeWith(cell29);
        boolean boolean37 = cell9.equals((java.lang.Object) boolean36);
        int int38 = cell9.getValue();
        java.lang.String str39 = cell9.toString();
        boolean boolean40 = cell1.canMergeWith(cell9);
        cn.edu.gtiit.game2048.Cell cell42 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean44 = cell42.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell42.canMergeWith(cell46);
        cn.edu.gtiit.game2048.Cell cell51 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean55 = cell53.equals((java.lang.Object) (-1L));
        boolean boolean56 = cell51.canMergeWith(cell53);
        boolean boolean57 = cell46.canMergeWith(cell51);
        boolean boolean58 = cell9.canMergeWith(cell46);
        java.lang.String str59 = cell46.toString();
        java.lang.Class<?> wildcardClass60 = cell46.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertNotNull(wildcardClass60);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 1, (int) ' ');
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str5 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean9 = cell7.equals((java.lang.Object) (-1L));
        boolean boolean10 = cell4.canMergeWith(cell7);
        boolean boolean11 = position2.equals((java.lang.Object) cell7);
        java.lang.String str12 = cell7.toString();
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        java.lang.Class<?> wildcardClass8 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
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
        cn.edu.gtiit.game2048.Cell cell40 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean42 = cell40.equals((java.lang.Object) (-1L));
        int int43 = cell40.getValue();
        cn.edu.gtiit.game2048.Cell cell45 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str46 = cell45.toString();
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell45.canMergeWith(cell48);
        java.lang.String str52 = cell48.toString();
        boolean boolean53 = cell48.isEmpty();
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell59 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean61 = cell59.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean65 = cell63.equals((java.lang.Object) (-1L));
        boolean boolean66 = cell59.canMergeWith(cell63);
        cn.edu.gtiit.game2048.Cell cell68 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell70 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean72 = cell70.equals((java.lang.Object) (-1L));
        boolean boolean73 = cell68.canMergeWith(cell70);
        boolean boolean74 = cell63.canMergeWith(cell68);
        boolean boolean75 = cell55.canMergeWith(cell68);
        boolean boolean76 = cell48.equals((java.lang.Object) boolean75);
        int int77 = cell48.getValue();
        java.lang.String str78 = cell48.toString();
        boolean boolean79 = cell40.canMergeWith(cell48);
        boolean boolean80 = cell48.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell81 = cell25.mergeWith(cell48);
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
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + true + "'", boolean80 == true);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveLeft();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str11 = cell10.toString();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        boolean boolean16 = cell10.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(3, (int) ' ', cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (3, 32) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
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
        java.lang.String str26 = cell19.toString();
        boolean boolean27 = cell19.isEmpty();
        boolean boolean28 = cell4.canMergeWith(cell19);
        boolean boolean29 = cell19.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0f));
        int int5 = position2.col();
        int int6 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 1 + "'", int6 == 1);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 1);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.isWinningBoard();
        boolean boolean10 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, 100L);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, 10L);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        java.lang.String str8 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str8, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.moveUp();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell14 = board2.getCell(1, 2);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 2) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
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
        java.lang.String str31 = cell30.toString();
        cn.edu.gtiit.game2048.Board.Direction direction32 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean33 = cell30.equals((java.lang.Object) direction32);
        java.lang.String str34 = cell30.toString();
        boolean boolean35 = cell22.canMergeWith(cell30);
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
        boolean boolean54 = cell41.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        boolean boolean61 = cell56.canMergeWith(cell58);
        cn.edu.gtiit.game2048.Cell cell63 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell65 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean67 = cell65.equals((java.lang.Object) (-1L));
        boolean boolean68 = cell63.canMergeWith(cell65);
        boolean boolean69 = cell56.canMergeWith(cell63);
        boolean boolean70 = cell41.equals((java.lang.Object) cell63);
        boolean boolean71 = cell30.canMergeWith(cell41);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(0, 10, cell30);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 10) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + direction32 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction32.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveDown();
        cn.edu.gtiit.game2048.Board.Position position12 = new cn.edu.gtiit.game2048.Board.Position(0, 1);
        int int13 = position12.row();
        java.lang.String str14 = position12.toString();
        int int15 = position12.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board2.equals((java.lang.Object) position12);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "(0, 1)" + "'", str14, "(0, 1)");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.hasEmptyCells();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell11 = board2.getCell((int) (short) 10, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.moveDown();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell12 = board2.getCell((int) 'a', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.isFull();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        int int10 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell13 = board2.getCell((int) (short) 1, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 3) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2 + "'", int10 == 2);
    }

    @Test
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        boolean boolean3 = board2.moveLeft();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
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
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        cn.edu.gtiit.game2048.Board.Direction direction17 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean18 = cell15.equals((java.lang.Object) direction17);
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell20.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell29.canMergeWith(cell31);
        boolean boolean35 = cell24.canMergeWith(cell29);
        java.lang.String str36 = cell29.toString();
        boolean boolean37 = cell15.canMergeWith(cell29);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(32, (int) ' ', cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 32) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + direction17 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction17.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        int int6 = position2.row();
        java.lang.Class<?> wildcardClass7 = position2.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 35 + "'", int6 == 35);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), 100);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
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
        boolean boolean36 = cell8.equals((java.lang.Object) (byte) 100);
        java.lang.String str37 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell39.canMergeWith(cell41);
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell48 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean50 = cell48.equals((java.lang.Object) (-1L));
        boolean boolean51 = cell46.canMergeWith(cell48);
        boolean boolean52 = cell39.canMergeWith(cell46);
        int int53 = cell46.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell54 = cell8.mergeWith(cell46);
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) 'a', 10L);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.addRandomTile();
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
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell27.canMergeWith(cell29);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell36 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean38 = cell36.equals((java.lang.Object) (-1L));
        boolean boolean39 = cell34.canMergeWith(cell36);
        boolean boolean40 = cell27.canMergeWith(cell34);
        boolean boolean41 = cell12.equals((java.lang.Object) cell34);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell43.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell52.canMergeWith(cell54);
        boolean boolean58 = cell47.canMergeWith(cell52);
        boolean boolean60 = cell47.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean66 = cell64.equals((java.lang.Object) (-1L));
        boolean boolean67 = cell62.canMergeWith(cell64);
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell71 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean73 = cell71.equals((java.lang.Object) (-1L));
        boolean boolean74 = cell69.canMergeWith(cell71);
        boolean boolean75 = cell62.canMergeWith(cell69);
        boolean boolean76 = cell47.equals((java.lang.Object) cell69);
        boolean boolean77 = cell12.canMergeWith(cell47);
        int int78 = cell12.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', 2, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, 2) is out of bounds for a board of size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + 0 + "'", int78 == 0);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        int int5 = board2.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell((int) (byte) -1, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, -1) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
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
        boolean boolean51 = cell36.isEmpty();
        cn.edu.gtiit.game2048.Cell cell53 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell55 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean57 = cell55.equals((java.lang.Object) (-1L));
        boolean boolean58 = cell53.canMergeWith(cell55);
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean64 = cell62.equals((java.lang.Object) (-1L));
        boolean boolean65 = cell60.canMergeWith(cell62);
        boolean boolean66 = cell53.canMergeWith(cell60);
        int int67 = cell53.getValue();
        boolean boolean68 = cell36.canMergeWith(cell53);
        cn.edu.gtiit.game2048.Cell cell70 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell72 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean74 = cell72.equals((java.lang.Object) (-1L));
        boolean boolean75 = cell70.canMergeWith(cell72);
        cn.edu.gtiit.game2048.Cell cell77 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell79 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean81 = cell79.equals((java.lang.Object) (-1L));
        boolean boolean82 = cell77.canMergeWith(cell79);
        boolean boolean83 = cell70.canMergeWith(cell77);
        int int84 = cell70.getValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell85 = cell36.mergeWith(cell70);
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
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + int84 + "' != '" + 0 + "'", int84 == 0);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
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
        boolean boolean16 = board2.hasEmptyCells();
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
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveLeft();
        boolean boolean11 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(100, (long) 0);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board board13 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int14 = board13.getScore();
        int int15 = board13.getScore();
        boolean boolean16 = board13.moveLeft();
        int int17 = board13.getMaxValue();
        boolean boolean18 = board2.equals((java.lang.Object) board13);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isLosingBoard();
        int int11 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 2 + "'", int11 == 2);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        cn.edu.gtiit.game2048.Board.Direction direction8 = cn.edu.gtiit.game2048.Board.Direction.RIGHT;
        boolean boolean9 = cell4.equals((java.lang.Object) direction8);
        java.lang.Object obj10 = null;
        boolean boolean11 = cell4.equals(obj10);
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell22.canMergeWith(cell24);
        boolean boolean28 = cell17.canMergeWith(cell22);
        boolean boolean30 = cell17.equals((java.lang.Object) 1.0f);
        cn.edu.gtiit.game2048.Cell cell32 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell32.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell41 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean43 = cell41.equals((java.lang.Object) (-1L));
        boolean boolean44 = cell39.canMergeWith(cell41);
        boolean boolean45 = cell32.canMergeWith(cell39);
        boolean boolean46 = cell17.equals((java.lang.Object) cell39);
        boolean boolean47 = cell4.canMergeWith(cell17);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + direction8 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.RIGHT + "'", direction8.equals(cn.edu.gtiit.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        int int6 = board2.getMaxValue();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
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
        java.lang.String str25 = cell24.toString();
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean29 = cell27.equals((java.lang.Object) (-1L));
        boolean boolean30 = cell24.canMergeWith(cell27);
        java.lang.String str31 = cell27.toString();
        boolean boolean32 = cell27.isEmpty();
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
        boolean boolean55 = cell27.equals((java.lang.Object) boolean54);
        int int56 = cell27.getValue();
        java.lang.String str57 = cell27.toString();
        java.lang.String str58 = cell27.toString();
        boolean boolean59 = cell1.canMergeWith(cell27);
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
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.String str8 = cell4.toString();
        java.lang.String str9 = cell4.toString();
        java.lang.String str10 = cell4.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Board.Direction direction14 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean15 = cell12.equals((java.lang.Object) direction14);
        java.lang.String str16 = cell12.toString();
        java.lang.String str17 = cell12.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell18 = cell4.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + direction14 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction14.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.moveLeft();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 10, 32);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.isWinningBoard();
        boolean boolean9 = board2.moveUp();
        boolean boolean10 = board2.addRandomTile();
        boolean boolean11 = board2.isFull();
        boolean boolean12 = board2.isLosingBoard();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = board2.getCell((int) (byte) 100, 32);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 32) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 0);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) 'a', 35);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(97, 35)" + "'", str3, "(97, 35)");
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getMaxValue();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveUp();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.moveUp();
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
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        boolean boolean9 = position2.equals((java.lang.Object) 0);
        int int10 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        boolean boolean9 = board2.isWinningBoard();
        java.lang.String str10 = board2.toString();
        int int11 = board2.getScore();
        int int12 = board2.getScore();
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
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str6 = position5.toString();
        int int7 = position5.row();
        boolean boolean8 = position2.equals((java.lang.Object) position5);
        int int9 = position2.col();
        int int10 = position2.col();
        int int11 = position2.col();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.row();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 35 + "'", int3 == 35);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        java.lang.String str3 = board2.toString();
        int int4 = board2.getScore();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str3, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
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
        int int12 = board2.getSize();
        int int13 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 2 + "'", int12 == 2);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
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
        java.lang.String str59 = position33.toString();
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
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "(35, 10)" + "'", str59, "(35, 10)");
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str6 = position5.toString();
        int int7 = position5.row();
        boolean boolean8 = position2.equals((java.lang.Object) position5);
        int int9 = position2.col();
        int int10 = position2.row();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(35, 10)" + "'", str6, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 35 + "'", int7 == 35);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 2048 + "'", int10 == 2048);
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Cell cell4 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean6 = cell4.equals((java.lang.Object) (-1L));
        boolean boolean7 = cell1.canMergeWith(cell4);
        java.lang.Object obj8 = null;
        boolean boolean9 = cell4.equals(obj8);
        boolean boolean10 = cell4.isEmpty();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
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
        boolean boolean71 = cell5.isEmpty();
        cn.edu.gtiit.game2048.Cell cell73 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str74 = cell73.toString();
        cn.edu.gtiit.game2048.Cell cell76 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean78 = cell76.equals((java.lang.Object) (-1L));
        boolean boolean79 = cell73.canMergeWith(cell76);
        java.lang.String str80 = cell76.toString();
        boolean boolean81 = cell76.isEmpty();
        cn.edu.gtiit.game2048.Cell cell83 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str84 = cell83.toString();
        cn.edu.gtiit.game2048.Cell cell86 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean88 = cell86.equals((java.lang.Object) (-1L));
        boolean boolean89 = cell83.canMergeWith(cell86);
        java.lang.String str90 = cell86.toString();
        boolean boolean91 = cell86.isEmpty();
        boolean boolean92 = cell76.canMergeWith(cell86);
        boolean boolean93 = cell5.canMergeWith(cell76);
        boolean boolean94 = cell76.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertEquals("'" + str80 + "' != '" + "." + "'", str80, ".");
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + true + "'", boolean81 == true);
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "." + "'", str84, ".");
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "." + "'", str90, ".");
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + true + "'", boolean91 == true);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
        org.junit.Assert.assertTrue("'" + boolean94 + "' != '" + true + "'", boolean94 == true);
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        boolean boolean6 = board2.moveUp();
        boolean boolean7 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2 + "'", int4 == 2);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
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
        boolean boolean21 = board2.moveLeft();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        java.lang.String str8 = position2.toString();
        int int9 = position2.col();
        int int10 = position2.col();
        java.lang.String str11 = position2.toString();
        int int12 = position2.col();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(35, 10)" + "'", str8, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 10 + "'", int10 == 10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(35, 10)" + "'", str11, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.addRandomTile();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        int int7 = board2.getScore();
        boolean boolean8 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.moveLeft();
        boolean boolean9 = board2.isFull();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell22.canMergeWith(cell24);
        boolean boolean28 = cell17.canMergeWith(cell22);
        java.lang.String str29 = cell22.toString();
        boolean boolean30 = cell22.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(100, (int) (byte) -1, cell22);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, -1) is out of bounds for a board of size 2");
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getScore();
        java.lang.String str8 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str8, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
    }

    @Test
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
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
        java.lang.String str22 = cell8.toString();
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
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(4, (long) (byte) 1);
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.addRandomTile();
        cn.edu.gtiit.game2048.Cell cell8 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean10 = cell8.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str13 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell12.canMergeWith(cell15);
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell15.isEmpty();
        boolean boolean21 = cell8.equals((java.lang.Object) cell15);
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
        boolean boolean40 = cell27.equals((java.lang.Object) 1.0f);
        boolean boolean41 = cell15.canMergeWith(cell27);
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
        boolean boolean57 = cell15.canMergeWith(cell43);
        boolean boolean58 = cell43.isEmpty();
        cn.edu.gtiit.game2048.Cell cell60 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean62 = cell60.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell64 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean66 = cell64.equals((java.lang.Object) (-1L));
        boolean boolean67 = cell60.canMergeWith(cell64);
        boolean boolean68 = cell43.canMergeWith(cell64);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (byte) -1, (int) '#', cell64);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(3, 0L);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(52, (long) 1073741824);
        int int3 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two >= 2: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(35, 1073741824);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        boolean boolean7 = cell1.isEmpty();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean15 = cell13.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
        boolean boolean20 = cell13.canMergeWith(cell17);
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell22.canMergeWith(cell24);
        boolean boolean28 = cell17.canMergeWith(cell22);
        boolean boolean29 = cell9.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str32 = cell31.toString();
        cn.edu.gtiit.game2048.Cell cell34 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean36 = cell34.equals((java.lang.Object) (-1L));
        boolean boolean37 = cell31.canMergeWith(cell34);
        boolean boolean38 = cell9.canMergeWith(cell31);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell39 = cell1.mergeWith(cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        cn.edu.gtiit.game2048.Cell cell12 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean14 = cell12.equals((java.lang.Object) (-1L));
        boolean boolean15 = cell9.canMergeWith(cell12);
        java.lang.String str16 = cell12.toString();
        cn.edu.gtiit.game2048.Cell cell18 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean20 = cell18.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell22 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
        boolean boolean25 = cell18.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell27 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean31 = cell29.equals((java.lang.Object) (-1L));
        boolean boolean32 = cell27.canMergeWith(cell29);
        boolean boolean33 = cell22.canMergeWith(cell27);
        java.lang.String str34 = cell27.toString();
        boolean boolean35 = cell27.isEmpty();
        boolean boolean36 = cell12.canMergeWith(cell27);
        boolean boolean37 = cell1.canMergeWith(cell12);
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        int int42 = cell39.getValue();
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell44.canMergeWith(cell47);
        java.lang.String str51 = cell47.toString();
        boolean boolean52 = cell47.isEmpty();
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell58 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean60 = cell58.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell62 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean64 = cell62.equals((java.lang.Object) (-1L));
        boolean boolean65 = cell58.canMergeWith(cell62);
        cn.edu.gtiit.game2048.Cell cell67 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell69 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean71 = cell69.equals((java.lang.Object) (-1L));
        boolean boolean72 = cell67.canMergeWith(cell69);
        boolean boolean73 = cell62.canMergeWith(cell67);
        boolean boolean74 = cell54.canMergeWith(cell67);
        boolean boolean75 = cell47.equals((java.lang.Object) boolean74);
        int int76 = cell47.getValue();
        java.lang.String str77 = cell47.toString();
        boolean boolean78 = cell39.canMergeWith(cell47);
        boolean boolean79 = cell12.canMergeWith(cell47);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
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
        java.lang.String str12 = board2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n" + "'", str12, "Score: 4\n+------+------+\n|      |      |\n+------+------+\n|     4|     2|\n+------+------+\n");
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveUp();
        int int11 = board2.getScore();
        boolean boolean12 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 0, (int) (byte) 0);
        int int3 = position2.col();
        int int4 = position2.row();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(0, 0)" + "'", str5, "(0, 0)");
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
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
        java.lang.String str43 = cell23.toString();
        java.lang.String str44 = cell23.toString();
        java.lang.String str45 = cell23.toString();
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
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
    }

    @Test
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 10);
        int int3 = position2.col();
        int int4 = position2.col();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        int int8 = board2.getScore();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveUp();
        int int11 = board2.getScore();
        boolean boolean12 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 10);
        int int3 = position2.row();
        java.lang.Class<?> wildcardClass4 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell8 = board2.getCell((int) '4', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 100, 0L);
        boolean boolean3 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(1073741824);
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
        java.lang.String str43 = cell37.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell44 = cell1.mergeWith(cell37);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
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
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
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
        boolean boolean42 = cell22.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell44.canMergeWith(cell47);
        boolean boolean51 = cell22.canMergeWith(cell44);
        int int52 = cell22.getValue();
        boolean boolean53 = cell22.isEmpty();
        boolean boolean54 = cell14.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Cell cell56 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean58 = cell56.equals((java.lang.Object) (-1L));
        int int59 = cell56.getValue();
        boolean boolean60 = cell56.isEmpty();
        int int61 = cell56.getValue();
        java.lang.String str62 = cell56.toString();
        cn.edu.gtiit.game2048.Board.Position position65 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int66 = position65.col();
        int int67 = position65.col();
        boolean boolean68 = cell56.equals((java.lang.Object) position65);
        cn.edu.gtiit.game2048.Cell cell70 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str71 = cell70.toString();
        cn.edu.gtiit.game2048.Cell cell73 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean75 = cell73.equals((java.lang.Object) (-1L));
        boolean boolean76 = cell70.canMergeWith(cell73);
        boolean boolean77 = cell56.canMergeWith(cell73);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell78 = cell14.mergeWith(cell73);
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 0 + "'", int59 == 0);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 10 + "'", int66 == 10);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 10 + "'", int67 == 10);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "." + "'", str71, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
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
        java.lang.String str9 = cell4.toString();
        int int10 = cell4.getValue();
        boolean boolean11 = cell4.isEmpty();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell15 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean17 = cell15.equals((java.lang.Object) (-1L));
        boolean boolean18 = cell13.canMergeWith(cell15);
        int int19 = cell15.getValue();
        java.lang.String str20 = cell15.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell21 = cell4.mergeWith(cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveDown();
        int int5 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        int int7 = cell1.getValue();
        java.lang.String str8 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Position position11 = new cn.edu.gtiit.game2048.Board.Position((int) '#', 100);
        boolean boolean12 = cell1.equals((java.lang.Object) '#');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 100, (int) (short) 10);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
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
        boolean boolean15 = cell8.isEmpty();
        java.lang.String str16 = cell8.toString();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        int int7 = board2.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = board2.equals((java.lang.Object) 1.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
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
        boolean boolean41 = cell35.isEmpty();
        java.lang.String str42 = cell35.toString();
        boolean boolean43 = cell35.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        java.lang.String str8 = board2.toString();
        boolean boolean9 = board2.moveRight();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n" + "'", str8, "Score: 4\n+------+------+\n|     4|      |\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean4 = position2.equals((java.lang.Object) (-1.0d));
        int int5 = position2.col();
        cn.edu.gtiit.game2048.Board.Direction direction6 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean7 = position2.equals((java.lang.Object) direction6);
        int int8 = position2.col();
        int int9 = position2.row();
        java.lang.String str10 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + direction6 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction6.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "(35, 10)" + "'", str10, "(35, 10)");
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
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
        boolean boolean24 = cell22.equals((java.lang.Object) (-1L));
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
        boolean boolean42 = cell22.canMergeWith(cell35);
        cn.edu.gtiit.game2048.Cell cell44 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str45 = cell44.toString();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell44.canMergeWith(cell47);
        boolean boolean51 = cell22.canMergeWith(cell44);
        int int52 = cell22.getValue();
        boolean boolean53 = cell22.isEmpty();
        boolean boolean54 = cell14.canMergeWith(cell22);
        cn.edu.gtiit.game2048.Board.Position position57 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str58 = position57.toString();
        int int59 = position57.col();
        java.lang.String str60 = position57.toString();
        boolean boolean61 = cell22.equals((java.lang.Object) str60);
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "(35, 10)" + "'", str58, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 10 + "'", int59 == 10);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "(35, 10)" + "'", str60, "(35, 10)");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.moveLeft();
        int int6 = board2.getMaxValue();
        boolean boolean7 = board2.moveRight();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(10, (long) (short) 0);
        boolean boolean3 = board2.hasEmptyCells();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        boolean boolean8 = board2.isFull();
        int int9 = board2.getSize();
        int int10 = board2.getScore();
        int int11 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        java.lang.String str10 = board2.toString();
        boolean boolean11 = board2.moveLeft();
        int int12 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        boolean boolean7 = board2.addRandomTile();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell10 = board2.getCell(0, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, -1) is out of bounds for a board of size 35");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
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
        java.lang.Class<?> wildcardClass23 = cell14.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass23);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 10, (long) (byte) 10);
        boolean boolean3 = board2.isFull();
        int int4 = board2.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Cell cell13 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str14 = cell13.toString();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell13.canMergeWith(cell16);
        java.lang.String str20 = cell16.toString();
        boolean boolean21 = cell16.isEmpty();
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
        boolean boolean44 = cell16.equals((java.lang.Object) boolean43);
        int int45 = cell16.getValue();
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        int int50 = cell47.getValue();
        boolean boolean51 = cell47.isEmpty();
        boolean boolean52 = cell16.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str55 = cell54.toString();
        cn.edu.gtiit.game2048.Board.Direction direction56 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean57 = cell54.equals((java.lang.Object) direction56);
        java.lang.String str58 = cell54.toString();
        java.lang.String str59 = cell54.toString();
        int int60 = cell54.getValue();
        boolean boolean61 = cell47.canMergeWith(cell54);
        boolean boolean62 = cell54.isEmpty();
        boolean boolean63 = cell54.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) -1, 32, cell54);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 32) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + direction56 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction56.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        java.lang.String str6 = board2.toString();
        int int7 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.lang.String str6 = board2.toString();
        int int7 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = board2.addRandomTile();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: bound must be positive");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        boolean boolean10 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getScore();
        boolean boolean8 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        int int4 = cell1.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        boolean boolean14 = cell9.isEmpty();
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell20 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean22 = cell20.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell24 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean26 = cell24.equals((java.lang.Object) (-1L));
        boolean boolean27 = cell20.canMergeWith(cell24);
        cn.edu.gtiit.game2048.Cell cell29 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell31 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean33 = cell31.equals((java.lang.Object) (-1L));
        boolean boolean34 = cell29.canMergeWith(cell31);
        boolean boolean35 = cell24.canMergeWith(cell29);
        boolean boolean36 = cell16.canMergeWith(cell29);
        boolean boolean37 = cell9.equals((java.lang.Object) boolean36);
        int int38 = cell9.getValue();
        java.lang.String str39 = cell9.toString();
        boolean boolean40 = cell1.canMergeWith(cell9);
        int int41 = cell1.getValue();
        int int42 = cell1.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        boolean boolean8 = board2.hasEmptyCells();
        boolean boolean9 = board2.hasEmptyCells();
        boolean boolean10 = board2.moveDown();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        java.lang.String str5 = board2.toString();
        int int6 = board2.getScore();
        boolean boolean7 = board2.moveLeft();
        boolean boolean8 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str5, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        cn.edu.gtiit.game2048.Board.Direction direction3 = cn.edu.gtiit.game2048.Board.Direction.UP;
        boolean boolean4 = cell1.equals((java.lang.Object) direction3);
        java.lang.String str5 = cell1.toString();
        java.lang.String str6 = cell1.toString();
        boolean boolean7 = cell1.isEmpty();
        java.lang.String str8 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.UP + "'", direction3.equals(cn.edu.gtiit.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        int int9 = board2.getScore();
        boolean boolean10 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isLosingBoard();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board board9 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int10 = board9.getScore();
        boolean boolean11 = board9.moveUp();
        boolean boolean12 = board9.addRandomTile();
        int int13 = board9.getSize();
        int int14 = board9.getMaxValue();
        boolean boolean15 = board9.moveDown();
        boolean boolean16 = board9.isWinningBoard();
        int int17 = board9.getScore();
        boolean boolean18 = board9.moveRight();
        boolean boolean19 = board2.equals((java.lang.Object) board9);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2 + "'", int13 == 2);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 2 + "'", int14 == 2);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.moveUp();
        boolean boolean4 = board2.addRandomTile();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.hasEmptyCells();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2 + "'", int8 == 2);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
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
        boolean boolean38 = cell1.isEmpty();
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
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (short) 0, (long) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        boolean boolean6 = board2.isLosingBoard();
        boolean boolean7 = board2.hasEmptyCells();
        boolean boolean8 = board2.moveUp();
        boolean boolean9 = board2.moveLeft();
        boolean boolean10 = board2.isLosingBoard();
        boolean boolean11 = board2.moveUp();
        boolean boolean12 = board2.moveLeft();
        cn.edu.gtiit.game2048.Board.Position position15 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean17 = position15.equals((java.lang.Object) (-1.0d));
        int int18 = position15.col();
        cn.edu.gtiit.game2048.Board.Direction direction19 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean20 = position15.equals((java.lang.Object) direction19);
        java.lang.String str21 = position15.toString();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = board2.equals((java.lang.Object) position15);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction19.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "(35, 10)" + "'", str21, "(35, 10)");
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        cn.edu.gtiit.game2048.Cell cell1 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean3 = cell1.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell5 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean7 = cell5.equals((java.lang.Object) (-1L));
        boolean boolean8 = cell1.canMergeWith(cell5);
        boolean boolean10 = cell1.equals((java.lang.Object) (byte) 100);
        cn.edu.gtiit.game2048.Board.Position position13 = new cn.edu.gtiit.game2048.Board.Position(2048, 0);
        int int14 = position13.row();
        cn.edu.gtiit.game2048.Board.Position position17 = new cn.edu.gtiit.game2048.Board.Position(1, 100);
        java.lang.Object obj18 = null;
        boolean boolean19 = position17.equals(obj18);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean23 = cell21.equals((java.lang.Object) (-1L));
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
        boolean boolean41 = cell21.canMergeWith(cell34);
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str44 = cell43.toString();
        cn.edu.gtiit.game2048.Cell cell46 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean48 = cell46.equals((java.lang.Object) (-1L));
        boolean boolean49 = cell43.canMergeWith(cell46);
        boolean boolean50 = cell21.canMergeWith(cell43);
        cn.edu.gtiit.game2048.Board.Position position53 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        boolean boolean55 = position53.equals((java.lang.Object) (-1.0d));
        int int56 = position53.col();
        cn.edu.gtiit.game2048.Board.Direction direction57 = cn.edu.gtiit.game2048.Board.Direction.LEFT;
        boolean boolean58 = position53.equals((java.lang.Object) direction57);
        boolean boolean60 = position53.equals((java.lang.Object) 0);
        int int61 = position53.row();
        boolean boolean62 = cell43.equals((java.lang.Object) position53);
        boolean boolean63 = position17.equals((java.lang.Object) cell43);
        boolean boolean64 = position13.equals((java.lang.Object) cell43);
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell65 = cell1.mergeWith(cell43);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 2048 + "'", int14 == 2048);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 10 + "'", int56 == 10);
        org.junit.Assert.assertTrue("'" + direction57 + "' != '" + cn.edu.gtiit.game2048.Board.Direction.LEFT + "'", direction57.equals(cn.edu.gtiit.game2048.Board.Direction.LEFT));
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 35 + "'", int61 == 35);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) 10, (long) (short) 0);
        boolean boolean3 = board2.isFull();
        boolean boolean4 = board2.moveRight();
        boolean boolean5 = board2.moveUp();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) ' ', (int) (byte) 1);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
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
        boolean boolean12 = board2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2 + "'", int9 == 2);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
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
        boolean boolean36 = cell8.equals((java.lang.Object) (byte) 100);
        java.lang.String str37 = cell8.toString();
        cn.edu.gtiit.game2048.Cell cell39 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean41 = cell39.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell43 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean45 = cell43.equals((java.lang.Object) (-1L));
        cn.edu.gtiit.game2048.Cell cell47 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean49 = cell47.equals((java.lang.Object) (-1L));
        boolean boolean50 = cell43.canMergeWith(cell47);
        cn.edu.gtiit.game2048.Cell cell52 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell54 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean56 = cell54.equals((java.lang.Object) (-1L));
        boolean boolean57 = cell52.canMergeWith(cell54);
        boolean boolean58 = cell47.canMergeWith(cell52);
        boolean boolean59 = cell39.canMergeWith(cell52);
        java.lang.String str60 = cell52.toString();
        boolean boolean61 = cell8.canMergeWith(cell52);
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
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getSize();
        int int8 = board2.getScore();
        java.lang.String str9 = board2.toString();
        boolean boolean10 = board2.isWinningBoard();
        cn.edu.gtiit.game2048.Cell cell14 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell16 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean18 = cell16.equals((java.lang.Object) (-1L));
        boolean boolean19 = cell14.canMergeWith(cell16);
        cn.edu.gtiit.game2048.Cell cell21 = new cn.edu.gtiit.game2048.Cell(0);
        cn.edu.gtiit.game2048.Cell cell23 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean25 = cell23.equals((java.lang.Object) (-1L));
        boolean boolean26 = cell21.canMergeWith(cell23);
        boolean boolean27 = cell14.canMergeWith(cell21);
        int int28 = cell21.getValue();
        int int29 = cell21.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) '#', 35, cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (35, 35) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n" + "'", str9, "Score: 0\n+------+------+\n|      |      |\n+------+------+\n|     2|     2|\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        boolean boolean5 = board2.hasEmptyCells();
        int int6 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell9 = board2.getCell(100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for a board of size 2");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (byte) 10, 100);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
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
        int int65 = cell50.getValue();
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
        org.junit.Assert.assertTrue("'" + int65 + "' != '" + 0 + "'", int65 == 0);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getMaxValue();
        boolean boolean6 = board2.isFull();
        java.lang.String str7 = board2.toString();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.isLosingBoard();
        int int10 = board2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str7, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.isWinningBoard();
        int int5 = board2.getSize();
        boolean boolean6 = board2.isWinningBoard();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 2 + "'", int5 == 2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) (byte) 0);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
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
        boolean boolean17 = board2.isLosingBoard();
        boolean boolean18 = board2.addRandomTile();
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int3 = position2.col();
        java.lang.String str4 = position2.toString();
        int int5 = position2.col();
        int int6 = position2.col();
        java.lang.String str7 = position2.toString();
        java.lang.Class<?> wildcardClass8 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(35, 10)" + "'", str4, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((-1), (int) '4');
        cn.edu.gtiit.game2048.Board.Position position5 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        int int6 = position5.col();
        java.lang.String str7 = position5.toString();
        int int8 = position5.col();
        int int9 = position5.col();
        int int10 = position5.row();
        boolean boolean11 = position2.equals((java.lang.Object) int10);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(35, 10)" + "'", str7, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 10 + "'", int8 == 10);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 10 + "'", int9 == 10);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 35 + "'", int10 == 35);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isFull();
        boolean boolean9 = board2.moveUp();
        java.lang.String str10 = board2.toString();
        int int11 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n" + "'", str10, "Score: 4\n+------+------+\n|     4|     2|\n+------+------+\n|      |      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.isWinningBoard();
        boolean boolean6 = board2.hasEmptyCells();
        cn.edu.gtiit.game2048.Board.Position position9 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 100, 10);
        int int10 = position9.row();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = board2.equals((java.lang.Object) int10);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        int int6 = board2.getScore();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.addRandomTile();
        boolean boolean10 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 35 + "'", int5 == 35);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) (short) 1, 1);
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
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
        java.lang.String str15 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(0, 1)" + "'", str15, "(0, 1)");
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        int int6 = board2.getSize();
        boolean boolean7 = board2.moveDown();
        int int8 = board2.getMaxValue();
        boolean boolean9 = board2.addRandomTile();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '#', (int) (byte) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col();
        java.lang.String str5 = position2.toString();
        cn.edu.gtiit.game2048.Cell cell7 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str8 = cell7.toString();
        cn.edu.gtiit.game2048.Cell cell10 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean12 = cell10.equals((java.lang.Object) (-1L));
        boolean boolean13 = cell7.canMergeWith(cell10);
        java.lang.String str14 = cell10.toString();
        boolean boolean15 = cell10.isEmpty();
        cn.edu.gtiit.game2048.Cell cell17 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean19 = cell17.equals((java.lang.Object) (-1L));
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
        boolean boolean37 = cell17.canMergeWith(cell30);
        boolean boolean38 = cell10.equals((java.lang.Object) boolean37);
        int int39 = cell10.getValue();
        java.lang.String str40 = cell10.toString();
        boolean boolean41 = position2.equals((java.lang.Object) str40);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(35, 10)" + "'", str3, "(35, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(35, 10)" + "'", str5, "(35, 10)");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveDown();
        boolean boolean5 = board2.isWinningBoard();
        int int6 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2 + "'", int6 == 2);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.addRandomTile();
        java.lang.String str6 = board2.toString();
        int int7 = board2.getSize();
        boolean boolean8 = board2.isLosingBoard();
        boolean boolean9 = board2.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n" + "'", str6, "Score: 0\n+------+------+\n|     2|     2|\n+------+------+\n|     2|      |\n+------+------+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.moveUp();
        boolean boolean6 = board2.isWinningBoard();
        boolean boolean7 = board2.moveDown();
        boolean boolean8 = board2.isLosingBoard();
        cn.edu.gtiit.game2048.Board board11 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean12 = board11.addRandomTile();
        int int13 = board11.getSize();
        int int14 = board11.getScore();
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = board2.equals((java.lang.Object) int14);
            org.junit.Assert.fail("Expected exception of type java.lang.ClassCastException; message: null");
        } catch (java.lang.ClassCastException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 35 + "'", int13 == 35);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        boolean boolean4 = board2.moveUp();
        boolean boolean5 = board2.isFull();
        boolean boolean6 = board2.addRandomTile();
        int int7 = board2.getMaxValue();
        boolean boolean8 = board2.moveDown();
        int int9 = board2.getMaxValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2 + "'", int7 == 2);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) (byte) -1, (long) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position((int) '4', (int) (short) -1);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board(2, (long) 10);
        int int3 = board2.getScore();
        int int4 = board2.getScore();
        int int5 = board2.getScore();
        boolean boolean6 = board2.moveDown();
        int int7 = board2.getScore();
        boolean boolean8 = board2.addRandomTile();
        boolean boolean9 = board2.moveLeft();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        cn.edu.gtiit.game2048.Board board2 = new cn.edu.gtiit.game2048.Board((int) '#', (long) 1);
        boolean boolean3 = board2.addRandomTile();
        int int4 = board2.getSize();
        boolean boolean5 = board2.moveLeft();
        boolean boolean6 = board2.isLosingBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
        cn.edu.gtiit.game2048.Board.Position position2 = new cn.edu.gtiit.game2048.Board.Position(32, 0);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
        cn.edu.gtiit.game2048.Cell cell0 = cn.edu.gtiit.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean2 = cell0.isEmpty();
        int int3 = cell0.getValue();
        int int4 = cell0.getValue();
        cn.edu.gtiit.game2048.Cell cell6 = new cn.edu.gtiit.game2048.Cell(0);
        java.lang.String str7 = cell6.toString();
        cn.edu.gtiit.game2048.Cell cell9 = new cn.edu.gtiit.game2048.Cell(0);
        boolean boolean11 = cell9.equals((java.lang.Object) (-1L));
        boolean boolean12 = cell6.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        java.lang.String str14 = cell9.toString();
        // The following exception was thrown during execution in test generation
        try {
            cn.edu.gtiit.game2048.Cell cell15 = cell0.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The cells cannot be merged");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }
}

