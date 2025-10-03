package linalg.algorithms;

import linalg.implementations.*;
import linalg.interfaces.*;

public class GaussElimination<F extends Scalar<F>> {

    private final Matrix<F> U;          // stores the upper triangular matrix U
    private final Vector<F> c;          // stores the transformed vector on the left side of gauss elimination
    private final Matrix<F> C;          // stores the collection of transformed vector on the left side of gauss elimination
    private Vector<F> x;                // stores the solution after the backElimination
    private boolean success;            // stores the success of gauss elimination
    private boolean rowExchanged;       // stores if there were row changes during gauss elimination
    private boolean matrixMode;         // used for internal state -> matrixMode <=> gauss elimination with m right hand sides

    // constructor used for single gauss elimation
    public GaussElimination(Matrix<F> A, Vector<F> b) {
        
        if (!A.isSquare()) {
            throw new IllegalArgumentException("Gauss elimination is only defined on square matrices.");
        }

        if (A.rows() != b.size()) {
            throw new IllegalArgumentException("Matrix should have the same amount of rows as the size of the vector.");
        }
        
        this.U = new Matrix<>(A);
        this.c = new Vector<>(b);
        this.C = null;
        this.x = new Vector<>(c.get(0).zero(), c.size());
        this.success = false;
        this.rowExchanged = false;
        this.matrixMode = false;
    }

    // constructor used for gauss elimination with m right-hand sides
    public GaussElimination(Matrix<F> A, Matrix<F> B) {

        if (!A.isSquare() || !B.isSquare()) {
            throw new IllegalArgumentException("Gauss elimination is only defined on square matrices.");
        }

        if (A.rows() != B.rows()) {
            throw new IllegalArgumentException("Matrices should have the same dimensions.");
        }

        this.U = new Matrix<>(A);  
        this.c = null;
        this.C = new Matrix<>(B);
        this.x = new Vector<>(A.get(0, 0).zero(), A.cols());
        this.success = false;
        this.rowExchanged = false;
        this.matrixMode = true;
    }

    // implements gauss elimination according to lecture notes part 1, Algorithm 2
    // returns if the elimination succeeded
    public boolean eliminate(){

        if (matrixMode) {
            return eliminate_m_rhs();
        }

        //eliminate in column j
        for (int j = 0; j < U.rows(); j++) {
            
            //try to change rows if pivot element is zero
            if (U.get(j, j).isZero()) {

                //look through all possible rows under the current row
                for (int k = j+1; k <= U.rows(); k++) {
                    
                    //we arrived at the end of the matrix and didn't find a suitable row -> elimination failed
                    if (k == U.rows()) {
                        return success = false;
                    }
                    
                    //we found a suitable row k and exchange it with row j
                    if (!U.get(k,j).isZero()){
                        U.exchangeRows(j, k);
                        rowExchanged = true;
                        break;
                    }
                }
            }

            //do row operations to set all entries below the pivot to zero
            for (int i = j+1; i < U.rows(); i++) {
                
                // calculate lambda such that u_{i,j} - lambda * u_{j,j} = 0
                F lambda = U.get(i, j).dividedBy(U.get(j, j));
                
                // do the row operation to set an entry below the pivot to zero
                U.getRow(i).minus_inplace(lambda, U.getRow(j));
                
                // apply the same row operation on c
                c.set(i, c.get(i).minus(c.get(j).times(lambda)));

                // make sure that the entry below is zero and not a value very close to 0
                // (this numerical instability can occur when calculating with floating point values)
                U.set(i, j, U.get(i,j).zero());
            }
        }
        return success = true;
    }

    // implements gauss elimination with m right-hand sides (lecture notes part 1, Algorithm 3)
    private boolean eliminate_m_rhs(){

        //eliminate in column j
        for (int j = 0; j < U.rows(); j++) {
            
            //try to change rows if pivot element is zero
            if (U.get(j, j).isZero()) {

                //look through all possible rows under the current row
                for (int k = j+1; k <= U.rows(); k++) {
                    
                    //we arrived at the end of the matrix and didn't find a suitable row -> elimination failed
                    if (k == U.rows()) {
                        return success = false;
                    }
                    
                    //we found a suitable row k and exchange it with row j
                    if (!U.get(k,j).isZero()){
                        U.exchangeRows(j, k);
                        rowExchanged = true;
                        break;
                    }
                }
            }

            //do row operations to set all entries below the pivot to zero
            for (int i = j+1; i < U.rows(); i++) {
                
                // calculate lambda such that u_{i,j} - lambda * u_{j,j} = 0
                F lambda = U.get(i, j).dividedBy(U.get(j, j));
                
                // do the row operation to set an entry below the pivot to zero
                U.getRow(i).minus_inplace(lambda, U.getRow(j));
                
                // apply the same row operation on C
                C.getRow(i).minus_inplace(lambda, C.getRow(j));

                // make sure that the entry below is zero and not a value very close to 0
                // (this numerical instability can occur when calculating with floating point values)
                U.set(i, j, U.get(i,j).zero());
            }
        }
        return success = true;
    }

    // getter method for U
    public Matrix<F> getU() {
        if (!success) {
            throw new IllegalStateException("Either elimination() wasn't called before or it failed.");
        }

        return new Matrix<>(U);
    }

    // getter method for c
    public Vector<F> getc() {
        if (!success) {
            throw new IllegalStateException("Either elimination() wasn't called before or it failed.");
        }

        if(matrixMode) {
            throw new IllegalStateException("Gauss elimination with m right hand sides was applied, therefore use getC() instead to get \"solution\" matrix C");
        }
        
        return new Vector<>(c);
    }

    // getter method for C
    public Matrix<F> getC() {
        if (!success) {
            throw new IllegalStateException("Either elimination() wasn't called before or it failed.");
        }

        if(!matrixMode) {
            throw new IllegalStateException("simple gauss elimination was applied before, therefore use getc() instead to get \"solution\" vector c");
        }

        return new Matrix<>(C);
    }

    //returns true <=> gauss elimination succeeded
    public boolean success(){
        return success;
    }

    //returns if rows had to be changed during gauss elimination
    public boolean rowExchanged() {
        return rowExchanged;
    }

    // implements back substitution according to lecture notes part 1, Algorithm 1
    public Vector<F> backSubstitute(){

        if (!success) {
            throw new IllegalStateException("Either elimination() wasn't called before or it failed.");
        }
        
        if (matrixMode) {
            throw new IllegalStateException("gauss elimination with m right hand sides was called before, use backSubstitute(int i) to solve for a particular column");
        }

        int m = x.size();
        
        // initialize x to zero
        x.forEach((i) -> x.set(i, x.get(0).zero()));

        for (int i = m-1; i >= 0; i--) {
            
            F sum = x.get(0).zero();

            for (int j = i+1; j < m; j++) {
                sum = sum.plus(U.get(i, j).times(x.get(j)));
            }

            x.set(i, c.get(i).minus(sum).dividedBy(U.get(i, i)));

        }

        return new Vector<>(x);
    }

    // implements back substitution in matrix mode to solve for U * x = c_k where where c_k is the kth column of C
    public Vector<F> backSubstitute(int k) {
        if (!success) {
            throw new IllegalStateException("Either elimination() wasn't called before or it failed.");
        }
        
        if (!matrixMode) {
            throw new IllegalStateException("simple gauss elimination was called before, use backSubstitute() to solve for U * x = c");
        }

        int m = x.size();
        
        // initialize x to zero
        x.forEach((i) -> x.set(i, x.get(0).zero()));

        for (int i = m-1; i >= 0; i--) {
            
            F sum = x.get(0).zero();

            for (int j = i+1; j < m; j++) {
                sum = sum.plus(U.get(i, j).times(x.get(j)));
            }

            x.set(i, C.get(i,k).minus(sum).dividedBy(U.get(i, i)));

        }

        return new Vector<>(x);
    }
}
