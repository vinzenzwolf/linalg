import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import linalg.implementations.Rational;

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


    // tests for convenience constructor
    @Test
    void testPositiveExponentShiftsNumerator() {
        // 2^3 = 8.0
        Rational r = new Rational(8.0);

        // Expected: numerator = 8, denominator = 1
        assertEquals(BigInteger.valueOf(8), r.getNumerator());
        assertEquals(BigInteger.ONE, r.getDenominator());
    }

    @Test
    void testNegativeExponentShiftsDenominator() {
        // 2^-3 = 0.125
        Rational r = new Rational(0.125);

        // Expected: numerator = 1, denominator = 8
        assertEquals(BigInteger.ONE, r.getNumerator());
        assertEquals(BigInteger.valueOf(8), r.getDenominator());
    }

    @Test
    void testExponentZeroDoesNothing() {
        // 2^0 = 1.0
        Rational r = new Rational(1.0);

        // Expected: numerator = 1, denominator = 1
        assertEquals(BigInteger.ONE, r.getNumerator());
        assertEquals(BigInteger.ONE, r.getDenominator());
    }

    @Test
    void testFractionWithPositiveExponent() {
        // 1.5 × 2^2 = 6.0
        Rational r = new Rational(6.0);

        assertEquals(BigInteger.valueOf(6), r.getNumerator());
        assertEquals(BigInteger.ONE, r.getDenominator());
    }

    @Test
    void testFractionWithNegativeExponent() {
        // 1.5 × 2^-2 = 0.375 = 3/8
        Rational r = new Rational(0.375);

        assertEquals(BigInteger.valueOf(3), r.getNumerator());
        assertEquals(BigInteger.valueOf(8), r.getDenominator());
    }

    @Test
    void testSymmetryForPowerOfTwo() {
        // For every power of two, denominator * value == numerator
        double[] powers = {-10, -3, 0, 4, 8};
        for (double p : powers) {
            double val = Math.pow(2, p);
            Rational r = new Rational(val);
            // numerator / denominator should equal val
            double reconstructed = r.getNumerator().doubleValue() / r.getDenominator().doubleValue();
            assertEquals(val, reconstructed, 0.0, "Failed for exponent " + p);
        }
    }
}
