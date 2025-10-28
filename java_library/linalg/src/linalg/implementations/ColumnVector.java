package linalg.implementations;

import linalg.interfaces.*;

public class ColumnVector<
    F extends Scalar<F>, 
    M extends AbstractMatrix<M,F>
> extends AbstractVector<ColumnVector<F, M>, F> {

    private final M A;          //matrix view 
    private final int col;      //column index
    

    public ColumnVector(M A, int col) {
        super(checkNotNull(A).rows(), checkNotNull(A).getScalar().zero());
        
        if (col < 0 || col >= A.cols()){
            throw new IndexOutOfBoundsException("Cannot construct a ColumnVector where the column-index is out of bounds");
        }
        
        this.A = A;
        this.col = col;
    }

   @Override
    public void set(int i, F x) {
        
        if (x == null) {
            throw new IllegalArgumentException("Not allowed to set an element in a vector to null");
        }
        
        A.set(i, col, x);
    }

    @Override
    public F get(int i) {
        return A.get(i, col);
    }

     // returns a copy of the row vector
    @Override
    public ColumnVector<F, M> copy() {
        return new ColumnVector<>(A, col);
    }

    /*
     * Block all immutable vector operations as a column vector is implemented as a view on a matrix. Only the inplace operations
     * are supported. One can still use the asVector() method to get a copy of the matrix column as vector, which supports all  
     * operations, but leave the original matrix unchanged. 
    */

    @Override
    protected ColumnVector<F,M> newInstance(int size, F zero) {
        throw new UnsupportedOperationException("Column vector doesn't support plus. Use instead plus_inplace() or asVector() to get a copy");
    }

    @Override
    public ColumnVector<F,M> plus(ColumnVector<F, M> other) {
        throw new UnsupportedOperationException("Column vector doesn't support inmutable plus. Use instead plus_inplace() or asVector() to get a copy");
    }

    @Override
    public ColumnVector<F,M> minus(ColumnVector<F, M> other) {
        throw new UnsupportedOperationException("Column vector doesn't support inmutable minus. Use instead minus_inplace() or asVector() to get a copy");
    }

    @Override
    public ColumnVector<F,M> times(F scalar) {
        throw new UnsupportedOperationException("Column vector doesn't support inmutable times. Use instead times_inplace() or asVector() to get a copy");
    }

    @Override
    public ColumnVector<F,M> negate() {
        throw new UnsupportedOperationException("Column vector doesn't support inmutable negate. Use instead negate_inplace() or asVector() to get a copy");
    }

    //returns a copy of the column as Vector
    public Vector<F> asVector() {

        Vector<F> copy = new Vector<>(scalar.zero(),size);

        forEach((i) -> copy.set(i, this.get(i)));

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
