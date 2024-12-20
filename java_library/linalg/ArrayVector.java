package linalg;
import java.util.List;
import java.util.ArrayList;

public class ArrayVector<F extends Scalar<F>>
    extends CoordinateVector<F>
{
    private final F scalar;
    private final int size; 
    private final List<F> entries;

    @Override // from List
    public int size() {
	return size;
    }

    @Override // from List
    public F get (int i)
    {
	return entries.get(i);
    }

    @Override // from List
    public void set (int i, F f)
    {
       entries.set (i, f);
    }

    @Override // from CoordinateVector
    public ArrayVector<F> makeCoordinateVector (int s)
    {
	return new ArrayVector<F> (scalar, s);
    }

    @Override // from Scalable
    public F getScalar ()
    {
	return scalar;
    }

    @Override // from Object
    public String toString ()
    {
	ArrayVector<F> v = this;
	String s = "| ";
	for (int i=0; i<size(); ++i)
	    s = s + v.get(i).toString() + " ";
	return s + "|";
    }


    // vector in R^m with all entries equal to s
    public ArrayVector (F f, int s)
    {
	super (s);
	scalar = f;
	size = s;
	entries = new ArrayList<F> (size);
	for (int i=0; i<size; ++i)
	    entries.add (scalar);
    }

      // vector from double coordinates
    public ArrayVector (F f, int s, double... coordinates)
    {
	super (s);
	scalar = f;
	size = s;
	entries = new ArrayList<F> (size);
	if (s != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + s +
		 " required, " + coordinates.length +
		 " provided.");
	for (int i=0; i<size; ++i)
	    entries.add (scalar.valueOf (coordinates[i]));
    }
}
