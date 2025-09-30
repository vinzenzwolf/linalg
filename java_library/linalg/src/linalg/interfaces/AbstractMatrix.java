package linalg.interfaces;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public interface AbstractMatrix<M extends AbstractMatrix<M, F>, F extends Scalar<F>> {

    int rows(); // gettermethod for M
    int cols(); // gettermethod for N

    F get(int i, int j);
    void set(int i, int j, F value);

    M plus(M other);    // A + B
    M minus(M other);   // A - B
    M times(M other);   // A * B
    AbstractVector<?,F> times(AbstractVector<?,F> v);   // A * v
    M scalarMultiply(F c);  // λ * A
    M transpose();  // A^T
    M zero();   // zeromatrix of the same dimension
    M identity();   // identitymatrix of the same dimension

    // convenience methods
    default void forEach (BiConsumer<Integer,Integer> action) {
	    for (int i=0; i<rows(); i++) {
            for (int j=0; j<cols(); j++) {
                action.accept(i, j);
            }
        }  
    }
    
    default void forEachRow(Consumer<Integer> action) {
    	for (int i=0; i<rows(); i++) {
            action.accept(i);
        }
    	    
    }

    default void forEachCol(Consumer<Integer> action) {
    	for (int i=0; i<cols(); i++) {
            action.accept(i);
        }
    }

}