package linalg.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import linalg.implementations.*;
import linalg.interfaces.*;
import java.math.BigInteger;

class RationalTest {

    @Test
    void constructorsNormalizeValues() {
        Rational fromInts = new Rational(2, 4);
        Rational fromBigInts = new Rational(BigInteger.valueOf(-6), BigInteger.valueOf(-9));

        assertEquals(new Rational(1, 2), fromInts);
        assertEquals(new Rational(2, 3), fromBigInts);
    }

    @Test
    void plusAddsRationals() {
        Rational a = new Rational(1, 3);
        Rational b = new Rational(1, 6);
        assertEquals(new Rational(1, 2), a.plus(b));
    }

    @Test
    void minusSubtractsRationals() {
        Rational a = new Rational(5, 6);
        Rational b = new Rational(1, 2);
        assertEquals(new Rational(1, 3), a.minus(b));
    }

    @Test
    void timesMultipliesRationals() {
        Rational a = new Rational(2, 3);
        Rational b = new Rational(3, 5);
        assertEquals(new Rational(2, 5), a.times(b));
    }

    @Test
    void dividedByDividesRationals() {
        Rational a = new Rational(3, 4);
        Rational b = new Rational(2, 5);
        assertEquals(new Rational(15, 8), a.dividedBy(b));
    }

    @Test
    void negateFlipsSign() {
        Rational value = new Rational(7, 9);
        assertEquals(new Rational(-7, 9), value.negate());
    }

    @Test
    void inverseSwapsNumeratorAndDenominator() {
        Rational value = new Rational(3, 7);
        assertEquals(new Rational(7, 3), value.inverse());
    }

    @Test
    void zeroReturnsAdditiveIdentity() {
        Rational sample = new Rational(5, 11);
        assertEquals(new Rational(0, 1), sample.zero());
    }

    @Test
    void oneReturnsMultiplicativeIdentity() {
        Rational sample = new Rational(5, 11);
        assertEquals(new Rational(1, 1), sample.one());
    }

    @Test
    void equalsDetectsDifferentValues() {
        assertNotEquals(new Rational(1, 2), new Rational(2, 3));
    }

    @Test
    void hashCodeMatchesForEqualValues() {
        assertEquals(new Rational(2, 5).hashCode(), new Rational(2, 5).hashCode());
    }

    @Test
    void toStringOmitsDenominatorForIntegers() {
        assertEquals("(4)", new Rational(8, 2).toString());
    }

    @Test
    void toStringIncludesSlashForFractions() {
        assertEquals("(3/5)", new Rational(3, 5).toString());
    }

    @Test
    void isZeroChecksForZero() {
        Rational zero = new Rational(0, 1);
        Rational non_zero = new Rational(-12, 6);
        assertTrue(zero.isZero());
        assertFalse(non_zero.isZero());
    }
}
