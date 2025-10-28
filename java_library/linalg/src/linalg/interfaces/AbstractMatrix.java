package linalg.interfaces;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import linalg.implementations.*;

public interface AbstractMatrix<M extends AbstractMatrix<M, F>, F extends Scalar<F>> {

    /*
     * A (MxN-Matrix)
    */
    
    int rows();                                // gettermethod for M
    int cols();                                // gettermethod for N

    F get(int i, int j);                       // access the element (i,j)
    void set(int i, int j, F value);           // set the element (i,j) to a specific value

    F getScalar();                             // access the field type of the matrix

    void exchangeRows(int i1, int i2);         // swap the i1-th row with the i2-th row

    M copy();                                  // returns a copy of A

    /*
     * Immutable operations
    */

    M plus(M B);                               // result = A + B
    M minus(M B);                              // result = A - B
    M times(M B);                              // result = A x B
    Vector<F> times(AbstractVector<?,F> v);    // result = A x v
    M scalarMultiply(F c);                     // result = c * A
    RowVector<F,M> getRow(int i);              // returns row-view of i-th row (behaves similar to a vector)
    ColumnVector<F,M> getColumn(int j);        // returns column-view of j-th column (behaves similar to a vector)
    M transpose();                             // result = A^T
    M identity();                              // returns the identity matrix of the same size (if A is a square matrix)
    M inverse();                               // returns the inverse of A (if A is square and regular), otherwise throws an exception
    
    /*
     * Check Properties of a Matrix
    */

    boolean isSquare();                        // checks if this matrix is square 
    boolean isSymmetric();                     // checks if this matrix is symmetric 
    boolean isDiagonal();                      // checks if this matrix is diagonal 
    boolean isUpperTriangular();               // checks if this matrix is upper triangular 
    boolean isLowerTriangular();               // checks if this matrix is lower triangular 


    /*
     * Convenience methods
    */
    
    //apply a consumer-function to all (i,j)
    default void forEach (BiConsumer<Integer,Integer> action) {
	    for (int i=0; i<rows(); i++) {
            for (int j=0; j<cols(); j++) {
                action.accept(i, j);
            }
        }  
    }
    //apply a consumer-function to all rows i
    default void forEachRow(Consumer<Integer> action) {
    	for (int i=0; i<rows(); i++) {
            action.accept(i);
        }
    	    
    }

    //apply a consumer-function to all columns j
    default void forEachCol(Consumer<Integer> action) {
    	for (int i=0; i<cols(); i++) {
            action.accept(i);
        }
    }

    /*
     * Check a Predicate for all entries
    */

    @FunctionalInterface
    public interface Predicate {
        boolean test(int i, int j);
    } 

    default boolean trueForEach(Predicate p) {
        for(int i = 0; i < rows(); i++) {
            for (int j = 0; j < cols(); j++) {
                if (!p.test(i,j)) {
                    return false;
                }
            }
        }

        return true;
    }

}