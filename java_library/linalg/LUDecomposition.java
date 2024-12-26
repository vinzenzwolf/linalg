package linalg;

public class LUDecomposition<F extends Scalar<F>>
{
    Matrix<F> A;
    Matrix<F> L;
    Matrix<F> U;

    public Matrix<F> L() {return L;}
    public Matrix<F> U() {return U;}

    LUDecomposition (Matrix<F> _A, Matrix<F> _L, Matrix<F> _U) {
	A = _A;
	L = _L;
	U = _U;
	assert (L.isLowerTriangular());
	assert (U.isUpperTriangular());
	assert (A.isEqualTo (L.times (U)));
    }
}
