package linalg;

public abstract class Sequence<F extends Scalar<F>>
    implements Operable<Sequence<F>, F>, List<F>
{
    // number of entries
    final int size;
   
    @Override // from List
    public int size() {return size;}

    // v = this
    
    // v = v + lambda w
    @Override // from Operable 
    public void add (F lambda, Sequence<F> w) {
	Sequence<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	forEach (i -> v.set(i, v.get(i).plus (w.get(i).times (lambda))));
    }

    // v = v * lambda
    @Override // from Operable 
    public void multiply (F lambda) {
	Sequence<F> v = this;
	forEach (i -> v.set(i, v.get(i).times (lambda)));
    }

    // v <-> w
    @Override // from Operable 
    public void exchange (Sequence<F> w) {
	Sequence<F> v = this;
	forEach (i -> {F f = v.get (i); v.set (i, w.get (i)); w.set (i, f);});
    }

    // equals
    @Override // from Object
    public boolean equals (Object other) {
	if (!(other instanceof Sequence<?>)) return false;
	Sequence<F> v = this;
	Sequence<?> w = (Sequence<?>)other;
	for (int i=0; i<size; ++i)
	    if (!v.get(i).equals (w.get(i))) return false;
	return true;
    }

    // v * w
    public F scalarProduct (Sequence<F> w) {
	Sequence<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	F product = getScalar().zero();
	for (int i=0; i<size; ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }

    Sequence (int s) {
	size = s;
    }
}
