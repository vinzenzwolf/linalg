package linalg.algorithms;

import linalg.implementations.*;
import linalg.interfaces.*;

public class GaussElimination<F extends Scalar<F>> {

    private final Matrix<F> U;
    private final Vector<F> c;
    private Vector<F> x;
    private boolean success;
    private boolean rowExchanged;

    public GaussElimination(Matrix<F> A, Vector<F> b) {
        
        if (!A.isSquare()) {
            throw new IllegalArgumentException("Gauss elimination is only defined on square matrices.");
        }

        if (A.rows() != b.size()) {
            throw new IllegalArgumentException("Matrix should have the same amount of rows as the size of the vector.");
        }
        
        this.U = new Matrix<>(A);  // Copy-Konstruktor
        this.c = new Vector<>(b);  // Copy-Konstruktor
        this.x = new Vector<>(c.get(0).zero(), c.size());
        this.success = false;
        this.rowExchanged = false;
    }

    public boolean eliminate(){

        for (int j = 0; j < U.rows(); j++) {
            if (U.get(j, j).isZero()) {

                for (int k = j+1; k <= U.rows(); k++) {
                    
                    if (k == U.rows()) {
                        return success = false;
                    }
                    
                    if (!U.get(k,j).isZero()){
                        U.exchangeRows(j, k);
                        rowExchanged = true;
                        break;
                    }
                }
            }

            for (int i = j+1; i < U.rows(); i++) {
                
                F lambda = U.get(i, j).dividedBy(U.get(j, j));
                
                U.getRow(i).minus_inplace(U.getRow(j).times(lambda));
                
                c.set(i, c.get(i).minus(c.get(j).times(lambda)));
            }
        }
        return success = true;
    }
}
