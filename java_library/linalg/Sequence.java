package linalg;

abstract class Sequence<F extends Scalar<F>>
    extends Operable<Sequence<F>, F>
{
    // number of entries
    final int size;
    
    // get entry at index i=0..size-1
    abstract public F get (int i);

    // set entry at index i to f
    abstract void set (int i, F f);

    // v=this
    
    // v=v+lambda w
    @Override // from Operable 
    public void add (F lambda, Sequence<F> w) {
	Sequence<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	forEach (i -> v.set(i, v.get(i).plus (w.get(i).times (lambda))));
    }

    // v=v*lambda
    @Override // from Operable 
    public void multiply (F lambda) {
	Sequence<F> v = this;
	forEach (i -> v.set(i, v.get(i).times (lambda)));
    }

    // v<->w
    @Override // from Operable 
    public void exchange (Sequence<F> w) {
	Sequence<F> v = this;
	forEach (i -> {F f = v.get (i); v.set (i, w.get (i)); w.set (i, f);});
    }

    // v==w?
    @Override // from Operable
    public boolean isEqualTo (Sequence<F> w) {
	Sequence<F> v = this;
	return trueForEach (i -> v.get(i).isEqualTo (w.get(i)));
    }

    // v*w 
    public F scalarProduct (Sequence<F> w) {
    	Sequence<F> v = this;
    	Arguments.assertEqual (v.size, w.size);
	Combiner<F> plus = (c,n) -> c.plus (n);
	// starting from 0 (ZERO), sum up (plus) all terms v_i*w_i
	return collectForEach (i -> v.get(i).times (w.get(i)), ZERO, plus);	      
    }

    @Override // from Object
    public String toString () {
	Sequence<F> v = this;
	Combiner<String> append = (c,n) -> c + n + " ";
	// can we do commas, but omit the one after the last term?
	// put combiner and similar helpers in separate classes in order
	// to avoid repetition?
	return collectForEach (i -> v.get(i).toString(), "( ", append) + ")";
    }

    // constructor
    Sequence (F scalar, int _size) {
	super (scalar);
	size = _size;
    }

    // loops and lambdas
    // -----------------
    
    // action on entry i
    interface Consumer {
	void accept (int i);
    }

    // perform action for all entries
    void forEach (Consumer action) {
	for (int i=0; i<size; ++i)
	    action.accept (i);
    }

    // condition on entry i
    interface BooleanFunction {
	boolean apply (int i);
    }

    // check condition for all entries
    boolean trueForEach (BooleanFunction condition) {
	for (int i=0; i<size; ++i)
	    if (!condition.apply (i)) return false;
	return true;
    }

    // value of entry i 
    interface Function<T> {
	T apply (int i);
    }
    
    // combines current total with next value
    interface Combiner<T> {
	T accumulate (T current, T next);
    }

    // collect values from all entries
    <T> T collectForEach (Function<T> values, T initial, Combiner<T> howTo) {
	T current = initial;
	for (int i=0; i<size; ++i)
	    current = howTo.accumulate (current, values.apply(i));
	return current;
    }

    // boolean expressions of the form IF(a).THEN(b) (a implies b)
    class Implication {
	private boolean premise;
	Implication (boolean p) {
	    premise = p;
	}
	boolean THEN (boolean conclusion) {
	    return !premise || conclusion;
	}
    }

    Implication IF (boolean premise) {
	return new Implication (premise);
    }
}
