package linalg;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayMatrix<F extends Scalar<F>> extends Matrix<F>
{
    private final F scalar;
    private final int height;
    private final int width;
    private final int size;
    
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

    @Override // from List
    public int size() {
	return size;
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

     // row operations

    // exchange rows j and k
    // @Override // from Matrix
    // void exchangeRows (int j, int k)
    // {
    // 	Collections.swap (rows, j, k);
    // }

    @Override // from Vector
    public F getScalar ()
    {
	return scalar;
    }

    // matrix in R^{m x n} with all entries equal to s
    public ArrayMatrix (F f, int h, int w)
    {
	super (h, w);
	scalar = f;
	height = h;
	width = w;
	size = h*w;
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (scalar, width));
    }

    // matrix from double coordinates
    public ArrayMatrix (F f, int h, int w, double... coordinates)
    {
	super (h, w);
	scalar = f;
	height = h;
	width = w;
	size = h*w;
	if (h*w != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + h*w +
		 " required, " + coordinates.length +
		 " provided.");
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (scalar, width));
	
	forEach ((i,j) -> set (i, j, scalar.valueOf (coordinates[i*width+j])));
    }

    @Override // from Object
    public String toString ()
    {
	ArrayMatrix<F> A = this;
        Collector<String> string = new Collector<String> ("", (c,n) -> c+n+"\n"); 
	forEachRow (i -> string.accumulate (rows.get(i).toString()) );
	return string.finish();
    }

    
    @Override // from Matrix
    public ArrayVector<F> makeCoordinateVector (int s)
    {
	return new ArrayVector<F> (scalar, s);
    }

    @Override // from Matrix
    public ArrayMatrix<F> makeMatrix (int h, int w)
    {
	return new ArrayMatrix<F> (scalar, h, w);
    }
}
