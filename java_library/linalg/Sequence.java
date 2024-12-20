package linalg;

public abstract class Sequence<F extends Scalar<F>>
    implements List<F>, Movable<Sequence<F>>, Scalable<F>
{
    // v = this
    
    final int size;
    
    @Override // from List
    public int size() {return size;}
    
    // v = v + w 
    @Override // from Movable
    public void add (Sequence<F> w) {
	Sequence<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	for (int i=0; i<size; ++i)
	    v.set(i, v.get(i).plus (w.get(i)));
    }

    // v = v * lambda
    @Override // from Scalable
    public void multiply (F lambda) {
	Sequence<F> v = this;
	for (int i=0; i<size; ++i)
	    v.set(i, v.get(i).times (lambda));
    }

    // v == w
    public boolean isEqualTo (Sequence<F> w)
    {
	Sequence<F> v = this;
	if (!Dimensions.match (v.size, w.size)) return false;
	for (int i=0; i<size; ++i)
	    if (!v.get(i).isEqualTo (w.get(i))) return false;
	return true;
    }

    // v * w
    public F scalarProduct (Sequence<F> w)
    {
	Sequence<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	F product = getScalar().zero();
	for (int i=0; i<size; ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }

    Sequence (int s)
    {
	size = s;
    }
}
