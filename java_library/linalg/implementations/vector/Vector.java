package linalg.implementations.vector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import linalg.interfaces.AbstractVector;
import linalg.interfaces.Scalar;

/*
 * A Vector (class) implements the AbstractVector where the elements are stored in an ArrayList. 
 * Note that this is only one out of many possible ways to define an AbstractVector!
 * This class builds immutable objects.
*/

public class Vector<F extends Scalar<F>> implements AbstractVector<Vector<F>,F> {
    
    private final List<F> entries;
    private final int size;

    public Vector(int length) {
        entries = new ArrayList<>(length);
        this.size = length;
    }

    public Vector(F[] vector_as_array) {
        entries = new ArrayList<>(Arrays.asList(vector_as_array));
        this.size = vector_as_array.length;
    }

    @Override
    public void set(int i, F x) {
        entries.set(i, x);
    }

    @Override
    public F get(int i) {
        return entries.get(i);
    }

    @Override
    public Vector<F> plus(Vector<F> w) {
        assert this.size == w.size;

        Vector<F> result = new Vector<>(this.size);
        
        for (int i=0; i<size; ++i){
	        result.set(i, this.get(i).plus(w.get(i)));
        }

        return result;
    }

    @Override
    public Vector<F> minus(Vector<F> w) {
        return plus(w.negate());
    }

    @Override
    public Vector<F> times(F c) {
        
        Vector<F> result = new Vector<>(this.size);

        for (int i=0; i<size; i++){
	        result.set(i, c.times(this.get(i)));
        }

        return result;
    }

    @Override
    public Vector<F> negate(){
        Vector<F> result = new Vector<>(this.size);

        for (int i=0; i<size; i++){
	        result.set(i, this.get(i).negate());
        }

        return result;
    }

}
