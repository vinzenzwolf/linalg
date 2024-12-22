package linalg;

// By implementing AbstractVector<V,F>, V becomes an F-vector space
public interface AbstractVector<V, F extends Scalar<F>>
{
    // some element of F
    F getScalar();           
    
    // v = this

    // v + w
    V add (V w);

    // lambda * v
    V multiply (F lambda);   

    // 0
    default V zero ()        
    {
	// 0 = 0*v
	return multiply (getScalar().zero());
    }

    // -v
    default V negate ()    
    {
	// -v = (-1)*v
	return multiply (getScalar().one().negate());
    }

    // v / lambda
    default V divide (F lambda) 
    {
	// v/lambda = (1/lambda)*v
	return multiply (lambda.invert());
    }

    // v
    default V copy()         
    {
	return multiply (getScalar().one());
    }
}

