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

public class Vector<F extends Scalar<F>> extends AbstractVector<Vector<F>,F> {
    
    private final List<F> entries;

    public Vector(F scalar, int size) {
        
        super(size);
        entries = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            entries.add(scalar);
        }
    }

    public Vector(F[] vector_as_array) {
        
        super(vector_as_array.length);
        
        if (vector_as_array.length == 0) {
            throw new IllegalArgumentException("Dimension of vector must be at least 1");
        }

        entries = new ArrayList<>(Arrays.asList(vector_as_array));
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
    public Vector<F> newInstance(int size, F zero) {

        Vector<F> newVector = new Vector<>(zero.zero(),size);
        return newVector;
    }

}
