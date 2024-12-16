package linalg;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayMatrix<F extends Field<F>> implements Matrix<F>
{
    private final F scalar;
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

    @Override // from VectorSpace
    public F getScalar ()
    {
	return scalar;
    }

    // matrix in R^{m x n} with all entries equal to s
    public ArrayMatrix (F f, int h, int w)
    {
	scalar = f;
	height = h;
	width = w;
	rows = new ArrayList<ArrayVector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new ArrayVector<F> (scalar, width));
    }

    @Override // from Object
    public String toString ()
    {
	ArrayMatrix<F> A = this;
        Collector<String> string = new Collector<String> ("", (c,n) -> c+n+"\n"); 
	forEachRow (i -> string.accumulate (A.getRow (i).toString()) );
	return string.finish();
    }


    @Override
    public ArrayVector<F> makeVector (int s)
    {
	return new ArrayVector<F> (scalar, s);
    }

    @Override // from Matrix
    public ArrayMatrix<F> makeMatrix (int h, int w)
    {
	return new ArrayMatrix<F> (scalar, h, w);
    }
}
