package linalg;

// Matrix in F^{m x n}
public abstract class Matrix<F extends Field<F>> extends MutableMatrix<F>
    implements VectorSpace<MutableMatrix<F>,F>						      
{
    // matrix factory
    abstract protected Matrix<F> makeMatrix (int h, int w);

    // vector factory
    abstract protected Vector<F> makeVector (int s);
    
    protected Matrix<F> makeMatrix ()
    {
	return makeMatrix (height, width);
    }

    protected Vector<F> makeRowVector ()
    {
	return makeVector (width);
    }

    protected Vector<F> makeColumnVector ()
    {
	return makeVector (height);
    }

    // A + B
    @Override // from VectorSpace
    public Matrix<F> plus (MutableMatrix<F> B)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.height, A.width, B.height, B.width);
	Matrix<F> sum = makeMatrix ();
	forEach ((i,j) -> sum.set (i, j, A.get(i,j).plus (B.get(i,j))));
	return sum;
    }
    
    // lambda * A
    @Override // from VectorSpace
    public Matrix<F> times (F lambda)
    {
	Matrix<F> A = this;
	Matrix<F> scalarMultiple = makeMatrix ();
	forEach ( (i,j) -> scalarMultiple.set (i, j, A.get(i,j).times (lambda)));
	return scalarMultiple;	
    }

    // return a copy of row i
    public Vector<F> getRow (int i)
    {
	Matrix<F> A = this;
	Vector<F> row = makeRowVector ();
	forEachColumn (j -> row.set (j, A.get (i, j)));
	return row;
    }

    // return a copy of column j
    public Vector<F> getColumn (int j)
    {
	Matrix<F> A = this;
	Vector<F> column = makeColumnVector ();
	forEachRow (i -> column.set (i, A.get (i, j)));
	return column;
    }
    
    // return row i
    public MatrixRow<F> row (int i)
    {
    	return new MatrixRow<F> (this, i);  
    }

    // return column j
    public MatrixColumn<F> column (int j)
    {
    	return new MatrixColumn<F> (this, j); 
    }
    
    // return b = Ax
    public Vector<F> times (MutableVector<F> x)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.width, x.size);
    	Vector<F> b = makeVector (height());
	b.setZero();
    	forEachColumn (j -> b.add (A.getColumn(j).times (x.get(j))));
    	return b;
    }

    // returns C = AB
    public Matrix<F> times (Matrix<F> B)
    {
    	Matrix<F> A = this;
	Dimensions.assertMatch (A.width, B.height);
    	Matrix<F> C = makeMatrix (height(), B.width());
	C.setZero();
    	C.forEachColumn (j -> C.column(j).set (A.times (B.column(j))));
    	return C;
    }

    // returns A^T
    public  Matrix<F> transpose ()
    {
	Matrix<F> A = this;
	Matrix<F> AT = makeMatrix (width(), height());
	AT.forEach ((i,j) -> AT.set (i, j, A.get (j, i)));
	return AT;
    }

    // row operations (sublcasses may provide more efficient implementations)

    // exchange rows j and k 
    void exchangeRows (int i1, int i2) {
	forEachColumn (j -> {F f = get (i1, j); set (i1, j, get(i2,j)); set (i2, j, f);});
    }
    
    // scale row j by lambda
    void scaleRow (int i, F lambda) {
	forEachColumn (j -> set (i, j, get (i,j).times (lambda)));
    }
    
    // add c*(row i1) to (row i2)  
    void addMultipleOfRowToRow (F lambda, int i1, int i2) {
	forEachColumn (j -> set (i2, j, get (i2, j).plus (get (i1,j).times (lambda))));
    }

    @Override // from Object
    public String toString ()
    {
	Matrix<F> A = this;
        Collector<String> string = new Collector<String> ("", (c,n) -> c+n+"\n"); 
	forEachRow (i -> string.accumulate (A.getRow (i).toString()) );
	return string.finish();
    }

    public Matrix (int m, int n)
    {
	super (m, n); // MutableMatrix
    }
}
