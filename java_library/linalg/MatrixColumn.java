package linalg;

public class MatrixColumn<F extends Scalar<F>> extends Sequence<F>
{
    private Matrix<F> M;
    private int column;
    
    @Override
    public F getScalar ()
    {
	return M.getScalar();
    }

    @Override // from List
    public F get (int i)
    {
	return M.get (i, column);
    }

    @Override // from List
    public void set (int i, F f)
    {
	M.set (i, column, f);
    }

    MatrixColumn (Matrix<F> A, int j)
    {
	super (A.width);
	M = A;
	column = j;
    }
}
