package linalg;

public class GaussElimination<F extends Scalar<F>>
{
    // working matrices during elimination
    private Matrix<F> A;
    private Matrix<F> B;

    // elimination status
    private boolean success;
    private boolean rowsExchanged;

    // LU decomposition (if success and no rows exchanged)
    private Matrix<F> L;
    private Matrix<F> U;
  
    private boolean eliminate () {
	int m = A.height;
	for (int j=0; j<m; ++j) {
	    // eliminate in column j
	    if (A.get(j,j).isZero()) {
		// zero pivot, try row exchange
		int k = j+1;
		while (k<m && (A.get(k,j).isZero())) ++k;
		if (k==m)
		    return false; // no row exchange is possible, give up
		else {
		    A.row(j).exchange(A.row(k)); 
		    B.row(j).exchange(B.row(k));
		    rowsExchanged = true;
		}    
	    }
	    // create zeros below entry (j,j)
	    for (int i=j+1; i<m; ++i) {
		F c = A.get(i,j).over(A.get(j,j));
		L.set (i,j,c);
		A.row(i).subtract (c, A.row(j));
		B.row(i).subtract (c, B.row(j));
	    }
	}
	U = A;
	return true;
    }

    // back substitution
    public Matrix<F> solution() {
	if (!success) return null;
	Matrix<F> X = B.makeMatrix();
	int m = A.height();
	for (int i = m-1; i >= 0; --i) {
	    Sequence<F> sum = B.getRow(i);
	    for (int k = i+1; k < m; ++k)
		sum.subtract (A.get(i,k), X.row(k));
	    sum.divide (A.get(i,i));
	    X.row(i).set (sum);
	}
	return X;
    }

    public Matrix<F> U() {
	if (success) {
	    assert U.isUpperTriangular();
	    return U;
	} else return null;
    }

    public Matrix<F> L() {
	if (success && !rowsExchanged) {
	    assert L.isLowerTriangular(); 
	    return L;
	} else return null;
    }

    GaussElimination (Matrix<F> _A, Matrix<F> _B)
    {
	Arguments.assertPrecondition (_A.isSquare());
	Arguments.assertEqual (_A.height, _B.height);
	A = _A.copy();
	B = _B.copy();
	L = A.identity();
	U = null;
	rowsExchanged = false;
	success = eliminate();
	    
    }
}
