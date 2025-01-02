package linalg;

public class LUDecomposition<F extends Scalar<F>>
{
    Matrix<F> A;
    Matrix<F> L;
    Matrix<F> U;

    public Matrix<F> L() {return L;}
    public Matrix<F> U() {return U;}

    LUDecomposition (Matrix<F> A, Matrix<F> L, Matrix<F> U) {
	this.A = A;
	this.L = L;
	this.U = U;
	assert (L.isLowerTriangular());
	assert (U.isUpperTriangular());
	assert (A.equals (L.times (U)));
    }
}
