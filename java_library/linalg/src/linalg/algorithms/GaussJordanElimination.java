package linalg.algorithms;

import java.util.ArrayList;
import java.util.List;
import linalg.implementations.*;
import linalg.interfaces.*;

public class GaussJordanElimination<F extends Scalar<F>> {

    private Matrix<F> R;                    // stores the transformed matrix R in RREF
    private Vector<F> c;                    // stores the RHS vector
    private Matrix<F> C;                    // stores the collection of RHS vectors (if matrixMode is enabled)
    private int rank;                       // stores the rank
    private List<Integer> pivotColumns;     // stores the column indices of the pivot elements
    private boolean matrixMode;             // stores the state (if RHS is a vector or a matrix)
    private boolean decompMode;             // stores the state (if there is no RHS)
    private boolean done;                   // stores the internal state of the elimination (used for IllegalStateExceptions)

    // constructor used for single gauss jordan elimination
    public GaussJordanElimination(Matrix<F> A, Vector<F> b){
        
        if (A == null || b == null) {
            throw  new IllegalArgumentException("Either Matrix or Vector is null.");
        }

        if (A.rows() != b.size()) {
            throw new IllegalArgumentException("The dimensions of the Matrix and Vector don't match");
        }
        
        this.R = new Matrix<>(A);
        this.c = new Vector<>(b);
        this.C = null;
        this.rank = 0;
        this.pivotColumns = new ArrayList<>();
        this.matrixMode = false;
        this.decompMode = false;
        this.done = false;
    }

    // constructor used for gauss jordan elimination with m right-hand sides
    public GaussJordanElimination(Matrix<F> A, Matrix<F> B) {
        
        if (A == null || B == null) {
            throw new IllegalArgumentException("Null input is not supported.");
        }

        if (A.rows() != B.rows() || !B.isSquare()) {
            throw new IllegalArgumentException("The dimensions of the Matrices don't match");
        }

        this.R = new Matrix<>(A);
        this.c = null;
        this.C = new Matrix<>(B);
        this.rank = 0;
        this.pivotColumns = new ArrayList<>();
        this.matrixMode = true;
        this.decompMode = false;
        this.done = false;
    }

    // constructor used for gauss jordan elimination for Matrix decomposition (without RHS)
    public GaussJordanElimination(Matrix<F> A) {

        if (A == null) {
            throw new IllegalArgumentException("Null input is not supported");
        }

        this.R = new Matrix<>(A);
        this.c = null;
        this.C = null;
        this.rank = 0;
        this.pivotColumns = new ArrayList<>();
        this.matrixMode = false;
        this.decompMode =true;
        this.done = false;
    }

    // implements gauss jordan elimination according to lecture notes part 1, Algorithm 6
    public void eliminate(){
        
        int n = R.cols();
        int m = R.rows();

        // eliminate in column j
        for (int j = 0; j < n; j++) {
            
            // no further downwardsteps possible, done!
            if (rank == m) break; 
            
            // row of potential next downward step
            int s = rank;
            
            // case: zero pivot
            if (R.get(s,j).isZero()) {

                boolean changedRows = false;

                //try to find a non-zero value to change rows
                for (int k = s+1; k < m; k++) {
                    //found a value
                    if (!R.get(k,j).isZero()) {
                        R.exchangeRows(s,k);
                        
                        if (matrixMode) {
                            C.exchangeRows(s, k);
                        } else if (decompMode){
                            // there is no RHS
                        } else {
                            F temp = c.get(s);
                            c.set(s, c.get(k));
                            c.set(k, temp);
                        }
                        
                        changedRows = true;
                        break;
                    }
                }

                // we have all zeros in this column from the potential pivot downwards, so we can skip it and go to the next column
                if (!changedRows) {
                    continue;
                }
            }

            // now we know: pivot != 0
            F pivot = R.get(s,j);

            // row operation: set pivot to 1
            R.getRow(s).times_inplace(pivot.inverse());
            
            //apply the same rowoperation to the RHS
            if (matrixMode) {
                C.getRow(s).times_inplace(pivot.inverse());
            } else if (decompMode){
                // there is no RHS
            }else{
                c.set(s, c.get(s).dividedBy(pivot));
            }

            // make all values in this column to zero (beside the pivot) using rowoperations
            for (int i = 0 ; i < m; i++) {

                if (i == s) continue;

                pivot = R.get(i, j);

                R.getRow(i).minus_inplace(pivot, R.getRow(s));
                
                if (matrixMode) {
                    C.getRow(i).minus_inplace(pivot, C.getRow(s));
                } else if (decompMode){
                    // there is no RHS
                } else {
                    c.set(i, c.get(i).minus(pivot.times(c.get(s))));
                }

            }
            // now the j-th column of R is equal to a unitvector e_s
            // increase the rank by 1
            rank = rank + 1;
            
            // add the columnindex to the pivotColums list
            pivotColumns.add(j);

        }

        // clean up numerical mess for floating point values
        // cleanUpNumericalIssues();

        done = true;
    }

    // used to handle numerical issues with floating point arithmetic
    private void cleanUpNumericalIssues(){

        F zero = R.getScalar().zero();
        F one = R.getScalar().one();

        // only apply the following changes if it is a Real matrix
        if (!(zero instanceof Real)) {
            return;
        }
        
        // set all values under the reduced row echolon to zero
        for (int i = 0; i < R.rows(); i++){
            
            //p = column index of pivot element in i-th row (= N if there is no i-th pivot)
            int p;
            
            if (i < rank) {
                p = pivotColumns.get(i);
            } else {
                p = R.cols();
            }

            for (int j = 0; j < p; j++) {
                R.set(i, j, zero);
            }

        }

        // clean up all pivotColums that they are a unitvector
        for (int j = 0; j < pivotColumns.size(); j++){
            
            int columnIndex = pivotColumns.get(j);

            for (int i = 0; i < R.rows(); i++) {

                if (i == j) {
                    R.set(i, columnIndex, one);
                } else {
                    R.set(i, columnIndex, zero);
                }
            }
        }


        //clean up RHS (set values close to 0 to 0)
        Real epsilon = new Real(0.00000001);
        
        if (decompMode) {
            //there is no RHS
            return;
        }

        if (matrixMode) {

            for (int i = rank; i < C.rows(); i++) {
                for (int j = 0; j < C.cols(); j++) {
                    
                    Real val = (Real) C.get(i, j);
                    
                    if (val.compareTo(epsilon) < 0) {
                        C.set(i, j, zero);
                    }
                }
            }

        } else {
            for (int i = rank; i < c.size(); i++) {
                
                Real val = (Real) c.get(i);
                
                if (val.compareTo(epsilon) < 0) {
                    c.set(i, zero);
                }
            }
        }
    }

    // implements direct solution, Algorithm 5 out of lecture notes part 1
    public Vector<F> directSolution(){

        if (!done) {
            throw new IllegalStateException("Use first eliminate() funtion to apply Gauss Jordan elimination");
        }
        
        if (matrixMode) {
            throw new IllegalStateException("This object was initialized with M right-hand sides. Call directSolution(k) to get the solution for the k-th column");
        }

        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }
        
        if (!solvable()) {
            throw new ArithmeticException("This system is not solvable");
        }

        // initialize x as zerovector of dimension F^N
        Vector<F> x = new Vector<>(R.getScalar().zero(), R.cols());

        // x_j_i = c_i
        for (int i = 0; i < rank; i++) {
            x.set(pivotColumns.get(i), c.get(i));
        }

        return x;
    }

    // implements direct solution for the k-th column vector on the RHS (if in matrixMode)
    public Vector<F> directSolution(int k) {
        if (!done) {
            throw new IllegalStateException("Use first eliminate() funtion to apply Gauss Jordan elimination");
        }

        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }
        
        if (!matrixMode) {
            throw new IllegalStateException("This object was initialized with as basic Gauss Jordan elimination with vector on RHS. Call directSolution() to get the solution");
        }

        if (!solvable(k)) {
            throw new ArithmeticException("This system is not solvable");
        }
        
        // initialize x as zerovector of dimension F^N
        Vector<F> x = new Vector<>(R.getScalar().zero(), R.cols());

        // x_j_i = c_i (i-th value of the k-th column vector)
        for (int i = 0; i < rank; i++) {
            x.set(pivotColumns.get(i), C.get(i,k));
        }

        return x;
    }

    // getter method for R
    public Matrix<F> getR() {

        if (!done) {
            throw new IllegalStateException("Use first eliminate() to calculate R.");
        }
        
        return new Matrix<>(R);
    }

    // getter method for c
    public Vector<F> getc() {
        
        if (!done) {
            throw new IllegalStateException("Use first eliminate() to calculate c.");
        }

        if (matrixMode) {
            throw new IllegalStateException("Object was initialized with M RHS, hence use getC() after eliminate() to see adjusted RHS matrix");
        }

        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }
        
        return new Vector<>(c);
    }

    // getter method for C
    public Matrix<F> getC() {

        if (!done) {
            throw new IllegalStateException("Use first eliminate() to calculate C.");
        }

        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }

        if (!matrixMode) {
            throw new IllegalStateException("Object was initialized with vector on RHS, hence use getc() after eliminate() to see adjusted vector on RHS");
        }
        return new Matrix<>(C);
    }

    // getter method for rank
    public int rank(){
        return rank;
    }

    // getter method for pivotColumns
    public List<Integer> getPivotColumns(){
        return new ArrayList<>(pivotColumns);
    }
    
    // checks if the simple gauss jordan elimination has a solution
    public boolean solvable() {
        if (!done) {
            throw new IllegalStateException("Call eliminate() first");
        }

        if (matrixMode) {
            throw new IllegalStateException("This object is initialized as GJE with a collection of vectors on the RHS. Call solvable(int k) to find out if there is a solution for the k-th vector");
        }

        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }

        // Check in RREF if any zero-row in R has a nonzero entry in c
        for (int i = rank; i < R.rows(); i++) {
            if (!c.get(i).isZero()) {
                return false;
            }
        }
        
        return true;
    }  

    // checks if the gauss jordan elimination in matrixMode has a solution for the k-th column vector on the RHS
    public boolean solvable(int k) {

        if (!done) {
            throw new IllegalStateException("Call eliminate() first");
        }
        
        if (decompMode) {
            throw new IllegalStateException("There is no RHS");
        }

        if (!matrixMode) {
            throw new IllegalStateException("This object did a simple gauss jordan elimination (with a single vector on the RHS), call solvable() to get if this system is solvable.");
        }

        // Check in RREF if any zero-row in R has a nonzero entry in the k-th vector
        for (int i = rank; i < R.rows(); i++) {
            if (!C.get(i, k).isZero()){
                return false;
            } 
        }
        
        return true;
    }
}