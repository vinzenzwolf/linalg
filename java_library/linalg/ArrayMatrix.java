package linalg;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayMatrix<F extends Scalar<F>> extends Matrix<F>
{   
    // row major matrix
    private final List<ArrayVector<F>> rows;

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

    @Override // from List
    public F get (int i)
    {
	return rows.get(i/width).get(i%width);
    }

    @Override // from List
    public void set (int i, F f)
    {
	rows.get(i/width).set(i%width, f);
    }

    // zero matrix in R^{m x n}
    public ArrayMatrix (F scalar, int _height, int _width)
    {
	super (scalar, _height, _width);
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (ZERO, width));
    }

    // matrix from double coordinates
    public ArrayMatrix (F scalar, int _height, int _width, double... values)
    {
	super (scalar, _height, _width);
	Arguments.assertNonnegative (height);
	Arguments.assertNonnegative (width);
	Arguments.assertEqual (height*width, values.length);
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (ZERO, width));
	
	forEach ((i,j) -> set (i, j, scalar.valueOf (values[i*width+j])));
    }
    
    @Override // from Matrix
    public ArrayVector<F> makeVector (int _size)
    {
	return new ArrayVector<F> (ZERO, _size);
    }

    @Override // from Matrix
    public ArrayMatrix<F> makeMatrix (int _height, int _width)
    {
	return new ArrayMatrix<F> (ZERO, _height, _width);
    }
}
