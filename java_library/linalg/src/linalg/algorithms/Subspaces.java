package linalg.algorithms;

import java.util.ArrayList;
import java.util.List;
import linalg.implementations.*;
import linalg.interfaces.*;

// get the three fundamental subspace from a matrix using Gauss Jordan elimination
public class Subspaces<F extends Scalar<F>> {

    private List<Vector<F>> columnSpaceBasis;     // stores column space basis as list of vectors
    private List<Vector<F>> rowSpaceBasis;        // stores row space basis as list of vectors
    private List<Vector<F>> nullSpaceBasis;       // stores null space basis as list of vectors

    public Subspaces(Matrix<F> A) {

        if (A == null) {
            throw new IllegalArgumentException("Subspaces for null is not supported.");
        }

        this.columnSpaceBasis = new ArrayList<>();
        this.rowSpaceBasis = new ArrayList<>();
        this.nullSpaceBasis = new ArrayList<>();

        calculateRowColumnSpaceBasis(A);
        calculateNullSpaceBasis(A);

    }

    // internal method to calculate row and column space of the matrix
    private void calculateRowColumnSpaceBasis(Matrix<F> A) {

        // apply gauss jordan elimination to A
        GaussJordanElimination<F> GJE = new GaussJordanElimination<>(A);

        GJE.eliminate();
        int r = GJE.rank();  

        // take all pivotColums of A to get a column space basis
        // see Theorem 4.31, lecture notes part 1
        List<Integer> pivotColumnIndices = GJE.getPivotColumns();
        
        this.columnSpaceBasis = new ArrayList<>(r);

        for(Integer pivotColI: pivotColumnIndices) {
            this.columnSpaceBasis.add(A.getColumn(pivotColI).asVector());
        }

        // take the first r columns from R^T (= first r rows of R) to get a row space basis 
        // see Theorem 4.32, lecture notes part 1
        Matrix<F> R = GJE.getR();

        this.rowSpaceBasis = new ArrayList<>(r);

        for (int i = 0; i < r; i++) {
            this.rowSpaceBasis.add(R.getRow(i).asVector());
        }

    }

    // internal method to calculate null space of the matrix
    // this is a bit more involved, but inspired by Section 4.3.3 from lecture notes part 1
    private void calculateNullSpaceBasis(Matrix<F> A) {
        
        F zero = A.getScalar().zero();
        F one = A.getScalar().one();
        int n = A.cols();
        
        
        // apply gauss jordan elimination to A
        GaussJordanElimination<F> GJE = new GaussJordanElimination<>(A);

        GJE.eliminate();
        int r = GJE.rank();
        Matrix<F> R = GJE.getR();

        // N(A) == N(R) == N(R') -> R' (R_prime) is just R without zero rows
        Matrix<F> R_prime = new Matrix<>(R.getScalar(), r, n);
        R_prime.forEach((i,j) -> R_prime.set(i, j, R.get(i, j)));

        // get the indices of the pivot columns of A
        List<Integer> pivotColumnIndices = GJE.getPivotColumns();

        // get the indices of the non-pivot columns of A
        List<Integer> freeColumnsIndices = new ArrayList<>(n-r);

        for (int j = 0; j < n; j++) {
            if (!pivotColumnIndices.contains(j)){
                freeColumnsIndices.add(j);
            }
        }

        //create a matrix which discribes the dependeny between the dependent and free variables (see equation 4.7 lecture notes part 1)
        Matrix<F> R_prime_freeColumns = new Matrix<>(R.getScalar(), r, n-r);

        for (int j = 0; j < n-r; j++) {
            
            int columnIndex = freeColumnsIndices.get(j);

            for (int i = 0; i < r; i++) {
                R_prime_freeColumns.set(i, j, R_prime.get(i,columnIndex));
            }

        }


        // dim(N(A)) == n-r -> we need to create n-r basis vectors
        for (int j = 0; j < n-r; j++) {

            // set free variables to standard unit vector e_j (to form the special solutions)
            Vector<F> x_free = new Vector<>(zero, n-r);
            x_free.set(j, one);

            // calculate now the dependent variable using the free variables and the matrix (see equation 4.7 lecture notes part 1)
            Vector<F> x_dep = R_prime_freeColumns.scalarMultiply(one.negate()).times(x_free);
            
            // initialize base vector
            Vector<F> x = new Vector<>(zero, n);


            // arrange the free/dependent variable in the right order in the base vector
            int index_dep = 0;
            int index_free = 0;

            for (int i = 0; i < n; i++) {
                if (index_free < freeColumnsIndices.size() && freeColumnsIndices.get(index_free) == i) {
                    x.set(i, x_free.get(index_free++));
                } else {
                    x.set(i, x_dep.get(index_dep++));
                }
            }

            this.nullSpaceBasis.add(x);

        }

    }

    // getter method for column space basis
    public List<Vector<F>> getColumnSpaceBasis(){
        return new ArrayList<>(columnSpaceBasis);
    }
    
    // getter method for row space basis
    public List<Vector<F>> getRowSpaceBasis(){
        return new ArrayList<>(rowSpaceBasis);
    }

    // getter method for null space basis
    public List<Vector<F>> getNullSpaceBasis() {
        return new ArrayList<>(nullSpaceBasis);
    }

}
