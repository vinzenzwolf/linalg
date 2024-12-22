package linalg;

// Coordinate vector in F^m
public abstract class Vector<F extends Scalar<F>>
    extends Sequence<F> implements AbstractVector<Vector<F>,F>
{   
    // v + w (vector addition)
    @Override // from AbstractVector
    public Vector<F> add (Vector<F> w) 
    {
	Vector<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	Vector<F> sum = makeVector (size);
	forEach (i -> sum.set (i, v.get(i).add (w.get(i))));
	return sum;
    }

    // v - w (vector subtraction)
    public Vector<F> subtract (Vector<F> w)
    {
	Vector<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	return v.add (w.negate());
    }
	    
    // lambda * v (scalar multiplication)
    @Override // from AbstractVector
    public Vector<F> multiply (F lambda)
    {
	Vector<F> v = this;
	Vector<F> scalarMultiple = makeVector (size);
	forEach (i -> scalarMultiple.set (i, v.get(i).multiply (lambda)));
	return scalarMultiple;
    }

    // v / lambda (scalar division)
    public Vector<F> over (F lambda)
    {
	Vector<F> v = this;
	return v.multiply (lambda.invert());
    }
    
    // vector factory
    abstract Vector<F> makeVector (int s);

    // constructor
    Vector (int m)
    {
	super (m);
    }
}
