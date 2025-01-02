package linalg;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

// Matrix in F^{m x n}
public class
    Matrix<F extends Scalar<F>> extends AbstractVector<Matrix<F>, F>
    implements MatrixUtil<F>
{
    final int height;  
    final int width;  
    private final List<Vector<F>> rows;
   
    // number of rows
    public int height() {
	assert height == rows.size();
	return height;
    }

    // number of columns
    public int width() {
	assert (height == 0 || width == rows.get(0).size());
	return width;
    }

    // get entry at indices i=0..height-1, j=0..width-1
    public F get (int i, int j) {
	return rows.get(i).get(j);
    }

    // set entry at indices i,j
    void set (int i, int j, F f) {
	rows.get(i).set(j, f);
    }

    // A == this
    
    // A = A + B  (returns updated A)
    @Override // from AbstractVector 
    Matrix<F> add (Matrix<F> B) {
	assert height == B.height && width == B.width;
	forEach ((i,j) -> set(i, j, get(i,j).plus(B.get(i,j))));
	return this;
    }

    // A = lambda * A  (returns updated A)
    @Override // from AbstractVector
    Matrix<F> multiply (F lambda) {
	forEach ((i,j) -> set(i, j, get(i,j).times(lambda)));
	return this;
    }

    // returns a copy of v
    @Override // from AbstractVector
    Matrix<F> copy() {
	return new Matrix<F> (this);
    }

    // returns a reference to row i
    MatrixRow<F> row (int i) {
	return new MatrixRow<F> (this, i);
    }

    // returns a reference to column j
    MatrixColumn<F> column (int j) {
	return new MatrixColumn<F> (this, j);
    }

    // returns Ax
    public Vector<F> times (Vector<F> x) {
	Arguments.assertEqual (width, x.size());
    	Vector<F> b = new Vector<F> (scalar, height);
	forEachRow (i -> b.set (i, row(i).scalarProduct (x)));
    	return b;
    }


    // A == B?
    @Override // from Object
    public boolean equals (Object other) {
	if (!(other instanceof Matrix<?>)) return false;
	Matrix<?> B = (Matrix<?>)other;
	return rows.equals (B.rows);
    }

    // hashCode
    @Override // from Object
    public int hashCode () {
	return rows.hashCode();
    }

    // @Override // from LinearTransformation
    // public Vector<F> transform (Vector<F> x) {
    // 	Matrix<F> A = this;
    // 	return A.times (x);
    // }

    // AB
    public Matrix<F> times (Matrix<F> B) {
    	Matrix<F> A = this;
    	Arguments.assertEqual (A.width, B.height);
    	Matrix<F> C = new Matrix<F> (scalar, height, width);
    	C.forEach ((i,j) -> C.set (i, j, A.row(i).scalarProduct (B.column(j))));
    	return C;
    }

    // @Override // from LinearTransformation
    // public Matrix<F> compose (Matrix<F> B) {
    // 	Matrix<F> A = this;
    // 	return A.times (B);
    // }

    // I
    public Matrix<F> identity () {
    	Matrix<F> I = new Matrix<F> (scalar.zero(), height, width);
    	forEachRow (i -> I.set (i, i, scalar.one()));
    	return I;
    }  

    public boolean isSquare () {
    	return height == width;
    }

    public boolean isUpperTriangular () {
    	Arguments.assertPrecondition (isSquare());
    	return trueForEach ((i,j) -> IF (i>j).THEN (get(i,j).isZero()));	      
    }

    public boolean isLowerTriangular () {
    	Arguments.assertPrecondition (isSquare());
    	return trueForEach ((i,j) -> IF (i<j).THEN (get(i,j).isZero()));
    }

    public boolean isDiagonal () {
    	Arguments.assertPrecondition (isSquare());
    	return trueForEach ((i,j) -> IF (i!=j).THEN (get(i,j).isZero()));
    }
    
    // A^T
    public Matrix<F> transpose () {
    	Matrix<F> AT = new Matrix<F> (scalar, width, height);
    	AT.forEach ((i,j) -> AT.set (i, j, get (j, i)));
    	return AT;
    }

    // A^{-1} (null if A is not invertible)
    public Matrix<F> inverse() {
    	Matrix<F> A = this;
    	GaussElimination<F> g = new GaussElimination<F> (A, identity());
    	if (g.success) 
    	    return g.solution(); // AX = I
    	return null;
    }

    void exchangeRows (int i, int j) {
	Collections.swap (rows, i, j);
    }
    
    // LU decomposition (null if A has no LU decomposition)
    public LUDecomposition<F> LU() {
    	GaussElimination<F> g = new GaussElimination<F> (this);
    	if (g.success && !g.rowsExchanged) 
    	    return new LUDecomposition<F> (this, g.L, g.U);
    	return null;
    }
    
    @Override // from Object
    public String toString () {
	String s = "";
	for (int i=0; i<height; ++i) {
	    if (i>0) s = s + "\n";
	    s = s + row(i).toString();
	}
	return s;
    }
   

    // constructor for matrix with all entries equal to scalar
    public Matrix (F scalar, int height, int width) {
	super (scalar);
	this.height = height;
	this.width = width;
	rows = new ArrayList<Vector<F>> (height);
	for (int i=0; i<height; ++i)
	    rows.add (new Vector<F> (scalar, width));
    }

    // copy constructor
    public Matrix (Matrix<F> B) {
	this (B.scalar, B.height, B.width);
	forEach ((i,j) -> set(i, j, B.get(i,j)));
    }

    // constructor for matrix from double coordinates
    public Matrix (F scalar, int height, int width, double... values)
    {
    	this (scalar, height, width);
    	Arguments.assertEqual (height*width, values.length); 
    	forEach ((i,j) -> set(i, j, scalar.valueOf(values[i*width+j])));
    }
  
}
