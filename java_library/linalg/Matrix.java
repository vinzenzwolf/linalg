package linalg;

// Matrix in F^{m x n}
public abstract class Matrix<F extends Scalar<F>>
    extends Sequence<F>
    implements AbstractVector<Matrix<F>,F>,
	       LinearTransformation<Matrix<F>,Vector<F>,F>
{
    @Override // from AbstractVector
    public F getScalar () {return ZERO; }
    
    final int height;
    final int width;

    public int height() {return height;}
    public int width() {return width;}

    // get entry at indices i=0..height-1, j=0..width-1
    abstract public F get (int i, int j);

    // set entry at indices i,j
    abstract void set (int i, int j, F f);
    
    // A + B
    @Override // from AbstractVector
    public Matrix<F> plus (Matrix<F> B) {
	Matrix<F> A = this;
	Arguments.assertEqual (A.height, B.height);
	Arguments.assertEqual (A.width, B.width);
	Matrix<F> AplusB = makeMatrix ();
	forEach ((i,j) -> AplusB.set (i, j, A.get(i,j).plus (B.get(i,j))));
	return AplusB;
    }
    
    // lambda * A
    @Override // from AbstractVector
    public Matrix<F> times (F lambda) {
	Matrix<F> A = this;
	Matrix<F> lambdaA = makeMatrix ();
	forEach ((i,j) -> lambdaA.set (i, j, A.get(i,j).times (lambda)));
	return lambdaA;	
    }

    // reference to row i
    Sequence<F> row (int i) {
	return new MatrixRow<F> (this, i);
    }

    // copy of row i
    public Vector<F> getRow (int i) {
	Matrix<F> A = this;
	Arguments.assertRange (i, A.height);
	Vector<F> row = makeVector (A.width);
	row.set (A.row(i));
	return row;
    }

    // reference to column j
    Sequence<F> column (int j) {
	return new MatrixColumn<F> (this, j);
    }

    // copy of column j
    public Vector<F> getColumn (int j) {
	Matrix<F> A = this;
	Arguments.assertRange (j, A.width);
	Vector<F> column = makeVector (A.height);
	column.set (A.column(j));
	return column;
    }

    // flattening (by Sequence's get) 
    public Vector<F> flattening () {
	Matrix<F> A = this;
	Vector<F> a = makeVector (height*width);
	forEach (i -> a.set (i, A.get (i)));
	return a;
    }
    
    // Ax
    public Vector<F> times (Vector<F> x) {
	Matrix<F> A = this;
	Arguments.assertEqual (A.width, x.size);
    	Vector<F> b = makeVector (A.height);
    	b.forEach (i -> b.set (i, A.getRow (i).scalarProduct (x)));;
    	return b;
    }

    @Override // from LinearTransformation
    public Vector<F> transform (Vector<F> x) {
	Matrix<F> A = this;
	return A.times (x);
    }

    // AB
    public Matrix<F> times (Matrix<F> B) {
    	Matrix<F> A = this;
	Arguments.assertEqual (A.width, B.height);
    	Matrix<F> C = makeMatrix (A.height, B.width);
    	C.forEach ((i,j) -> C.set (i, j, A.row(i).scalarProduct (B.column(j))));
    	return C;
    }

    @Override // from LinearTransformation
    public Matrix<F> compose (Matrix<F> B) {
	Matrix<F> A = this;
	return A.times (B);
    }

    // I
    public Matrix<F> identity () {
	Matrix<F> I = makeMatrix ();
	forEach ((i,j) -> I.set (i, j,  i == j ? ONE : ZERO));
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
    public  Matrix<F> transpose () {
	Matrix<F> A = this;
	Matrix<F> AT = makeMatrix (A.width, A.height);
	AT.forEach ((i,j) -> AT.set (i, j, A.get (j, i)));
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

    // LU decomposition (null if A has no LU decomposition)
    public LUDecomposition<F> LU() {
	Matrix<F> A = this; 
	GaussElimination<F> g = new GaussElimination<F> (A);
	if (g.success && !g.rowsExchanged) 
	    return new LUDecomposition<F> (A, g.L, g.U);
	return null;
    }
    
    @Override // from Object
    public String toString () {
	Matrix<F> A = this;
	Combiner<String> append = (c,n) -> c+n; 
	return collectForEachRow
	    (i -> (i>0 ? "\n":"") + A.getRow(i).toString(), "", append);
    }
    
    // matrix factories
    abstract Matrix<F> makeMatrix (int _height, int _width);
    
    Matrix<F> makeMatrix () {
	return makeMatrix (height, width);
    }

    // vector factory
    abstract Vector<F> makeVector (int _size);

    // constructor
    Matrix (F scalar, int _height, int _width) {
	super (scalar, _height * _width);
	height = _height;
	width = _width;
    }

    // loops and lambdas
    // -----------------
    
    // action on entry i,j
    public interface BiConsumer {
	void accept (int i, int j);
    }

    // perform action for all entries
    void forEach (BiConsumer action) {
	for (int i=0; i<height; i++)
	    for (int j=0; j<width; j++)
		action.accept (i, j);
    }

    // action on entry i,j
    public interface BooleanBiFunction {
	boolean apply (int i, int j);
    }

    // check condition for all entries
    boolean trueForEach (BooleanBiFunction condition) {
	for (int i=0; i<height; i++)
	    for (int j=0; j<width; j++)
		if (!condition.apply (i, j))
		    return false;
	return true;
    }

    // perform action for all rows
    void forEachRow (Consumer action) {
	for (int i=0; i<height; ++i)
	    action.accept (i);
    }

    // perform action for all columns
    void forEachColumn (Consumer action) {
	for (int j=0; j<width; ++j)
	    action.accept (j);
    }

    // collect values from all rows
    <T> T collectForEachRow (Function<T> values, T initial, Combiner<T> howTo) {
	T current = initial;
	for (int i=0; i<height; ++i)
	    current = howTo.accumulate (current, values.apply(i));
	return current;
    }

}
