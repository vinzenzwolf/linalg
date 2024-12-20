package linalg;

// By implementing Vector<V,F>, V becomes an F-vector space
public interface Vector<V, F extends Scalar<F>>
{
    F getScalar();            // some element of F
    
    // v = this
    V plus (V w);             // v + w
    V times (F lambda);       // lambda * v
   
    default V zero ()         // 0
    {
	// 0 = 0*v
	return times (getScalar().zero());
    }
    
    default V negative ()     // -v
    {
	// -v = (-1)*v
	return times (getScalar().one().negative());
    }

    default V copy()          // v
    {
	return times (getScalar().one());
    }
}

