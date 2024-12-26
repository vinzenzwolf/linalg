package linalg;
import java.util.List;
import java.util.ArrayList;

public class ArrayVector<F extends Scalar<F>>
    extends Vector<F>
{   
    private final List<F> entries;

    @Override // from List
    public F get (int i)
    {
	return entries.get(i);
    }

    @Override // from List
    void set (int i, F f)
    {
       entries.set (i, f);
    }

    @Override // from Vector
    ArrayVector<F> makeVector (int _size)
    {
	return new ArrayVector<F> (ZERO, _size);
    }

    // zero vector in R^m 
    public ArrayVector (F scalar, int _size)
    {
	super (scalar, _size);
	entries = new ArrayList<F> (size);
	for (int i=0; i<size; ++i)
	    entries.add (ZERO);
    }

    // vector from double coordinates
    public ArrayVector (F scalar, int _size, double... values)
    {
	super (scalar, _size);
	Arguments.assertNonnegative (size);
	entries = new ArrayList<F> (size);
	Arguments.assertEqual (size, values.length);
	for (int i=0; i<size; ++i)
	    entries.add (scalar.valueOf (values[i]));
    }
}
