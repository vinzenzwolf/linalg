package linalg;

public class MatrixRow<F extends Scalar<F>> extends Sequence<F>
{
    private Matrix<F> A;
    private int i;
    
    @Override // from Sequence
    public F get (int j)
    {
	return A.get (i, j);
    }

    @Override // from Sequence
    public void set (int j, F f)
    {
	A.set (i, j, f);
    }

    MatrixRow (Matrix<F> _A, int _i)
    {
	super (_A.ZERO, _A.width);
	A = _A;
	i = _i;
    }
}
