package linalg;

// Matrix in F^{m x n}
public abstract class Matrix<F extends Scalar<F>>
    extends Sequence<F> implements Table<F>, Vector<Matrix<F>,F>
{
    int height;
    int width;

    @Override // from Table
    public int height() {return height;}
    public int width() {return width;}
    
    // A + B
    @Override // from Vector
    public Matrix<F> plus (Matrix<F> B)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.height(), B.height());
	Dimensions.assertMatch (A.width(), B.width());
	Matrix<F> sum = makeMatrix (A.height(), A.width());
	forEach ((i,j) -> sum.set (i, j, A.get(i,j).plus (B.get(i,j))));
	return sum;
    }
    
    // lambda * A
    @Override // from Vector
    public Matrix<F> times (F lambda)
    {
	Matrix<F> A = this;
	Matrix<F> scalarMultiple = makeMatrix (A.height(), A.width());
	forEach ( (i,j) -> scalarMultiple.set (i, j, A.get(i,j).times (lambda)));
	return scalarMultiple;	
    }

    // return a copy of row i
    public CoordinateVector<F> row (int i)
    {
	Matrix<F> A = this;
	CoordinateVector<F> row = makeCoordinateVector (A.width());
	forEachColumn (j -> row.set (j, A.get (i, j)));
	return row;
    }

    // return a copy of column j
    public CoordinateVector<F> column (int j)
    {
	Matrix<F> A = this;
	CoordinateVector<F> column = makeCoordinateVector (A.height());
	forEachRow (i -> column.set (i, A.get (i, j)));
	return column;
    }
    
    // return b = Ax
    public CoordinateVector<F> transform (CoordinateVector<F> x)
    {
	Matrix<F> A = this;
	Dimensions.assertMatch (A.width(), x.size());
    	CoordinateVector<F> b = makeCoordinateVector (A.height());
    	forEachRow (i -> b.set (i, A.row (i).scalarProduct (x)));;
    	return b;
    }

    // return C = AB
    public Matrix<F> times (Matrix<F> B)
    {
    	Matrix<F> A = this;
	Dimensions.assertMatch (A.width(), B.height());
    	Matrix<F> C = makeMatrix (A.height(), B.width());
    	C.forEach ((i,j) -> C.set (i, j, A.row(i).scalarProduct (B.column(j))));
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
    public void exchangeRows (int i1, int i2) {
	forEachColumn (j -> {F f = get (i1, j); set (i1, j, get(i2,j)); set (i2, j, f);});
    }
    
    // scale row j by lambda
    public void scaleRow (int i, F lambda) {
	forEachColumn (j -> set (i, j, get (i,j).times (lambda)));
    }
    
    // add c*(row i1) to (row i2)  
    public void addMultipleOfRowToRow (F lambda, int i1, int i2) {
	forEachColumn (j -> set (i2, j, get (i2, j).plus (get (i1,j).times (lambda))));
    }

    // matrix / vector factories
    abstract protected Matrix<F> makeMatrix (int h, int w);    // h x w
    abstract protected CoordinateVector<F> makeCoordinateVector (int s);           // s

    public Matrix (int h, int w) {
	super (h * w);
    }
}
