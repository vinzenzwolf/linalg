import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import linalg.implementations.Real;

class RealTest {

    @Test
    void plusAddsValues() {
        Real a = new Real(1.5);
        Real b = new Real(2.5);
        assertEquals(new Real(4.0), a.plus(b));
    }

    @Test
    void minusSubtractsValues() {
        Real a = new Real(5.0);
        Real b = new Real(3.0);
        assertEquals(new Real(2.0), a.minus(b));
    }

    @Test
    void timesMultipliesValues() {
        Real a = new Real(3.0);
        Real b = new Real(2.0);
        assertEquals(new Real(6.0), a.times(b));
    }

    @Test
    void dividedByDividesValues() {
        Real a = new Real(9.0);
        Real b = new Real(3.0);
        assertEquals(new Real(3.0), a.dividedBy(b));
    }

    @Test
    void negateFlipsSign() {
        Real value = new Real(7.5);
        assertEquals(new Real(-7.5), value.negate());
    }

    @Test
    void inverseInvertsValue() {
        Real value = new Real(4.0);
        assertEquals(new Real(0.25), value.inverse());
    }

    @Test
    void zeroReturnsAdditiveIdentity() {
        Real exemplar = new Real(13.0);
        assertEquals(new Real(0.0), exemplar.zero());
    }

    @Test
    void oneReturnsMultiplicativeIdentity() {
        Real exemplar = new Real(13.0);
        assertEquals(new Real(1.0), exemplar.one());
    }

    @Test
    void getValueReturnsPrimitive() {
        Real value = new Real(42.0);
        assertEquals(42.0, value.getValue());
    }

    @Test
    void equalsMatchesSameValue() {
        assertEquals(new Real(3.14), new Real(3.14));
    }

    @Test
    void equalsReturnsFalseForDifferentValue() {
        assertNotEquals(new Real(2.0), new Real(3.0));
    }

    @Test
    void hashCodeMatchesForEqualValues() {
        assertEquals(new Real(3.14).hashCode(), new Real(3.14).hashCode());
    }

    @Test
    void toStringContainsValue() {
        assertEquals("2.5", new Real(2.5).toString());
    }

    @Test
    void isZeroChecksForZero() {
        Real zero = new Real(0);
        Real non_zero = new Real(-12);
        assertTrue(zero.isZero());
        assertFalse(non_zero.isZero());
    }
}
