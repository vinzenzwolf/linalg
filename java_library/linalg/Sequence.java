package linalg;

public abstract class Sequence<F extends Scalar<F>>
    implements Operable<Sequence<F>, F>, List<F>
{
    // number of entries
    final int size;

    @Override // from List
    public int size() {return size;}

    // get entry at index i=0..size-1
    abstract public F get (int i);

    // set entry at index i to f
    abstract void set (int i, F f);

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

    // v == w?
    @Override // from Object
    public boolean isEqualTo (Sequence<F> w) {
	Sequence<F> v = this;
	return checkEach (i -> v.get(i).isEqualTo (w.get(i)));
    }

    // v * w
    // public F scalarProduct (Sequence<F> w) {
    // 	Sequence<F> v = this;
    // 	Arguments.assertEqual (v.size, w.size);
    // 	F product = getScalar().zero();
    // 	for (int i=0; i<size; ++i) 
    // 	    product = product.plus (v.get(i).times (w.get(i)));
    // 	return product;
    // }

    // v * w
    public F scalarProduct (Sequence<F> w) {
    	Sequence<F> v = this;
    	Arguments.assertEqual (v.size, w.size);
	Collector<F> vw = new Collector<F>
	    (getScalar().zero(), ( (sum, next) -> sum.plus (next)));
    	forEach (i -> vw.accumulate (v.get(i).times (w.get(i))));
    	return vw.finish();
    }

    Sequence (int s) {
	size = s;
    }  
}
