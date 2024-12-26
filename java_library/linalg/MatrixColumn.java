package linalg;

public class MatrixColumn<F extends Scalar<F>> extends Sequence<F>
{
    private Matrix<F> A;
    private int j;

    @Override // from Sequence
    public F get (int i)
    {
	return A.get (i, j);
    }

    @Override // from Sequence
    public void set (int i, F f)
    {
	A.set (i, j, f);
    }

    MatrixColumn (Matrix<F> _A, int _j)
    {
	super (_A.ZERO, _A.height);
	A = _A;
	j = _j;
    }
}
