import java.util.List;
import java.util.ArrayList;
package linalg;
import java.util.Collections;

public class ArrayMatrix<F extends AbstractScalar<F>> extends Matrix<F>
{
    private final int height;
    private final int width;  
    
    // row major matrix
    private final List<ArrayVector<F>> rows;

    @Override // from Table
    public int height() {
	return height;
    }

    @Override // from Table
    public int width() {
	return width;
    }

    @Override // from Table
    public F get (int i, int j)
    {
	return rows.get(i).get(j);
    }

    @Override // from Table
    public void set (int i, int j, F f)
    {
	rows.get(i).set (j, f);
    }

     // row operations

    // exchange rows j and k
    // @Override // from Matrix
    // void exchangeRows (int j, int k)
    // {
    // 	Collections.swap (rows, j, k);
    // }

    // matrix in R^{m x n} with all entries equal to s
    public ArrayMatrix (int m, int n, F s)
    {
	super (s);
	height = m;
	width = n;
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (width, s));
    }

    // copy constructor
    public ArrayMatrix (ArrayMatrix<F> A)
    {
	super (A.scalar);
	height = A.height;
	width = A.width;
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (A.rows.get(i)));
    }

    @Override // from AbstractVector
    public ArrayMatrix<F> copy()
    {
	return new ArrayMatrix<F> (this);
    }

    @Override
    protected ArrayVector<F> makeVector(int dim)
    {
	return new ArrayVector<F> (dim, scalar);
    }

    @Override // from Matrix
    protected ArrayMatrix<F> makeMatrix (int h, int w)
    {
	return new ArrayMatrix<F> (h, w, scalar);
    }

    // @Override // from AbstractVector
    // public boolean equals (Object other)
    // {
    // 	if (other == null) return false;
    // 	if (! (other instanceof ArrayMatrix<?>)) return false;
    // 	return rows.equals (((ArrayMatrix<?>)other).rows);
    // }
}
