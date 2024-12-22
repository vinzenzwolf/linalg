package linalg;

public class MatrixRow<F extends Scalar<F>> extends Sequence<F>
{
    private Matrix<F> M;
    private int row;
    
    @Override
    public F getScalar ()
    {
	return M.getScalar();
    }

    @Override // from List
    public F get (int j)
    {
	return M.get (row, j);
    }

    @Override // from List
    public void set (int j, F f)
    {
	M.set (row, j, f);
    }

    MatrixRow (Matrix<F> A, int i)
    {
	super (A.width);
	M = A;
	row = i;
    }
}
