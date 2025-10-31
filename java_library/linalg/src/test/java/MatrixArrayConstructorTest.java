import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import linalg.implementations.Matrix;
import linalg.implementations.Real;

class MatrixArrayConstructorTest {

    @Test
    void testSquareMatrix() {
        Real[][] values = {
            { new Real(1), new Real(2) },
            { new Real(3), new Real(4) }
        };

        Matrix<Real> A = new Matrix<>(values);

        assertEquals(2, A.rows());
        assertEquals(2, A.cols());
        assertEquals(new Real(1), A.get(0,0));
        assertEquals(new Real(2), A.get(0,1));
        assertEquals(new Real(3), A.get(1,0));
        assertEquals(new Real(4), A.get(1,1));
    }

    @Test
    void testNonSquareMatrix() {
        Real[][] values = {
            { new Real(1), new Real(2), new Real(3) },
            { new Real(4), new Real(5), new Real(6) }
        };

        Matrix<Real> A = new Matrix<>(values);

        assertEquals(2, A.rows());
        assertEquals(3, A.cols());
        assertEquals(new Real(6), A.get(1,2));
    }

    @Test
    void testSingleElementMatrix() {
        Real[][] values = { { new Real(42) } };

        Matrix<Real> A = new Matrix<>(values);

        assertEquals(1, A.rows());
        assertEquals(1, A.cols());
        assertEquals(new Real(42), A.get(0,0));
    }

    @Test
    void testThrowsOnNullArray() {
        Real[][] nullArray = null;
        assertThrows(IllegalArgumentException.class, () -> new Matrix<>(nullArray));
    }

    @Test
    void testThrowsOnEmptyArray() {
        Real[][] empty = new Real[0][0];
        assertThrows(IllegalArgumentException.class, () -> new Matrix<>(empty));
    }

    @Test
    void testThrowsOnJaggedArray() {
        Real[][] jagged = {
            { new Real(1), new Real(2) },
            { new Real(3) }
        };
        assertThrows(IllegalArgumentException.class, () -> new Matrix<>(jagged));
    }
}