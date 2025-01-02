package linalg;

public class MatrixRow<F extends Scalar<F>> extends Vector<F>
{
    private Matrix<F> A;
    private int i;
    
    @Override // from Vector
    public F get (int j)
    {
	return A.get (i, j);
    }

    @Override // from Vector
    public void set (int j, F f)
    {
	A.set (i, j, f);
    }

    MatrixRow (Matrix<F> A, int i)
    {
	super (A.scalar, A.width());
	this.A = A;
	this.i = i;
    }
}
