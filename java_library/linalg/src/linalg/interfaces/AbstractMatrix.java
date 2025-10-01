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

    /*
     * Convenience methods
    */
    
    //apply a function to all (i,j)
    default void forEach (BiConsumer<Integer,Integer> action) {
	    for (int i=0; i<rows(); i++) {
            for (int j=0; j<cols(); j++) {
                action.accept(i, j);
            }
        }  
    }
    //apply a function to all rows i
    default void forEachRow(Consumer<Integer> action) {
    	for (int i=0; i<rows(); i++) {
            action.accept(i);
        }
    	    
    }

    //apply a function to all columns j
    default void forEachCol(Consumer<Integer> action) {
    	for (int i=0; i<cols(); i++) {
            action.accept(i);
        }
    }

}