import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import linalg.implementations.GF2;

public class GF2Test {

    @Test
    void testPlus() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertEquals(zero, zero.plus(zero));
        assertEquals(one,  zero.plus(one));    // 0 + 1 = 1
        assertEquals(one,  one.plus(zero));    // 1 + 0 = 1
        assertEquals(zero, one.plus(one));     // 1 + 1 = 0
    }

    @Test
    void testMinus() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        // same as plus in GF2
        assertEquals(zero, zero.minus(zero));
        assertEquals(one,  zero.minus(one));
        assertEquals(one,  one.minus(zero));
        assertEquals(zero, one.minus(one));
    }

    @Test
    void testTimes() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertEquals(zero, zero.times(zero));
        assertEquals(zero, zero.times(one));
        assertEquals(zero, one.times(zero));
        assertEquals(one,  one.times(one));
    }

    @Test
    void testDividedBy() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertEquals(one, one.dividedBy(one));
        assertEquals(zero, zero.dividedBy(one));

        assertThrows(ArithmeticException.class, () -> {
            one.dividedBy(zero);
        });
    }

    @Test
    void testNegate() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        // negation is identity in GF2
        assertEquals(zero, zero.negate());
        assertEquals(one,  one.negate());
    }

    @Test
    void testInverse() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertEquals(one, one.inverse());
        assertThrows(ArithmeticException.class, zero::inverse);
    }

    @Test
    void testZeroAndOne() {
        GF2 sample = new GF2(1);

        assertEquals(new GF2(0), sample.zero());
        assertEquals(new GF2(1), sample.one());
    }

    @Test
    void testGetValue() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertEquals(0.0, zero.getValue());
        assertEquals(1.0, one.getValue());
    }

    @Test
    void testEqualsAndHashCode() {
        GF2 a = new GF2(0);
        GF2 b = new GF2(0);
        GF2 c = new GF2(1);

        assertEquals(a, b);
        assertNotEquals(a, c);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void testCompareTo() {
        GF2 zero = new GF2(0);
        GF2 one  = new GF2(1);

        assertTrue(zero.compareTo(one) < 0);
        assertTrue(one.compareTo(zero) > 0);
        assertEquals(0, one.compareTo(new GF2(1)));
    }

    @Test
    void testToString() {
        assertEquals("0", new GF2(0).toString());
        assertEquals("1", new GF2(1).toString());
    }

    @Test
    void testConstructorModuloBehavior() {
        // any even number becomes 0, odd number becomes 1
        assertEquals(new GF2(0), new GF2(2));
        assertEquals(new GF2(1), new GF2(3));
        assertEquals(new GF2(0), new GF2(100));
        assertEquals(new GF2(1), new GF2(101));
    }
}
