package linalg;

// Coordinate vector in F^m
public abstract class Vector<F extends Field<F>> extends MutableVector<F>
    implements VectorSpace<MutableVector<F>,F>
{
    // vector factory
    protected abstract Vector<F> makeVector ();

    // v + w
    @Override // from VectorSpace
    public Vector<F> plus (MutableVector<F> w) 
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	Vector<F> sum = makeVector ();
	for (int i=0; i<size; ++i)
	    sum.set (i, v.get(i).plus (w.get(i)));
	return sum;
    }
	    
   
    // lambda * v
    @Override // from VectorSpace
    public Vector<F> times (F lambda)
    {
	Vector<F> v = this;
	Vector<F> scalarMultiple = makeVector ();
	for (int i=0; i<size; ++i)
	    scalarMultiple.set (i, v.get(i).times (lambda));
	return this;
    }
    
    // v*w
    public F scalarProduct (Vector<F> w)
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	F product = getScalar().zero();
	for (int i=0; i<size; ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }

    @Override // from Object
    public String toString ()
    {
	Vector<F> v = this;
	String s = "| ";
	for (int i=0; i<size; ++i)
	    s = s + v.get(i).toString() + " ";
	return s + "|";
    }

    public Vector (int m)
    {
	super (m); // MutableVector
    }
}
