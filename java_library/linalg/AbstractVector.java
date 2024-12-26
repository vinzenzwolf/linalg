package linalg;

// By implementing AbstractVector<V,F>, V becomes an F-vector space
public interface AbstractVector
    <V extends AbstractVector<V,F>,
	       F extends Scalar<F>>
{
    // some element of F
    F getScalar();           
    
    // v = this

    // v + w
    V plus (V w);

    // lambda * v
    V times (F lambda);

    // lambda * v
    default V times (double lambda)
    {
	return times (getScalar().valueOf(lambda));
    }

    // v - w
    default V minus (V w)
    {
	// v-w = v+(-w)
	return plus (w.negative());
    }

    // v / lambda
    default V over (F lambda)
    {
	// v/lambda = (1/lambda)*v
	return times (lambda.inverse());
    }

     // v / lambda
    default V over (double lambda)
    {
	return over (getScalar().valueOf(lambda));
    }

    // 0
    default V zero ()        
    {
	// 0 = 0*v
	return times (getScalar().zero());
    }

    // -v
    default V negative ()    
    {
	// -v = (-1)*v
	return times (getScalar().one().negative());
    }

    // v
    default V copy()         
    {
	return times (getScalar().one());
    }
}

