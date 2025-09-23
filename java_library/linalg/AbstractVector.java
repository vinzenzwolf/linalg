package linalg;

// By extending AbstractVector<V,F>, V becomes an F-vector space;
// only the immutable functionality will be public; why do we even
// need the mutable functionality? We thought we need it for the row
// operations, but these can / should be delegated to the Table. Only
// the table knows how to implement them efficiently
abstract class
    AbstractVector <V extends AbstractVector<V,F>, F extends Scalar<F>>
{
    // some value of F
    final F scalar;
    
    // v == this

    // these three methods must be implemented

    // v = v + w (returns updated v)
    abstract V add (V w);

    // v = lambda * v (returns updated v)
    abstract V multiply (F lambda);

    // return a copy of v
    abstract V copy();

    // all other methods can be built from those (subclasses 
    // can override them if they have better implementations)

    // v = -v (returns updated v)
    V negate () {
	// v == (-1)v
	return multiply (scalar.one().negative());
    }

    // v = 0 (returns updated v)
    V setZero () {
	// 0 == 0*v
	return multiply (scalar.zero()); 
    }

    // the corresponding immutable methods
    
    // returns v + w
    public V plus (V w) {
	return copy().add(w);
    }

    // returns lambda * v
    public V times (F lambda) {
	return copy().multiply(lambda);
    }

    // returns lambda * v (with double)
    public V times (double lambda) {
	return copy().multiply(scalar.valueOf(lambda));
    }

    // returns -v
    public V negative () {
	return copy().negate();
    }

    // returns 0
    public V zero () {
	return copy().setZero();
    }

    // convenience methods

    // v = v + lambda * w (returns updated v)
    V add (F lambda, V w) {
	return add (w.times(lambda));
    }
 
    // v = v - w (returns updated w)
    V subtract (V w) {
	// v-w == v+(-w)
	return add (w.negative());
    }

    //  v = v - lambda * w (returns updated v)
    V subtract (F lambda, V w) {
	return subtract (w.times(lambda));
    }
   
    // returns v - w
    public V minus (V w) {
	// v-w == v+(-w)
	return plus (w.negative());
    }

    // v =  v / lambda (returns updated v)
    V divide (F lambda) {
	// v/lambda == (1/lambda)*v
	return multiply (lambda.inverse());
    }

    // returns v / lambda
    public V dividedBy (F lambda) {
	// v/lambda = (1/lambda)*v
	return times (lambda.inverse());
    }

    // returns v / lambda
    public V dividedBy (double lambda) {
	// v/lambda = (1/lambda)*v
	return dividedBy (scalar.valueOf(lambda));
    }

    AbstractVector (F scalar) {
	this.scalar = scalar;
    }
}

