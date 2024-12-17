package linalg;

// Coordinate vector in F^m
public interface Vector<F extends Field<F>> 
    extends VectorSpace<Vector<F>,F>, Sequence<F>
{
    // v = v + w 
    @Override // from VectorSpace
    default void add (Vector<F> w)
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	for (int i=0; i<size(); ++i)
	    v.set (i, v.get(i).plus (w.get(i)));
    }

    // v = lambda * v 
    @Override // from VectorSpace
    default void multiply (F lambda)
    {
	Vector<F> v = this;
	for (int i=0; i<size(); ++i)
	    v.set (i, v.get(i).times (lambda));	     
    }

    // v + w
    @Override // from VectorSpace
    default Vector<F> plus (Vector<F> w) 
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	Vector<F> sum = makeVector ();
	for (int i=0; i<size(); ++i)
	    sum.set (i, v.get(i).plus (w.get(i)));
	return sum;
    }

    default Vector<F> minus (Vector<F> w)
    {
	Vector<F> v = this;
	return v.plus (w.negative());
    }
	    
    // lambda * v
    @Override // from VectorSpace
    default Vector<F> times (F lambda)
    {
	Vector<F> v = this;
	Vector<F> scalarMultiple = makeVector ();
	for (int i=0; i<size(); ++i)
	    scalarMultiple.set (i, v.get(i).times (lambda));
	return scalarMultiple;
    }

    default Vector<F> over (F lambda)
    {
	Vector<F> v = this;
	return v.times (lambda.inverse());
    }

    // v == w
    @Override // from VectorSpace
    default boolean isEqualTo (Vector<F> w)
    {
	Vector<F> v = this;
	if (!Dimensions.match (v.size(), w.size())) return false;
	for (int i=0; i<size(); ++i)
	    if (!v.get(i).isEqualTo (w.get(i))) return false;
	return true;
    }

     // v * w
    default F scalarProduct (Vector<F> w)
    {
	Vector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	F product = getScalar().zero();
	for (int i=0; i<size(); ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }
    
    // vector factories
    Vector<F> makeVector (int s);

    default Vector<F> makeVector ()
    {
	return  makeVector (size());
    }
}
