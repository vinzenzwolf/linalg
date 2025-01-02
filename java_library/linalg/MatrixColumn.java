package linalg;

public class MatrixColumn<F extends Scalar<F>> extends Vector<F>
{
    private Matrix<F> A;
    private int j;

    @Override // from Vector
    public F get (int i)
    {
	return A.get (i, j);
    }

    @Override // from Vector
    public void set (int i, F f)
    {
	A.set (i, j, f);
    }

    MatrixColumn (Matrix<F> A, int j)
    {
	super (A.scalar, A.height());
	this.A = A;
	this.j = j;
    }
}
