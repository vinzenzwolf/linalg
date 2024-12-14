package linalg;

public abstract class MutableVector<F extends Field<F>>
    implements MutableVectorSpace<MutableVector<F>,F>
{
    // dimension
    protected final int size;
    public int size() {return size; }
    
    // get entry at index i=0..size-1
    abstract public F get (int i);

    // set entry at index i to f
    abstract public void set (int i, F f);

    // v =  v + w (vector addition)
    @Override // from MutableVectorSpace
    public void add (MutableVector<F> w)
    {
	MutableVector<F> v = this;
	Dimensions.assertMatch (v.size, w.size);
	for (int i=0; i<size; ++i)
	    v.set (i, v.get(i).plus (w.get(i)));
    }

    // v = lambda * v (scalar multiplication)
    @Override // from MutableVectorSpace
    public void multiply (F lambda)
    {
	MutableVector<F> v = this;
	for (int i=0; i<size; ++i)
	    v.set (i, v.get(i).times (lambda));	     
    }

    // v == w
    @Override // from MutableVectorSpace
    public boolean isEqualTo (MutableVector<F> w)
    {
	MutableVector<F> v = this;
	if (!Dimensions.match (v.size, w.size)) return false;
	for (int i=0; i<size; ++i)
	    if (!v.get(i).isEqualTo (w.get(i))) return false;
	return true;
    }

    // new mutable m vector
    MutableVector (int s)
    {
	Dimensions.assertNonNegative (s);
	size = s;
    }
}
