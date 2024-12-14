package linalg;

// By implementing VectorSpace<V,F>, V becomes an F-vector space
public interface VectorSpace<V, F extends Field<F>>
{
    // v = this
    
    // mutable vector operations
    void add (V w);           // v = v + w 
    void multiply (F lambda); // v = v * lambda
    
    // immutable vector operations
    V plus (V w);             // v + w
    V times (F lambda);       // lambda * v

    boolean isEqualTo (V w);  // v == w?

    F getScalar();            // some element of F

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
    
    default V zero ()         // 0
    {
	// 0 = 0*v
	return this.times (getScalar().zero());
    }
    
    default V negative ()     // -v
    {
	// -v = (-1)*v
	return this.times (getScalar().one().negative());
    }

    default V copy()          // v
    {
	return this.times (getScalar().one());
    }
}

