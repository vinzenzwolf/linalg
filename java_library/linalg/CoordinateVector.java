package linalg;

// Coordinate vector in F^m
public abstract class CoordinateVector<F extends Scalar<F>>
    extends Sequence<F> implements Vector<CoordinateVector<F>,F>
{   
    // v + w (vector addition)
    @Override // from Vector
    public CoordinateVector<F> plus (CoordinateVector<F> w) 
    {
	CoordinateVector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	CoordinateVector<F> sum = makeCoordinateVector (size);
	for (int i=0; i<size; ++i)
	    sum.set (i, v.get(i).plus (w.get(i)));
	return sum;
    }

    // v - w (vector subtraction)
    public CoordinateVector<F> minus (CoordinateVector<F> w)
    {
	CoordinateVector<F> v = this;
	return v.plus (w.negative());
    }
	    
    // lambda * v (scalar multiplication)
    @Override // from Vector
    public CoordinateVector<F> times (F lambda)
    {
	CoordinateVector<F> v = this;
	CoordinateVector<F> scalarMultiple = makeCoordinateVector (size);
	for (int i=0; i<size; ++i)
	    scalarMultiple.set (i, v.get(i).times (lambda));
	return scalarMultiple;
    }

    // v / lambda (scalar division)
    public CoordinateVector<F> over (F lambda)
    {
	CoordinateVector<F> v = this;
	return v.times (lambda.inverse());
    }
    
    // vector factory
    abstract CoordinateVector<F> makeCoordinateVector (int s);

    // constructor
    CoordinateVector (int m)
    {
	super (m);
    }
}
