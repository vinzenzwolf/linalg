package linalg;

// Coordinate vector in F^m
public abstract class Vector<F extends Scalar<F>>
    extends Sequence<F>
    implements AbstractVector<Vector<F>,F>
{
    @Override // from AbstractVector
    public F getScalar () {return ZERO;}
    
    public int size() {return size;}
    
    // v + w (vector addition)
    @Override // from AbstractVector
    public Vector<F> plus (Vector<F> w) 
    {
	Vector<F> v = this;
	Arguments.assertEqual (v.size, w.size);
	Vector<F> vplusw = makeVector (size);
	forEach (i -> vplusw.set (i, v.get(i).plus (w.get(i))));
	return vplusw;
    }
	    
    // lambda * v (scalar multiplication)
    @Override // from AbstractVector
    public Vector<F> times (F lambda)
    {
	Vector<F> v = this;
	Vector<F> lambdav = makeVector (size);
	forEach (i -> lambdav.set (i, v.get(i).times (lambda)));
	return lambdav;
    }

    private Combiner<String> append; // total = total + next + " "

    @Override // from Object
    public String toString () {
	Vector<F> v = this;
	return collectForEach (i -> v.get(i).toString(), "| ", append) + "|";
    }

    // vector factory
    abstract Vector<F> makeVector (int _size);

    // constructor
    Vector (F scalar, int _size)
    {
	super (scalar, _size);
	append = (t,n) -> t + n + " ";
    }
}
