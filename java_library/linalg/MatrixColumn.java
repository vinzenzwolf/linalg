package linalg;

public class MatrixColumn<F extends Field<F>> extends MutableVector<F>
{
    private Matrix<F> M;
    private int column;

    @Override // from MutableVectorSpace
    public F getScalar()
    {
	return M.getScalar();
    }

    @Override // implement MutableVector
    public int size () {
	return M.height();
    }
    
    @Override // implement MutableVector
    public F get (int i) {
	return M.get (i, column);
    }

    @Override // implement MutableVector
    public void set (int i, F f) {
	M.set (i, column, f);
    }

    public MatrixColumn (Matrix<F> A, int j) {
	super (A.height);
	M = A;
	column = j;
    }
}
