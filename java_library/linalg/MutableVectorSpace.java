package linalg;

// By implementing MutableVectorSpace<V,F>, V becomes an F-vector space
// with mutable vector operations
public interface MutableVectorSpace<V, F extends Field<F>>
{
    // v = this
    F getScalar();            // some element of F
    void add (V w);           // v=v+w 
    void multiply (F lambda); // v=v*lambda
    boolean isEqualTo (V w);  // v==w?

    default void setZero ()   // v = 0
    {
	// 0 = 0*v
	this.multiply (getScalar().zero());
    }

    default void negate ()    // v = -v
    {
	// -v = (-1)*v
	this.multiply (getScalar().one().negative());
    }

    default void set (V w)    // v = w
    {
	this.setZero(); this.add (w);
    }
}

