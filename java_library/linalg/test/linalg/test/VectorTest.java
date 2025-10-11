package linalg.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import linalg.implementations.*;
import linalg.interfaces.*;

class VectorTest {

    @Test
    void constructorInitializesEntriesToScalar() {
        Vector<Real> vector = new Vector<>(new Real(0.0), 3);
        assertEquals(3, vector.size());
        assertEquals(new Real(0.0), vector.get(0));
        assertEquals(new Real(0.0), vector.get(1));
        assertEquals(new Real(0.0), vector.get(2));
    }

    @Test
    void copyConstructor() {
        Vector<Real> vector = new Vector<>(new Real(1.2), 5);
        Vector<Real> vector_copy = new Vector<>(vector);
        assertFalse(vector == vector_copy); //vector_copy isn't the same thing as vector
        assertEquals(vector, vector_copy); //but both vectors have the same entries
    }


    @Test
    void setAndGetAccessEntries() {
        Vector<Real> vector = new Vector<>(new Real(0.0), 2);
        vector.set(0, new Real(1.0));
        vector.set(1, new Real(2.0));

        assertEquals(new Real(1.0), vector.get(0));
        assertEquals(new Real(2.0), vector.get(1));
    }

    @Test
    void plusAddsComponentWise() {
        Vector<Real> a = vectorOf(1.0, 2.0, 3.0);
        Vector<Real> b = vectorOf(3.0, 2.0, 1.0);
        assertEquals(vectorOf(4.0, 4.0, 4.0), a.plus(b));
    }

    @Test
    void plusThrowsOnDimensionMismatch() {
        Vector<Real> a = vectorOf(1.0, 2.0);
        Vector<Real> b = vectorOf(1.0, 2.0, 3.0);
        assertThrows(IllegalArgumentException.class, () -> a.plus(b));
    }

    @Test
    void plusInplaceMutatesVector() {
        Vector<Real> a = vectorOf(1.0, 2.0, 3.0);
        Vector<Real> b = vectorOf(3.0, 2.0, 1.0);
        a.plus_inplace(b);
        assertEquals(vectorOf(4.0, 4.0, 4.0), a);
    }

    @Test
    void minusSubtractsComponentWise() {
        Vector<Real> a = vectorOf(4.0, 4.0, 4.0);
        Vector<Real> b = vectorOf(1.0, 2.0, 3.0);
        assertEquals(vectorOf(3.0, 2.0, 1.0), a.minus(b));
    }

    @Test
    void minusInplaceMutatesVector() {
        Vector<Real> a = vectorOf(4.0, 4.0, 4.0);
        Vector<Real> b = vectorOf(1.0, 2.0, 3.0);
        a.minus_inplace(b);
        assertEquals(vectorOf(3.0, 2.0, 1.0), a);
    }

    @Test
    void scaledMinusInplaceSubtractsScaledVector() {
        Vector<Real> a = vectorOf(4.0, 4.0, 4.0);
        Vector<Real> b = vectorOf(1.0, 2.0, 3.0);
        a.minus_inplace(new Real(2.0), b);
        assertEquals(vectorOf(2.0, 0.0, -2.0), a);
    }

    @Test
    void timesScalesAllEntries() {
        Vector<Real> vector = vectorOf(1.0, -2.0, 3.0);
        assertEquals(vectorOf(2.0, -4.0, 6.0), vector.times(new Real(2.0)));
    }

    @Test
    void timesInplaceScalesVector() {
        Vector<Real> vector = vectorOf(1.0, -2.0, 3.0);
        vector.times_inplace(new Real(2.0));
        assertEquals(vectorOf(2.0, -4.0, 6.0), vector);
    }

    @Test
    void negateFlipsSigns() {
        Vector<Real> vector = vectorOf(1.0, -2.0, 3.0);
        assertEquals(vectorOf(-1.0, 2.0, -3.0), vector.negate());
    }

    @Test
    void scalarProductComputesDotProduct() {
        Vector<Real> a = vectorOf(1.0, 2.0, 3.0);
        Vector<Real> b = vectorOf(4.0, 5.0, 6.0);
        assertEquals(new Real(32.0), a.scalarProduct(b));
    }

    @Test
    void equalsDetectsDifferentVectors() {
        assertNotEquals(vectorOf(1.0, 2.0, 3.0), vectorOf(3.0, 2.0, 1.0));
    }

    @Test
    void hashCodeMatchesForEqualVectors() {
        assertEquals(vectorOf(1.0, 2.0, 3.0).hashCode(), vectorOf(1.0, 2.0, 3.0).hashCode());
    }

    @Test
    void toStringListsEntries() {
        assertEquals("[1.0, 2.0, 3.0]", vectorOf(1.0, 2.0, 3.0).toString());
    }

    @Test
    void vectorsWithZeroDimension(){

        Vector<Real> v = new Vector<>(new Real(0),0);

        // v == v
        assertEquals(v, v);

        // c*v = v
        assertEquals(v.times(new Real(100)), v);

        // v+v == v
        assertEquals(v.plus(v), v);

        // v (+) v == v
        assertEquals(v.plus_inplace(v),v);

        // v-v == v
        assertEquals(v.minus(v), v);

        // v(-)v == v
        assertEquals(v.minus_inplace(v), v);

        // v (-) 10*v == v
        assertEquals(v.minus_inplace(new Real(10), v), v);

        // -v == v
        assertEquals(v.negate(), v);

        // v^Tv = 0
        assertEquals(v.scalarProduct(v), new Real(0));

        // ||v||_2 = 0
        assertEquals(v.euclideanNorm(), 0.0); 

    }

    private static Vector<Real> vectorOf(double... values) {
        Real zero = new Real(0.0);
        Vector<Real> vector = new Vector<>(zero, values.length);
        for (int i = 0; i < values.length; i++) {
            vector.set(i, new Real(values[i]));
        }
        return vector;
    }
}
