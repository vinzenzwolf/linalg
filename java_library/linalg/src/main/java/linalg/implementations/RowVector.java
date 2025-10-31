package linalg.implementations;

import linalg.interfaces.*;

public class RowVector<
    F extends Scalar<F>, 
    M extends AbstractMatrix<M,F>
> extends AbstractVector<RowVector<F,M>, F> {

    private final M A;          //matrix view 
    private final int row;      //row index
    
    public RowVector(M A, int row) {
        super(checkNotNull(A).cols(), checkNotNull(A).getScalar().zero());
        
        if (row < 0 || row >= A.rows()){
            throw new IndexOutOfBoundsException("Cannot construct a RowVector where the row-index is out of bounds");
        }
        
        this.A = A;
        this.row = row;
    }

   @Override
    public void set(int j, F x) {
        
        if (x == null) {
            throw new IllegalArgumentException("Not allowed to set an element in a vector to null");
        }
        
        A.set(row, j, x);
    }

    @Override
    public F get(int j) {
        return A.get(row, j);
    }

    // returns a copy of the row vector
    @Override
    public RowVector<F, M> copy() {
        return new RowVector<>(A, row);
    }

    /*
     * Block all immutable vector operations as a row vector is implemented as a view on a matrix. Only the inplace operations
     * are supported. One can still use the asVector() method to get a copy of the matrix row as vector, which supports all  
     * operations, but leave the original matrix unchanged. 
    */

    @Override
    protected RowVector<F,M> newInstance(int size, F zero) {
        throw new UnsupportedOperationException("Row vector doesn't support plus. Use instead plus_inplace() or asVector() to get a copy");
    }

    @Override
    public RowVector<F,M> plus(RowVector<F, M> other) {
        throw new UnsupportedOperationException("Row vector doesn't support inmutable plus. Use instead plus_inplace() or asVector() to get a copy");
    }

    @Override
    public RowVector<F,M> minus(RowVector<F, M> other) {
        throw new UnsupportedOperationException("Row vector doesn't support inmutable minus. Use instead minus_inplace() or asVector() to get a copy");
    }

    @Override
    public RowVector<F,M> times(F scalar) {
        throw new UnsupportedOperationException("Row vector doesn't support inmutable times. Use instead times_inplace() or asVector() to get a copy");
    }

    @Override
    public RowVector<F,M> negate() {
        throw new UnsupportedOperationException("Row vector doesn't support inmutable negate. Use instead negate_inplace() or asVector() to get a copy");
    }

    //returns a copy of the row as Vector
    public Vector<F> asVector() {

        Vector<F> copy = new Vector<>(scalar.zero(),size);

        forEach((j) -> copy.set(j, this.get(j)));

        return copy;
    }
    
    // null checker for Matrix in constructor 
    private static <T> T checkNotNull(T obj) {
        if (obj == null){
            throw new IllegalArgumentException("Matrix A must not be null");
        }
        return obj;
    }

}

