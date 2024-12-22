package linalg;

// By implementing AbstractVector<V,F>, V becomes an F-vector space
public interface AbstractVector<V, F extends Scalar<F>>
{
    F getScalar();            // some element of F
    
    // v = this
    V add (V w);             // v + w
    V multiply (F lambda);   // lambda * v
   
    default V zero ()         // 0
    {
	// 0 = 0*v
	return multiply (getScalar().zero());
    }
    
    default V negate ()     // -v
    {
	// -v = (-1)*v
	return multiply (getScalar().one().negate());
    }

    default V divide (F lambda) // v / lambda
    {
	// v/lambda = (1/lambda)*v
	return multiply (lambda.invert());
    }

    default V copy()          // v
    {
	return multiply (getScalar().one());
    }
}

