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

    public Vector(F scalar, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Dimension of vector must be at least 1");
        }
        
        entries = new ArrayList<>(length);

        for (int i = 0; i < length; i++) {
            entries.add(scalar);
        }

        this.size = length;
    }

    public Vector(F[] vector_as_array) {
        if (vector_as_array.length == 0) {
            throw new IllegalArgumentException("Dimension of vector must be at least 1");
        }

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
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        Vector<F> result = new Vector<>(get(0).zero(),this.size);
        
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
        
        Vector<F> result = new Vector<>(get(0).zero(), this.size);

        for (int i=0; i<size; i++){
	        result.set(i, c.times(this.get(i)));
        }

        return result;
    }

    @Override
    public Vector<F> negate(){
        Vector<F> result = new Vector<>(get(0).zero(),this.size);

        for (int i=0; i<size; i++){
	        result.set(i, this.get(i).negate());
        }

        return result;
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public boolean equals(Object o) {
        
        if(this == o) {
            return true;
        }
        
        if (!(o instanceof Vector)) {
            return false;
        }

        Vector<?> other = (Vector<?>) o;

        if (this.size() != other.size()) {
            return false;
        }

        for (int i = 0; i < size; i++) {
            if (!this.get(i).equals(other.get(i))) {
                return false;
            }
        }
        
        return true;
    }

    @Override
    public int hashCode(){
        return entries.hashCode();
    }

    @Override
    public String toString(){
        
        StringBuilder sb = new StringBuilder();

        sb.append("[");

        for (int i = 0; i < 9 && i < size - 1; i++) {
            sb.append(get(i).toString());
            sb.append(", ");
        }
        
        if (size > 10) {
            sb.append(" ... , ");
        }

        sb.append(get(size-1).toString());
        sb.append("]");
        
        return sb.toString();
    }
}
