package linalg;

// By implementing Vector<V,F>, V becomes an F-vector space
public interface Vector<V, F extends Scalar<F>>
{
    F getScalar();            // some element of F
    
    // v = this
    V add (V w);             // v + w
    V multiply (F lambda);   // lambda * v
   
    default V ZERO ()         // 0
    {
	// 0 = 0*v
	return multiply (getScalar().ZERO());
    }
    
    default V negate ()     // -v
    {
	// -v = (-1)*v
	return multiply (getScalar().ONE().negate());
    }

    default V divide (F lambda) // v / lambda
    {
	// v/lambda = (1/lambda)*v
	return multiply (lambda.invert());
    }

    default V copy()          // v
    {
	return multiply (getScalar().ONE());
    }
}

