package linalg.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import linalg.algorithms.GaussElimination;
import linalg.interfaces.*;

//TODO: ADD comment that all methods are immutable (return a copy) beside set

public class Matrix<F extends Scalar<F>> implements AbstractMatrix<Matrix<F>,F>{

    /*
     * this == A (MxN-Matrix)
    */

    private final List<List<F>> entries;    // data structure to store values (could be implemented different)
    private final int rows;                 // M == rows
    private final int cols;                 // N == cols
    private final F scalar;                 // store the scalar type of a matrix

    // creates a new MxN-Matrix with each value initialized with val
    public Matrix(F val, int rows, int cols) {

        if (rows < 0 || cols < 0) {
            throw new IllegalArgumentException("M x N - Matrix should have non negative M,N.");
        }

        if (val == null){
            throw new IllegalArgumentException("val is not allowed to be null.");
        }
        
        entries = new ArrayList<>();
        this.rows = rows;
        this.cols = cols;
        this.scalar = val.zero();

        forEachRow(
            (i) -> {
                entries.add(new ArrayList<>());
                forEachCol(_ -> entries.get(i).add(val));
            }
        );
    }
    
    // copies an already existing (abstract) Matrix
    public Matrix(AbstractMatrix<?,F> B){

        if (B == null){
            throw new IllegalArgumentException("B is not allowed to be null.");
        }

        entries = new ArrayList<>();
        this.rows = B.rows();
        this.cols = B.cols();
        this.scalar = B.getScalar();

        forEachRow(
            (i) -> {
                entries.add(new ArrayList<>());
                forEachCol(j -> entries.get(i).add(B.get(i, j)));
            }
        );
    }

    //creates a new MxN-Matrix (with M,N >= 1) using double values, it loads them row-wise into the matrix
    public Matrix(F scalar, int rows, int cols, double... values) {
        
        if (values == null || values.length == 0 ) {
            throw new IllegalArgumentException("To create a Matrix with at least one dimension =0, use Matrix(F val, int rows, int cols) constructor");
        }

        if (values.length != rows*cols) {
            throw new IllegalArgumentException("Number of arguments doesn't match with the dimensions of the matrix");
        }

        this.rows = rows;
        this.cols = cols;
        this.scalar = scalar;
        
        entries = new ArrayList<>();
        
        forEachRow(
            (i) -> {
                entries.add(new ArrayList<>());
                forEachCol(j -> entries.get(i).add(j, scalar.valueOf(values[i*cols + j])));
            }
        );
    }

    //creates a new MxN-Matrix (with M,N >= 1) using an array (convenience function)
    public Matrix(F[][] values) {
        
        if (values == null || values.length == 0 || values[0].length == 0) {
            throw new IllegalArgumentException("To create a Matrix with at least one dimension =0, use Matrix(F val, int rows, int cols) constructor");
        }

        this.rows = values.length;
        this.cols = values[0].length;
        this.scalar = values[0][0].zero();

        // check rectangular shape
        for (int i = 1; i < rows; i++) {
            if (values[i].length != cols) {
                throw new IllegalArgumentException("All rows must have the same length.");
            }
        }
        
        entries = new ArrayList<>();
        
        forEachRow(
            (i) -> {
                entries.add(new ArrayList<>());
                forEachCol(j -> entries.get(i).add(values[i][j]));
            }
        );
    }


    // gettermethod for M
    @Override
    public int rows() {
        return rows;
    }

    // gettermethod for N
    @Override
    public int cols() {
        return cols;
    }

    // access the element (i,j)
    @Override
    public F get(int i, int j) {
        return entries.get(i).get(j);
    }

    // set the element (i,j) to a specific value
    @Override
    public void set(int i, int j, F value) {
        
        if (value == null) {
            throw new IllegalArgumentException("Not allowed to set an element in a matrix to null");
        }

        entries.get(i).set(j, value);
    }

    // access the field type of the matrix
    @Override
    public F getScalar(){
        return scalar;
    }

    // returns a copy of the current Matrix
    @Override
    public Matrix<F> copy() {
        return new Matrix<>(this);
    }

    // result = A + B (elementwise)
    @Override
    public Matrix<F> plus(Matrix<F> B) {
        if (rows != B.rows() || cols != B.cols()) {
            throw new IllegalArgumentException("Matrices must have the same Dimensions");
        }

        Matrix <F> result = new Matrix<>(scalar.zero(), rows, cols);
        
        // result(i,j) = A(i,j) + B(i,j)
        result.forEach((i,j) -> result.set(i, j, this.get(i, j).plus(B.get(i, j))));
        
        return result;
    }

    // result = A - B (elementwise)
    @Override
    public Matrix<F> minus(Matrix<F> B) {
        if (rows != B.rows() || cols != B.cols()) {
            throw new IllegalArgumentException("Matrices must have the same Dimensions");
        }

        Matrix <F> result = new Matrix<>(scalar.zero(), rows, cols);
        
        // result (i,j) = A(i,j) - B(i,j)
        result.forEach((i,j) -> result.set(i, j, this.get(i, j).minus(B.get(i, j))));
        
        return result;
    }

    // result = A x B
    @Override
    public Matrix<F> times(Matrix<F> B) {
        if (cols != B.rows()) {
            throw new IllegalArgumentException("Matrices must have the proper Dimensions");
        }
        
        Matrix<F> result = new Matrix<>(scalar.zero(), rows, B.cols());

        // calculate the (i,j)th entry by the scalarproduct of the ith-Row of this matrix with the j-th column of the other matrix
        // see script part 1, observation 2.38
        result.forEach((i,j) -> result.set(i, j, this.getRow(i).scalarProduct(B.getColumn(j))));
        
        return result;
    }

    // result = A x v
    @Override
    public Vector<F> times(AbstractVector<?, F> v) {
        if (cols != v.size()) {
            throw new IllegalArgumentException("Matrix and Vector should have the appropriate dimensions.");
        }

        Vector<F> result = new Vector<>(scalar.zero(), rows);

        // calculate the i-th entry of the result by calculating the scalar product of the i-th row of the matrix with the vector
        // see script part 1, observation 2.8
        forEachRow((i) -> result.set(i, getRow(i).scalarProduct(v)));

        return result;
    }

    // result = c * A
    @Override
    public Matrix<F> scalarMultiply(F c) {
        Matrix<F> result = new Matrix<>(scalar.zero(), rows, cols);

        // scale each Element A(i,j) by c
        forEach((i,j) -> result.set(i, j, get(i,j).times(c)));

        return result;
    }

    // returns row-view of i-th row (behaves similar to a vector)
    @Override
    public RowVector<F, Matrix<F>> getRow(int i) {
        return new RowVector<>(this, i);
    }

    // returns column-view of j-th column (behaves similar to a vector)
    @Override
    public ColumnVector<F, Matrix<F>> getColumn(int j) {
        return new ColumnVector<>(this, j);
    }

    // swap the i1-th row with the i2-th row
    @Override
    public void exchangeRows(int i1, int i2) {

        for (int j = 0; j < cols; j++) {
            F temp = get(i1,j);
            set(i1,j,get(i2,j));
            set(i2,j, temp);
        }

    } 

    // result = A^T
    @Override
    public Matrix<F> transpose() {
        
        //create a N x M matrix
        Matrix<F> result = new Matrix<>(scalar.zero(), cols, rows);

        //set the entry of result(i,j) to this.(j,i)
        //see script part 1, definition 2.12
        result.forEach((i,j) -> result.set(i,j, this.get(j, i)));

        return result;
    }

    // returns the identity matrix of the same size (if A is a square matrix), otherwise throws an exception
    @Override
    public Matrix<F> identity(){

        if (!isSquare()) {
            throw new ArithmeticException("This is not a square matrix");
        }

        Matrix<F> I = new Matrix<>(this);

        I.forEach((i, j) -> {
            if (i.equals(j)) {
                I.set(i, j, I.get(0,0).one());
            } else {
                I.set(i, j, I.get(0,0).zero());
            }
        });

        return I;
    }
    
    // returns the inverse of A (if A is square and regular), otherwise throws an exception
    // see lecture notes part 1, Algorithm 4
    @Override
    public Matrix<F> inverse() {

        if (!isSquare()) {
            throw new ArithmeticException("This matrix is nonsquare and hence not invertible");
        }

        GaussElimination<F> gauss = new GaussElimination<>(this, this.identity());
        boolean success = gauss.eliminate();

        if (!success) {
            throw new ArithmeticException("This matrix is singular");
        }

        Matrix<F> inv = new Matrix<>(this);

        int m = cols();

        for(int j = 0; j < m; j++) {
            // solve U * x = c_j 
            Vector<F> x_j = gauss.backSubstitute(j);

            // copy the results into the inverse
            for (int i = 0; i < m; i++) {
                inv.set(i, j, x_j.get(i));
            }
        }

        return inv;
    }
    
    // checks if this matrix is square 
    @Override
    public boolean isSquare() {
        return rows == cols;
    }

    // checks if this matrix is symmetric 
    @Override
    public boolean isSymmetric() {
        
        // symmetry is only defined on square matrices
        //  see definition script part 1 definition 2.3
        if (!isSquare()) {
            return false;
        }

        // check for all (i,j): A(i,j) == A(j,i)
        return trueForEach((i,j) -> {
            return (get(i,j).equals(get(j,i)));
        });
    }

    // checks if this matrix is diagonal
    @Override
    public boolean isDiagonal() {
        
        // diagonality is only defined here on square matrices
        //  see definition script part 1 definition 2.3
        if (!isSquare()) {
            return false;
        }

        return trueForEach((i,j) -> {
            if (i != j) {
                return get(i, j).equals(scalar.zero()); //check that all non-diagonal entries are zero
            } else {
                return true; //entries on the diagonal can have arbitrary values
            }
        });
    }

    // checks if this matrix is upper triangular
    @Override
    public boolean isUpperTriangular() {
        
        // upper triangular is only defined here on square matrices
        //  see definition script part 1 definition 2.3
        if (!isSquare()) {
            return false;
        }

        return trueForEach((i,j) -> {
            if (i > j) {
                return get(i, j).equals(scalar.zero()); //check that all entries below the diagonal are zero
            } else {
                return true; //entries on or above the diagonal can have arbitrary values
            }
        });
    }

    // checks if this matrix is lower triangular
    @Override
    public boolean isLowerTriangular() {
        
        // lower triangular is only defined here on square matrices
        //  see definition script part 1 definition 2.3
        if (!isSquare()) {
            return false;
        }

        return trueForEach((i,j) -> {
            if (i < j) {
                return get(i, j).equals(scalar.zero()); //check that all entries above the diagonal are zero
            } else {
                return true; //entries on or under the diagonal can have arbitrary values
            }
        });
    }

    @Override
    public String toString(){
        
        // special case: zero dimensions
        if (rows == 0 || cols == 0) {
            return "[ ]\n(" + rows + ", " + cols + ") Matrix";
        }
        
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 9 && i < rows - 1; i++) {
            
            for (int j = 0; j < 9 && j < cols -1; j++) {
                sb.append(String.format("%12s", get(i, j).toString()));
            }
            
            if (cols > 10) {
                sb.append(String.format("%12s", "\u2026"));
            }

            sb.append(String.format("%12s", get(i, cols-1).toString()));
            sb.append("\n");
        }
        
        if (rows > 10) {
            for(int j = 0; j < 10 && j < cols;j++) {
                sb.append(String.format("%12s", "\u22EE"));
            }
            sb.append("\n");
        }

        for (int j = 0; j < 9 && j < cols-1; j++) {
            sb.append(String.format("%12s", get(rows-1, j).toString()));
        }

        if (cols > 10) {
            sb.append(String.format("%12s", "\u2026"));
        }

        sb.append(String.format("%12s", get(rows-1, cols-1).toString()));
        
        sb.append("\n");
        sb.append("(");
        sb.append(rows);
        sb.append(", ");
        sb.append(cols);
        sb.append(") Matrix");

        return sb.toString();
    }

    @Override 
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Matrix)){
            return false;
        }

        Matrix<?> other = (Matrix<?>) o;

        //check dimensions (important for matrices with 0 dimension)
        if (this.rows() != other.rows() || this.cols() != other.cols()) {
            return false;
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!this.get(i,j).equals(other.get(i, j))) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public int hashCode(){
        return Objects.hash(rows,cols, entries);
    }

}
