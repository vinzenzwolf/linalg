package linalg;

// Matrix in F^{m x n}
public abstract class Matrix<F extends Scalar<F>>
    extends Sequence<F> implements Table<F>, AbstractVector<Matrix<F>,F>
{
    final int height;
    final int width;

    @Override // from Table
    public int height() {return height;}
    public int width() {return width;}
    
    // A + B
    @Override // from AbstractVector
    public Matrix<F> add (Matrix<F> B)
    {
	Matrix<F> A = this;
	Arguments.assertEqual (A.height, B.height);
	Arguments.assertEqual (A.width, B.width);
	Matrix<F> sum = makeMatrix (A.height, A.width);
	forEach ((i,j) -> sum.set (i, j, A.get(i,j).add (B.get(i,j))));
	return sum;
    }

    // A - B
    public Matrix<F> subtract (Matrix<F> B)
    {
	Matrix<F> A = this;
	Arguments.assertEqual (A.height, B.height);
	Arguments.assertEqual (A.width, B.width);
	return A.add (B.negate());
    }
    
    // lambda * A
    @Override // from AbstractVector
    public Matrix<F> multiply (F lambda)
    {
	Matrix<F> A = this;
	Matrix<F> scalarMultiple = makeMatrix (A.height, A.width);
	forEach ( (i,j) -> scalarMultiple.set (i, j, A.get(i,j).multiply (lambda)));
	return scalarMultiple;	
    }

    // reference to row i
    public Sequence<F> row (int i)
    {
	Matrix<F> A = this;
	Arguments.assertRange (i, A.height);
	return new MatrixRow<F> (A, i);
    }

    // copy of row i
    public Vector<F> getRow (int i)
    {
	Matrix<F> A = this;
	Arguments.assertRange (i, A.height);
	Vector<F> row = makeVector (A.width);
	forEachColumn (j -> row.set (j, A.get (i, j)));
	return row;
    }

    // reference to column j
    public Sequence<F> column (int j)
    {
	Matrix<F> A = this;
	Arguments.assertRange (j, A.width);
	return new MatrixColumn<F> (A, j);
    }

    // copy of column j
    public Vector<F> getColumn (int j)
    {
	Matrix<F> A = this;
	Arguments.assertRange (j, A.width);
	Vector<F> column = makeVector (A.height);
	forEachRow (i -> column.set (i, A.get (i, j)));
	return column;
    }
    
    // Ax
    public Vector<F> transform (Vector<F> x)
    {
	Matrix<F> A = this;
	Arguments.assertEqual (A.width, x.size());
    	Vector<F> b = makeVector (A.height);
    	forEachRow (i -> b.set (i, A.getRow (i).scalarProduct (x)));;
    	return b;
    }

    // AB
    public Matrix<F> multiply (Matrix<F> B)
    {
    	Matrix<F> A = this;
	Arguments.assertEqual (A.width, B.height);
    	Matrix<F> C = makeMatrix (A.height, B.width);
    	C.forEach ((i,j) -> C.set (i, j, A.row(i).scalarProduct (B.column(j))));
    	return C;
    }

    // I
    public Matrix<F> identity ()
    {
	Matrix<F> I = makeMatrix (height, width);
	forEach ((i,j) -> I.set (i, j, i == j ? getScalar().one() : getScalar().zero()));
	return I;
    }

    public boolean isSquare ()
    {
	return height == width;
    }

    // A^T
    public  Matrix<F> transpose ()
    {
	Matrix<F> A = this;
	Matrix<F> AT = makeMatrix (A.width, A.height);
	AT.forEach ((i,j) -> AT.set (i, j, A.get (j, i)));
	return AT;
    }

    // row operations (sublcasses may provide more efficient implementations)

    // exchange rows i1 and i2 
    public void exchangeRows (int i1, int i2) {
	forEachColumn (j -> {F f = get (i1, j); set (i1, j, get(i2,j)); set (i2, j, f);});
    }
    
    // scale row i by lambda
    public void scaleRow (int i, F lambda) {
	forEachColumn (j -> set (i, j, get (i,j).multiply (lambda)));
    }
    
    // add c*(row i1) to (row i2)  
    public void addMultipleOfRowToRow (F lambda, int i1, int i2) {
	forEachColumn (j -> set (i2, j, get (i2, j).add (get (i1,j).multiply (lambda))));
    }

    // matrix factory
    abstract Matrix<F> makeMatrix (int h, int w);               

    // vector factory
    abstract Vector<F> makeVector (int s);

    // constructor
    Matrix (int h, int w) {
	super (h * w);
	height = h;
	width = w;
    }
}
