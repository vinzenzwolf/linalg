package linalg;

// By implementing AbstractVector<V,F>, V becomes an F-vector space
public interface AbstractVector<V, F extends Scalar<F>>
{
    // some element of F
    F getScalar();           
    
    // v = this

    // v + w
    V plus (V w);

    // lambda * v
    V times (F lambda);   

    // 0
    default V zero ()        
    {
	// 0 = 0*v
	return this.times (getScalar().zero());
    }

    // -v
    default V negative ()    
    {
	// -v = (-1)*v
	return this.times (getScalar().one().negative());
    }

    // v / lambda
    default V over (F lambda) 
    {
	// v/lambda = (1/lambda)*v
	return this.times (lambda.inverse());
    }

    // v
    default V copy()         
    {
	return this.times (getScalar().one());
    }
}

