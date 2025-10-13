package linalg.algorithms;

import java.util.List;
import linalg.implementations.*;
import linalg.interfaces.*;

// CR Decomposition via Gauss Jordan elimination 
// applying Theorem 3.18, lecture notes part 1
public class CRDecomposition<F extends Scalar<F>> {
    
    private Matrix<F> C;
    private Matrix<F> R;

    public CRDecomposition(Matrix<F> A) {

        if (A == null) {
            throw new IllegalArgumentException("Input matrix is not allowed to be null.");
        }

        GaussJordanElimination<F> gje = new GaussJordanElimination<>(A, new Vector<>(A.getScalar().zero(), A.rows()));
        gje.eliminate();

        int rank = gje.rank();
        List<Integer> pivotColumns = gje.getPivotColumns();

        this.C = new Matrix<>(A.getScalar().zero(), A.rows(), rank);
        this.R = new Matrix<>(A.getScalar().zero(), rank, A.cols());

        // fill in values for C
        for (int j = 0; j < rank; j++) {
            
            int col_index = pivotColumns.get(j);
            
            for (int i = 0; i < C.rows(); i++) {
                C.set(i, j, A.get(i, col_index));
            }
        }

        Matrix<F> RREF = gje.getR();

        // fill in values for R
        for (int i = 0; i < R.rows(); i++) {
            for (int j = 0; j < R.cols(); j++) {
                
                R.set(i, j, RREF.get(i, j));

            }
        }

    }
    
    public Matrix<F> getC(){
        return new Matrix<>(C);
    }

    public Matrix<F> getR(){
        return new Matrix<>(R);
    }

}
