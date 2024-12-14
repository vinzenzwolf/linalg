package linalg;

// By implementing VectorSpace<V,F>, V becomes an F-vector space
// with immutable vector operations
public interface VectorSpace<V, F extends Field<F>>
{
    // v = this
    F getScalar();            // some element of F
    V plus (V w);             // v+w
    V times (F lambda);       // lambda*v
    boolean isEqualTo (V w);  // v==w?
    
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

