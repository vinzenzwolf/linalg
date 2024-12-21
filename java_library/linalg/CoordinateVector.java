package linalg;

// Coordinate vector in F^m
public abstract class CoordinateVector<F extends Scalar<F>>
    extends Sequence<F> implements Vector<CoordinateVector<F>,F>
{   
    // v + w (vector addition)
    @Override // from Vector
    public CoordinateVector<F> add (CoordinateVector<F> w) 
    {
	CoordinateVector<F> v = this;
	Assert.equal (v.size, w.size);
	CoordinateVector<F> sum = makeCoordinateVector (size);
	forEach (i -> sum.set (i, v.get(i).add (w.get(i))));
	return sum;
    }

    // v - w (vector subtraction)
    public CoordinateVector<F> subtract (CoordinateVector<F> w)
    {
	CoordinateVector<F> v = this;
	return v.add (w.negate());
    }
	    
    // lambda * v (scalar multiplication)
    @Override // from Vector
    public CoordinateVector<F> multiply (F lambda)
    {
	CoordinateVector<F> v = this;
	CoordinateVector<F> scalarMultiple = makeCoordinateVector (size);
	forEach (i -> scalarMultiple.set (i, v.get(i).multiply (lambda)));
	return scalarMultiple;
    }

    // v / lambda (scalar division)
    public CoordinateVector<F> over (F lambda)
    {
	CoordinateVector<F> v = this;
	return v.multiply (lambda.invert());
    }
    
    // vector factory
    abstract CoordinateVector<F> makeCoordinateVector (int s);

    // constructor
    CoordinateVector (int m)
    {
	super (m);
    }
}
