package linalg;
import java.util.List;
import java.util.ArrayList;

public class ArrayVector<F extends Field<F>>
    extends Vector<F>
{
    private final int size; 
    private final List<F> entries;

    @Override // from Sequence
    public int size() {
	return size;
    }

    @Override // from Sequence
    public F get (int i)
    {
	return entries.get(i);
    }

    @Override // from Sequence
    public void set (int i, F f)
    {
       entries.set (i, f);
    }

    @Override // from Vector
    public ArrayVector<F> makeVector (int size)
    {
	return new ArrayVector<F> (size, scalar);
    }

    // vector in R^m with all entries equal to s
    public ArrayVector (int _size, F _scalar)
    {
	super (_scalar);
	size = _size;
	entries = new ArrayList<F> (_size);
	for (int i=0; i<size; ++i)
	    entries.add (_scalar);
    }
}
