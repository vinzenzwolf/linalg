package linalg;

public abstract class Sequence<F extends Scalar<F>>
    implements List<F>, Movable<Sequence<F>>, Scalable<F>
{
    // v = this
    
    int size;
    
    @Override // from List
    public int size() {return size;}
    
    // v = v + w 
    @Override // from Movable
    public void add (Sequence<F> w) {
	for (int i=0; i<size; ++i)
	    set(i, get(i).plus (w.get(i)));
    }

    // v = v * lambda
    @Override // from Scalable
    public void multiply (F lambda) {
	for (int i=0; i<size; ++i)
	    set(i, get(i).times (lambda));
    }

    // v == w
    public boolean isEqualTo (Sequence<F> w)
    {
	if (!Dimensions.match (size, w.size)) return false;
	for (int i=0; i<size; ++i)
	    if (!get(i).isEqualTo (w.get(i))) return false;
	return true;
    }

    Sequence (int s)
    {
	size = s;
    }
}
