package linalg;

// solves AX=B and computes LU decomposition of A (if it exists)
class GaussElimination<F extends Scalar<F>>
{
    // working matrices during elimination
    Matrix<F> A;
    Matrix<F> B;

    // elimination status
    boolean success;
    boolean rowsExchanged;

    // A=LU (if success and !rowsExchanged)
    Matrix<F> L;
    Matrix<F> U;
  
    private boolean eliminate () {
	int m = A.height();
	for (int j=0; j<m; ++j) {
	    // eliminate in column j
	    if (A.get(j,j).isZero()) {
		// zero pivot, try row exchange
		int k = j+1;
		while (k<m && (A.get(k,j).isZero())) ++k;
		if (k==m)
		    return false; // no row exchange is possible, give up
		else {
		    A.exchangeRows (j, k); 
		    B.exchangeRows (j, k); 
		    rowsExchanged = true;
		}    
	    }
	    // create zeros below entry (j,j)
	    for (int i=j+1; i<m; ++i) {
		F c = A.get(i,j).dividedBy(A.get(j,j));
		L.set (i,j,c);
		A.row(i).subtract (c, A.row(j));
		B.row(i).subtract (c, B.row(j));
	    }
	}
	U = A;
	return true;
    }

    // back substitution
    Matrix<F> solution() {
	if (!success) return null;
	Matrix<F> X = B.copy();
	int m = A.height();
	for (int i = m-1; i >= 0; --i) {
	    for (int k = i+1; k < m; ++k)
		X.row(i).subtract (A.get(i,k), X.row(k));
	    X.row(i).divide (A.get(i,i));
	}
	return X;
    }

    GaussElimination (Matrix<F> A, Matrix<F> B)
    {
	assert A.isSquare();
	assert A.height() == B.height();
	this.A = A.copy();
	this.B = B.copy();
	L = A.identity();
	U = null;
	rowsExchanged = false;
	success = eliminate(); 
    }

    GaussElimination (Matrix<F> A)
    {
	// eliminate with empty B of zero width; useful if only
	// the LU decomposition is of interest
	this (A, new Matrix<F> (A.scalar, A.height(), 0));
    }
}
