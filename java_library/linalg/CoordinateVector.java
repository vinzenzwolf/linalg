package linalg;

// Coordinate vector in F^m
public abstract class CoordinateVector<F extends Scalar<F>>
    extends Sequence<F> implements Vector<CoordinateVector<F>,F>
{   
    // v + w
    @Override // from Vector
    public CoordinateVector<F> plus (CoordinateVector<F> w) 
    {
	CoordinateVector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	CoordinateVector<F> sum = makeCoordinateVector ();
	for (int i=0; i<size; ++i)
	    sum.set (i, v.get(i).plus (w.get(i)));
	return sum;
    }

    public CoordinateVector<F> minus (CoordinateVector<F> w)
    {
	CoordinateVector<F> v = this;
	return v.plus (w.negative());
    }
	    
    // lambda * v
    @Override // from Vector
    public CoordinateVector<F> times (F lambda)
    {
	CoordinateVector<F> v = this;
	CoordinateVector<F> scalarMultiple = makeCoordinateVector ();
	for (int i=0; i<size; ++i)
	    scalarMultiple.set (i, v.get(i).times (lambda));
	return scalarMultiple;
    }

    public CoordinateVector<F> over (F lambda)
    {
	CoordinateVector<F> v = this;
	return v.times (lambda.inverse());
    }

     // v * w
    public F scalarProduct (CoordinateVector<F> w)
    {
	CoordinateVector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	F product = getScalar().zero();
	for (int i=0; i<size; ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }
    
    // vector factories
    abstract protected CoordinateVector<F> makeCoordinateVector (int s);

    protected CoordinateVector<F> makeCoordinateVector ()
    {
	return makeCoordinateVector (size);
    }

    CoordinateVector (int m)
    {
	super (m);
    }
}
