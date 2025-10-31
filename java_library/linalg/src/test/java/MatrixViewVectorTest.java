import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import linalg.implementations.ColumnVector;
import linalg.implementations.Matrix;
import linalg.implementations.Real;
import linalg.implementations.RowVector;
import linalg.implementations.Vector;

class MatrixViewVectorTest {

    @Test
    void rowVectorReflectsMatrixRow() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0, 3.0}, {4.0, 5.0, 6.0}});
        RowVector<Real, Matrix<Real>> row = matrix.getRow(1);

        assertEquals(new Real(4.0), row.get(0));
        assertEquals(new Real(5.0), row.get(1));
        assertEquals(new Real(6.0), row.get(2));

        row.set(0, new Real(7.0));
        assertEquals(new Real(7.0), matrix.get(1, 0));
    }

    @Test
    void rowVectorAsVectorCreatesCopy() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        RowVector<Real, Matrix<Real>> row = matrix.getRow(0);
        Vector<Real> copy = row.asVector();

        assertEquals(vectorOf(1.0, 2.0), copy);

        row.set(0, new Real(10.0));
        assertEquals(vectorOf(1.0, 2.0), copy, "copy should stay unchanged");
    }

    @Test
    void rowVectorImmutableOperationsThrow() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        RowVector<Real, Matrix<Real>> row = matrix.getRow(0);

        assertThrows(UnsupportedOperationException.class, () -> row.plus(row));
        assertThrows(UnsupportedOperationException.class, () -> row.minus(row));
        assertThrows(UnsupportedOperationException.class, () -> row.times(new Real(2.0)));
        assertThrows(UnsupportedOperationException.class, row::negate);
    }

    @Test
    void columnVectorReflectsMatrixColumn() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}, {5.0, 6.0}});
        ColumnVector<Real, Matrix<Real>> column = matrix.getColumn(1);

        assertEquals(new Real(2.0), column.get(0));
        assertEquals(new Real(4.0), column.get(1));
        assertEquals(new Real(6.0), column.get(2));

        column.set(1, new Real(40.0));
        assertEquals(new Real(40.0), matrix.get(1, 1));
    }

    @Test
    void columnVectorAsVectorCreatesCopy() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        ColumnVector<Real, Matrix<Real>> column = matrix.getColumn(0);
        Vector<Real> copy = column.asVector();

        assertEquals(vectorOf(1.0, 3.0), copy);

        column.set(0, new Real(10.0));
        assertEquals(vectorOf(1.0, 3.0), copy);
    }

    @Test
    void columnVectorImmutableOperationsThrow() {
        Matrix<Real> matrix = matrixOf(new double[][]{{1.0, 2.0}, {3.0, 4.0}});
        ColumnVector<Real, Matrix<Real>> column = matrix.getColumn(0);

        assertThrows(UnsupportedOperationException.class, () -> column.plus(column));
        assertThrows(UnsupportedOperationException.class, () -> column.minus(column));
        assertThrows(UnsupportedOperationException.class, () -> column.times(new Real(2.0)));
        assertThrows(UnsupportedOperationException.class, column::negate);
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
