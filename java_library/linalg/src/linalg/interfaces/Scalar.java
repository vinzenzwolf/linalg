package linalg.interfaces;

/*
 * A Scalar should represent an algebraic field (such as rational numbers, real numbers, Galois field etc.)
 * Therefore it has to support the basic field operations: addition, subtraction, multiplication, division,
 * as well as additive and multiplicative inverses and neutral elements.
 * See: https://en.wikipedia.org/wiki/Field_(mathematics) or script "Diskrete Mathematik"
*/

public interface Scalar<F extends Scalar<F>> extends Comparable<F>{

    // f == this

    // f + g
    F plus(F g);

    // f - g
    F minus(F g);

    // f * g
    F times(F g);

    // f / g
    F dividedBy(F g);

    // (-f)
    F negate();

    // 1/f
    F inverse();

    // neutral element for addition
    F zero();

    // neutral element for multiplication
    F one();

    // return a new object with double value val
    F valueOf(double val);

    // return (approximate) value as double
    double getValue();

    // convencience method for checking zero value
    default boolean isZero() {
        return this.equals(zero());
    }

    // overwrite compareTo function
    @Override
    int compareTo(F other);
}