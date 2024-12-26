package linalg;
    
// By implementing Scalar<F>, F becomes an algebraic field
public interface Scalar<F extends Scalar<F>>
{
    // f = this

    // f+g
    F plus (F g);

    // -f
    F negative ();

    // 0
    F zero();              

    // f*g
    F times (F g);

     // 1/f
    F inverse();

    // 1
    F one();               

    // d
    F valueOf (double d);

    // f
    double doubleValue();

    // f==g?
    boolean isEqualTo (F g);

    // f-g
    default F minus (F g)
    {
	return plus (g.negative());
    }

    // f/g
    default F over (F g)
    {
	return times (g.inverse());
    }

    // f==0?
    default boolean isZero() {
	return isEqualTo (zero());
    }

    // f==1?
    default boolean isOne() {
	return isEqualTo (one());
    }
}
