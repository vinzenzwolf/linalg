package linalg.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;

import linalg.algorithms.*;
import linalg.implementations.*;
import linalg.interfaces.*;

class MatrixTest {

    @Test
    void constructorReturnsCopy(){
        Matrix<Real> matrix = new Matrix<>(new Real(1.0), 3, 4);
        Matrix<Real> matrix_copy = new Matrix<>(matrix);
        assertFalse(matrix == matrix_copy); // it is in fact a copy and not itself
        assertEquals(matrix, matrix_copy); // the copy is the same matrix
    }

    @Test
    void rowsAndColsReturnDimensions() {
        Matrix<Real> matrix = new Matrix<>(new Real(0.0), 3, 4);
        assertEquals(3, matrix.rows());
        assertEquals(4, matrix.cols());
    }

    @Test
    void getAndSetAccessEntries() {
        Matrix<Real> matrix = new Matrix<>(new Real(0.0), 2, 2);
        matrix.set(0, 0, new Real(1.0));
        matrix.set(1, 1, new Real(2.0));

        assertEquals(new Real(1.0), matrix.get(0, 0));
        assertEquals(new Real(2.0), matrix.get(1, 1));
    }

    @Test
    void plusAddsMatricesElementWise() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        Matrix<Real> b = matrixOf(new double[][]{{4.0, 3.0}, {2.0, 1.0}});
        Matrix<Real> expected = matrixOf(new double[][]{{5.0, 5.0}, {5.0, 5.0}});

        assertEquals(expected, a.plus(b));
    }

    @Test
    void plusThrowsOnDimensionMismatch() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0}});
        Matrix<Real> b = matrixOf(new double[][]{{1.0, 2.0}});
        assertThrows(IllegalArgumentException.class, () -> a.plus(b));
    }

    @Test
    void minusSubtractsMatricesElementWise() {
        Matrix<Real> a = matrixOf(new double[][]{{5.0, 5.0}, {5.0, 5.0}});
        Matrix<Real> b = matrixOf(new double[][]{{4.0, 3.0}, {2.0, 1.0}});
        Matrix<Real> expected = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});

        assertEquals(expected, a.minus(b));
    }

    @Test
    void minusThrowsOnDimensionMismatch() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0}});
        Matrix<Real> b = matrixOf(new double[][]{{1.0, 2.0}});
        assertThrows(IllegalArgumentException.class, () -> a.minus(b));
    }

    @Test
    void timesPerformsMatrixMultiplication() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        Matrix<Real> b = matrixOf(new double[][]{{2.0, 0.0}, {1.0, 2.0}});
        Matrix<Real> expected = matrixOf(new double[][]{{4.0, 4.0}, {10.0, 8.0}});

        assertEquals(expected, a.times(b));
    }

    @Test
    void timesThrowsWhenInnerDimensionsMismatch() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}});
        Matrix<Real> b = matrixOf(new double[][]{{1.0, 2.0}});
        assertThrows(IllegalArgumentException.class, () -> a.times(b));
    }

    @Test
    void timesVectorComputesProduct() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}});
        Vector<Real> v = vectorOf(1.0, 1.0, 1.0);
        Vector<Real> expected = vectorOf(6.0, 15.0);

        assertEquals(expected, a.times(v));
    }

    @Test
    void timesVectorThrowsWhenDimensionsMismatch() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}});
        Vector<Real> v = vectorOf(1.0);
        assertThrows(IllegalArgumentException.class, () -> a.times(v));
    }

    @Test
    void scalarMultiplyScalesMatrix() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, -2.0}, {3.0, 4.0}});
        Matrix<Real> expected = matrixOf(new double[][]{{2.0, -4.0}, {6.0, 8.0}});

        assertEquals(expected, matrix.scalarMultiply(new Real(2.0)));
    }

    @Test
    void transposeSwapsRowsAndColumns() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}});
        Matrix<Real> expected = matrixOf(new double[][]{{1.0, 4.0}, {2.0, 5.0}, {3.0, 6.0}});

        assertEquals(expected, matrix.transpose());
    }

    @Test
    void isSquareDetectsSquareMatrices() {
        assertTrue(matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}}).isSquare());
        assertFalse(matrixOf(new double[][]{{1.0, 2.0, 3.0}}).isSquare());
    }

    @Test
    void isSymmetricDetectsSymmetry() {
        Matrix<Real> symmetric = matrixOf(new double[][]{{1.0, 2.0}, {2.0, 3.0}});
        Matrix<Real> notSymmetric = matrixOf(new double[][]{{1.0, 0.0}, {3.0, 1.0}});

        assertTrue(symmetric.isSymmetric());
        assertFalse(notSymmetric.isSymmetric());
    }

    @Test
    void isDiagonalDetectsDiagonalMatrices() {
        Matrix<Real> diagonal = matrixOf(new double[][]{{1.0, 0.0}, {0.0, 3.0}});
        Matrix<Real> nonDiagonal = matrixOf(new double[][]{{1.0, 1.0}, {0.0, 1.0}});

        assertTrue(diagonal.isDiagonal());
        assertFalse(nonDiagonal.isDiagonal());
        assertFalse(matrixOf(new double[][]{{1.0, 2.0, 3.0}}).isDiagonal());
    }

    @Test
    void isUpperTriangularDetectsProperty() {
        Matrix<Real> upper = matrixOf(new double[][]{{1.0, 2.0, 3.0}, {0.0, 4.0, 5.0}, {0.0, 0.0, 6.0}});
        Matrix<Real> notUpper = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});

        assertTrue(upper.isUpperTriangular());
        assertFalse(notUpper.isUpperTriangular());
        assertFalse(matrixOf(new double[][]{{1.0, 2.0, 3.0}}).isUpperTriangular());
    }

    @Test
    void isLowerTriangularDetectsProperty() {
        Matrix<Real> lower = matrixOf(new double[][]{{1.0, 0.0, 0.0}, {2.0, 3.0, 0.0}, {4.0, 5.0, 6.0}});
        Matrix<Real> notLower = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});

        assertTrue(lower.isLowerTriangular());
        assertFalse(notLower.isLowerTriangular());
        assertFalse(matrixOf(new double[][]{{1.0, 2.0, 3.0}}).isLowerTriangular());
    }

    @Test
    void getRowReturnsLiveView() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        RowVector<Real, Matrix<Real>> row = matrix.getRow(0);

        row.set(1, new Real(5.0));
        assertEquals(new Real(5.0), matrix.get(0, 1));
    }

    @Test
    void getColumnReturnsLiveView() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        ColumnVector<Real, Matrix<Real>> column = matrix.getColumn(1);

        column.set(1, new Real(5.0));
        assertEquals(new Real(5.0), matrix.get(1, 1));
    }

    @Test
    void equalsDetectsDifferentMatrices() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        Matrix<Real> b = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 5.0}});
        assertNotEquals(a, b);
    }

    @Test
    void equalsReturnsFalseForDifferentType() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0}});
        assertNotEquals(matrix, new Object());
    }

    @Test
    void hashCodeMatchesForEqualMatrices() {
        Matrix<Real> a = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        Matrix<Real> b = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        assertEquals(a.hashCode(), b.hashCode());
    }


    @Test
    void testExchangeRows() {
        // Create a 2x3 matrix
        Matrix<Real> A = new Matrix<>(new Real(0), 2, 3);

        // Fill first row with [1,2,3]
        A.set(0, 0, new Real(1));
        A.set(0, 1, new Real(2));
        A.set(0, 2, new Real(3));

        // Fill second row with [4,5,6]
        A.set(1, 0, new Real(4));
        A.set(1, 1, new Real(5));
        A.set(1, 2, new Real(6));

        // Swap rows 0 and 1
        A.exchangeRows(0, 1);

        // After swapping, row 0 should be [4,5,6]
        assertEquals(new Real(4), A.get(0, 0));
        assertEquals(new Real(5), A.get(0, 1));
        assertEquals(new Real(6), A.get(0, 2));

        // And row 1 should be [1,2,3]
        assertEquals(new Real(1), A.get(1, 0));
        assertEquals(new Real(2), A.get(1, 1));
        assertEquals(new Real(3), A.get(1, 2));
    }

    @Test
    void testInverseOnRationals() {
        Random rand = new Random();

        double total_residual_norm = 0.0;
        double worst_residual_norm = 0.0;
        int number_of_gauss = 0;

        for (int k = 0; k < 10; k++) {

            Rational[][] A_array = new Rational[10][10];

            for (int i = 0; i< 10; i++) {
                for (int j = 0; j < 10; j++) {
                    A_array[i][j] = new Rational(rand.nextInt(), rand.nextInt());
                }
            }

            Matrix<Rational> A = new Matrix<>(A_array);

            // this test assumes A to be invertible (chances are high :) ) 
            Matrix<Rational> A_inv = A.inverse();

            Matrix<Rational> I = A.identity();

            assertEquals(A.times(A_inv), I);

        }


    }

    @Test
    void testEdgeCasesZeroDimensions() {

        Matrix<Real> zeroCols = new Matrix<>(new Real(1), 10,0);
        Matrix<Real> zeroRows = new Matrix<>(new Real(1), 0,10);
        Matrix<Real> zeroMatrix = new Matrix<>(new Real(1), 0,0);

        // cannot access an element
        assertThrows(IndexOutOfBoundsException.class, () -> zeroCols.get(0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> zeroRows.get(0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> zeroMatrix.get(0, 0));

        // appearance of zero dimension matrix
        // System.out.println("ZeroCols:");
        // System.out.println(zeroCols);
        // System.out.println("ZeroRows:");
        // System.out.println(zeroRows);
        // System.out.println("ZeroMatrix:");
        // System.out.println(zeroMatrix);

        // only matrices of same dimension should be equal
        assertNotEquals(zeroRows, zeroCols);

        // check plus
        assertEquals(zeroRows.plus(zeroRows), zeroRows);

        // 10 x 0 Matrix times 0x 10 Matrix = 10 x 10 matrix with zero entries
        assertEquals(zeroCols.times(zeroRows), new Matrix<Real>(new Real(0), 10, 10));

        // access a column with zero rows
        assertEquals("[]", zeroRows.getColumn(0).toString());

        // acces a column with zero columns
        assertThrows(IndexOutOfBoundsException.class, () -> zeroCols.getColumn(0));

        assertEquals(zeroMatrix, zeroMatrix.identity());
        assertEquals(zeroMatrix, zeroMatrix.inverse());

        Vector<Real> zeroVector = new Vector<>(new Real(1), 0);

        // test GaussJordan
        GaussJordanElimination<Real> gje = new GaussJordanElimination<>(zeroMatrix, zeroVector);
        gje.eliminate();
        
        assertEquals(new Vector<>(new Real(10), 0), gje.directSolution());
    }

    @Test
    void testValidMatrixCreation() {
        Rational scalar = new Rational(1,1);  // or whatever your Scalar type is
        Matrix<Rational> M = new Matrix<>(scalar, 2, 3, 1.0, 2.0, 3.0, 4.0, 5.0, 6.0);

        assertEquals(2, M.rows());
        assertEquals(3, M.cols());
        assertEquals(new Rational(1,1), M.get(0,0));
        assertEquals(new Rational(6,1), M.get(1,2));
    }

    @Test
    void testValuesNull() {
        Rational scalar = new Rational(1,1);
        assertThrows(IllegalArgumentException.class,
            () -> new Matrix<>(scalar, 2, 2, (double[]) null));
    }

    @Test
    void testDimensionMismatch() {
        Rational scalar = new Rational(1,1);
        assertThrows(IllegalArgumentException.class,
            () -> new Matrix<>(scalar, 2, 3, 1.0, 2.0, 3.0));  // needs 6 values
    }

    @Test
    void testInvalidDimensions() {
        Rational scalar = new Rational(1,1);
        assertThrows(IllegalArgumentException.class,
            () -> new Matrix<>(scalar, 0, 3, 1.0, 2.0, 3.0));
        assertThrows(IllegalArgumentException.class,
            () -> new Matrix<>(scalar, 2, 0, 1.0, 2.0));
        assertThrows(IllegalArgumentException.class,
            () -> new Matrix<>(scalar, -1, 2, 1.0, 2.0));
    }

    @Test
    void testSingleElementMatrix() {
        Rational scalar = new Rational(1,1);
        Matrix<Rational> M = new Matrix<>(scalar, 1, 1, 42.0);
        assertEquals(1, M.rows());
        assertEquals(1, M.cols());
        assertEquals(new Rational(42,1), M.get(0,0));
    }

    @Test
    void testRowWiseOrder() {
        Rational scalar = new Rational(1,1);
        Matrix<Rational> M = new Matrix<>(scalar, 2, 2, 1.0, 2.0, 3.0, 4.0);

        // Row 0: [1, 2]
        assertEquals(new Rational(1,1), M.get(0,0));
        assertEquals(new Rational(2,1), M.get(0,1));

        // Row 1: [3, 4]
        assertEquals(new Rational(3,1), M.get(1,0));
        assertEquals(new Rational(4,1), M.get(1,1));
    }


    private static Matrix<Real> matrixOf(double[][] values) {
        int rows = values.length;
        int cols = values[0].length;
        Matrix<Real> matrix = new Matrix<>(new Real(0.0), rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix.set(i, j, new Real(values[i][j]));
            }
        }
        return matrix;
    }

    private static Vector<Real> vectorOf(double... values) {
        Vector<Real> vector = new Vector<>(new Real(0.0), values.length);
        for (int i = 0; i < values.length; i++) {
            vector.set(i, new Real(values[i]));
        }
        return vector;
    }
}
