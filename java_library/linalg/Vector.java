package linalg;

// Coordinate vector in F^m
public abstract class Vector<F extends Field<F>> 
    implements VectorSpace<Vector<F>,F>, Sequence<F>
{
    // v = v + w 
    @Override // from VectorSpace
    public void add (Vector<F> w)
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	for (int i=0; i<size(); ++i)
	    v.set (i, v.get(i).plus (w.get(i)));
    }

    // v = lambda * v 
    @Override // from VectorSpace
    public void multiply (F lambda)
    {
	Vector<F> v = this;
	for (int i=0; i<size(); ++i)
	    v.set (i, v.get(i).times (lambda));	     
    }

    // v + w
    @Override // from VectorSpace
    public Vector<F> plus (Vector<F> w) 
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	Vector<F> sum = makeVector ();
	for (int i=0; i<size(); ++i)
	    sum.set (i, v.get(i).plus (w.get(i)));
	return sum;
    }

    public Vector<F> minus (Vector<F> w)
    {
	Vector<F> v = this;
	return v.plus (w.negative());
    }
	    
    // lambda * v
    @Override // from VectorSpace
    public Vector<F> times (F lambda)
    {
	Vector<F> v = this;
	Vector<F> scalarMultiple = makeVector ();
	for (int i=0; i<size(); ++i)
	    scalarMultiple.set (i, v.get(i).times (lambda));
	return scalarMultiple;
    }

    public Vector<F> over (F lambda)
    {
	Vector<F> v = this;
	return v.times (lambda.inverse());
    }

    // v == w
    @Override // from VectorSpace
    public boolean isEqualTo (Vector<F> w)
    {
	Vector<F> v = this;
	if (!Dimensions.match (v.size(), w.size())) return false;
	for (int i=0; i<size(); ++i)
	    if (!v.get(i).isEqualTo (w.get(i))) return false;
	return true;
    }
    
    // v * w
    public F scalarProduct (Vector<F> w)
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	F product = getScalar().zero();
	for (int i=0; i<size(); ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }

    @Override // from Object
    public String toString ()
    {
	Vector<F> v = this;
	String s = "| ";
	for (int i=0; i<size(); ++i)
	    s = s + v.get(i).toString() + " ";
	return s + "|";
    }

    // vector factory
    protected abstract Vector<F> makeVector ();
}
