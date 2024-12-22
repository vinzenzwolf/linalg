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
    public void move (Sequence<F> w) {
	Sequence<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	forEach (i -> v.set(i, v.get(i).add (w.get(i))));
    }

    // v = v * lambda
    @Override // from Scalable
    public void scale (F lambda) {
	Sequence<F> v = this;
	forEach (i -> v.set(i, v.get(i).multiply (lambda)));
    }

    // equals
    @Override // from Object
    public boolean equals (Object other)
    {
	if (!(other instanceof Sequence<?>)) return false;
	Sequence<F> v = this;
	Sequence<?> w = (Sequence<?>)other;
	for (int i=0; i<size; ++i)
	    if (!v.get(i).equals (w.get(i))) return false;
	return true;
    }

    // v * w
    public F scalarProduct (Sequence<F> w)
    {
	Sequence<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	F product = getScalar().zero();
	for (int i=0; i<size; ++i) 
	    product = product.add (v.get(i).multiply (w.get(i)));
	return product;
    }

    // exchange v and w
    public void exchange (Sequence<F> w)
    {
	Sequence<F> v = this;
	forEach (i -> {F f = v.get (i); v.set (i, w.get (i)); w.set (i, f);});
    }

    Sequence (int s)
    {
	size = s;
    }
}
