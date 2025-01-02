package linalg;

import java.util.List;
import java.util.ArrayList;

// Coordinate vector in F^m
public class
    Vector<F extends Scalar<F>> extends AbstractVector<Vector<F>, F>
{
    final int size;
    private final List<F> entries;

    // number of entries
    public int size () {
	assert size == entries.size();
	return size;
    }
    
    // get entry at index i=0..size-1
    public F get (int i) {
	return entries.get(i);
    }
	
    // set entry at index i to f
    void set (int i, F f) {
	entries.set(i, f);
    }

    // v == this
    
    // v = v + w  (returns updated v)
    @Override // from AbstractVector 
    Vector<F> add (Vector<F> w) {
	assert size == w.size;
	for (int i=0; i<size; ++i) 
	    set(i, get(i).plus(w.get(i)));
	return this;
    }

    // v = lambda * v  (returns updated v)
    @Override // from AbstractVector
    Vector<F> multiply (F lambda) {
	for (int i=0; i<size; ++i)
	    set(i, get(i).times(lambda));
	return this;
    }

    // return a copy of v
    @Override // from AbstractVector
    Vector<F> copy() {
	return new Vector<F> (this);
    }
    
    // v * w 
    public F scalarProduct (Vector<F> w) {
	assert size == w.size;
	F vw = scalar.zero();
	for (int i=0; i<size; ++i)
	    vw = vw.plus(get(i).times (w.get(i)));
	return vw;	      
    }

    // v == w?
    @Override // from Object
    public boolean equals (Object other) {
	if (!(other instanceof Vector<?>)) return false;
	Vector<?> w = (Vector<?>)other;
	return entries.equals (w.entries);
    }

    // hashCode
    @Override // from Object
    public int hashCode () {
	return entries.hashCode();
    }

    @Override // from Object
    public String toString () {
	String s = "| ";
	for (int i=0; i<size; ++i) 
	    s = s + get(i).toString() + " ";
	return s + "|";
    }

    // constructor for vector with all entries equal to scalar
    public Vector (F scalar, int size) {
	super (scalar);
	this.size = size;
	entries = new ArrayList<F> (size);
	for (int i=0; i<size; ++i)
	    entries.add (scalar);
    }

    // copy constructor
    public Vector (Vector<F> w) {
	super (w.scalar);
	this.size = w.size;
	entries = new ArrayList<F> (size);
	for (int i=0; i<size; ++i)
	    entries.add (w.get(i));
    }

    // constructor for vector from double coordinates
    public Vector (F scalar, int size, double... values)
    {
	super (scalar);
	Arguments.assertEqual (size, values.length);
	this.size = size;
	entries = new ArrayList<F> (size);
	for (int i=0; i<size; ++i)
	    entries.add (scalar.valueOf (values[i]));
    }
}
