package linalg;

// Matrix in F^{m x n}
public class
    Matrix<F extends Scalar<F>> extends AbstractVector<Matrix<F>, F>
    implements TableUtil<F>
{
    private final Table<F> table;
   
    // number of rows
    public int height() {
	return table.height();
    }

    // number of columns
    public int width() {
	return table.width();
    }

    // we don't even need the getters/setters in the matrix, since
    // we can operate on the tables. This way, we contain the
    // mutable functionality to within the table; but the getter is
    // necessary to have for the users, as they don't know about the
    // table; and the setter could even be private

    // get entry at indices i=0..height-1, j=0..width-1
    public F get (int i, int j) {
	return table.get(i,j);
    }

    // set entry at indices i,j
    void set (int i, int j, F f) {
	table.set(i,j,f);
    }

    // A == this
    
    // A = A + B  (returns updated A)
    @Override // from AbstractVector 
    Matrix<F> add (Matrix<F> B) {
	assert height() == B.height() && width() == B.width();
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

    // we might want to get rid of these and instead work with
    // copies (for example in AB)?  
    // returns a reference to row i; in fact, the MatrixRow
    // does not even avoid the copy, so there is no need for it
    MatrixRow<F> row (int i) {
	return new MatrixRow<F> (this, i);
    }

    // returns a reference to column j
    MatrixColumn<F> column (int j) {
	return new MatrixColumn<F> (this, j);
    }

    // returns Ax
    public Vector<F> times (Vector<F> x) {
	Arguments.assertEqual (width(), x.size());
    	Vector<F> b = new Vector<F> (scalar, height());
	forEachRow (i -> b.set (i, row(i).scalarProduct (x)));
    	return b;
    }


    // A == B?
    @Override // from Object
    public boolean equals (Object other) {
	if (!(other instanceof Matrix<?>)) return false;
	Matrix<?> B = (Matrix<?>)other;
	return table.equals (B.table);
    }

    // hashCode
    @Override // from Object
    public int hashCode () {
	return table.hashCode();
    }

    // AB
    public Matrix<F> times (Matrix<F> B) {
    	Matrix<F> A = this;
    	Arguments.assertEqual (A.width(), B.height());
    	Matrix<F> C = new Matrix<F> (scalar, height(), width());
    	C.forEach ((i,j) -> C.set (i, j, A.row(i).scalarProduct (B.column(j))));
    	return C;
    }

    // I
    public Matrix<F> identity () {
    	Matrix<F> I = new Matrix<F> (scalar.zero(), height(), width());
    	forEachRow (i -> I.set (i, i, scalar.one()));
    	return I;
    }  

    public boolean isSquare () {
    	return height() == width();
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
    	Matrix<F> AT = new Matrix<F> (scalar, width(), height());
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
	table.exchangeRows (i,j);
    }

    // add the other row operations here? This would save us the matrix row / columns
    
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
	for (int i=0; i<height(); ++i) {
	    if (i>0) s = s + "\n";
	    s = s + row(i).toString();
	}
	return s;
    }
   

    // constructor for matrix with all table equal to scalar
    public Matrix (F scalar, int height, int width) {
	super (scalar);
	table = new ArrayTable<F> (scalar, height, width);
    }

    // copy constructor
    public Matrix (Matrix<F> B) {
	this (B.scalar, B.height(), B.width());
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
