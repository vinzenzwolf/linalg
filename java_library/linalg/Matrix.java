package linalg;

// Matrix in F^{m x n}
public abstract class Matrix<F extends Field<F>> 
    implements VectorSpace<Matrix<F>,F>, Table<F>					      
{
    // A=A+B 
    @Override // from VectorSpace
    public void add (Matrix<F> B)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.height(), A.width(), B.height(), B.width());
	forEach ((i,j) -> A.set (i, j, A.get(i,j).plus (B.get(i,j))) );
    }

    // A=lambda*A
    @Override // from VectorSpace
    public void multiply (F lambda)
    {
	Matrix<F> A = this;
	forEach ( (i,j) -> A.set (i, j, A.get(i,j).times (lambda)) );
    }
    
    // A + B
    @Override // from VectorSpace
    public Matrix<F> plus (Matrix<F> B)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.height(), A.width(), B.height(), B.width());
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

    // A == B?
    @Override // from VectorSpace
    public boolean isEqualTo (Matrix<F> B)
    {
	Matrix<F> A = this;
	if (!Dimensions.match (A.height(), A.width(), B.height(), B.width())) return false;
	for (int i=0; i<height(); i++)
	    for (int j=0; j<width(); j++)
		if (!A.get(i,j).isEqualTo (B.get (i,j))) return false;
	return true;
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
    
    // return b = Ax
    public Vector<F> times (Vector<F> x)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.width(), x.size());
    	Vector<F> b = makeColumnVector ();
    	forEachRow (i -> b.set (i, A.getRow(i).scalarProduct (x)));;
    	return b;
    }

    // return C = AB
    public Matrix<F> times (Matrix<F> B)
    {
    	Matrix<F> A = this;
	Dimensions.assertMatch (A.width(), B.height());
    	Matrix<F> C = makeMatrix (A.height(), B.width());
    	C.forEach ((i,j) -> C.set (i, j, A.getRow(i).scalarProduct (B.getColumn(j))));
    	return C;
    }

    // returns A^T
    public  Matrix<F> transpose ()
    {
	Matrix<F> A = this;
	Matrix<F> AT = makeMatrix (A.width(), A.height());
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

      // matrix and vectors factories
    abstract protected Matrix<F> makeMatrix (int h, int w);

    abstract protected Vector<F> makeVector (int s);
    
    protected Matrix<F> makeMatrix ()
    {
	return makeMatrix (height(), width());
    }

    protected Vector<F> makeRowVector ()
    {
	return makeVector (width());
    }

    protected Vector<F> makeColumnVector ()
    {
	return makeVector (height());
    }
}
