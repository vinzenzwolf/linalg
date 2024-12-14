package linalg;

public class MatrixRow<F extends Field<F>> extends MutableVector<F>
{
    private Matrix<F> M;
    private int row;

    @Override // from MutableVectorSpace
    public F getScalar()
    {
	return M.getScalar();
    }

    @Override // from MutableVector
    public int size () {
	return M.width();
    }
    
    @Override // from MutableVector
    public F get (int j) {
	return M.get (row, j);
    }

    @Override // from MutableVector
    public void set (int j, F f) {
	M.set (row, j, f);
    }

    public MatrixRow (Matrix<F> A, int i) {
	super (A.width);
	M = A;
	row = i;
    }
    
}
