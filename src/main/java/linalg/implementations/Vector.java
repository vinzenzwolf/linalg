package linalg.implementations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import linalg.interfaces.*;

/*
 * A Vector (class) implements the AbstractVector where the elements are stored in an ArrayList. 
 * Note that this is only one out of many possible ways to define an AbstractVector!
 * This class builds immutable objects.
*/

public class Vector<F extends Scalar<F>> extends AbstractVector<Vector<F>,F> {
    
    private final List<F> entries;

    public Vector(F scalar, int size) {
        
        super(size, scalar);
        entries = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            entries.add(scalar);
        }
    }

    public Vector(F scalar, F[] vector_as_array) {
        super(vector_as_array.length, scalar);
        entries = new ArrayList<>(Arrays.asList(vector_as_array));
    }

    // copies an already existing (abstract) Vector w
    public Vector(AbstractVector<?,F> w) {
       super(w.size(), w.getScalar().zero());
       
       entries = new ArrayList<>(w.size());
       
       forEach((i) -> entries.add(i, w.get(i)));
    }

    // convenience method to create a vector out of double values
    public Vector (F scalar, double ... values) {
        super(values.length, scalar);

        entries = new ArrayList<>(values.length);
        forEach((i) -> entries.add(scalar.valueOf(values[i])));
    }

    @Override
    public void set(int i, F x) {
        
        if (x == null) {
            throw new IllegalArgumentException("Not allowed to set an element in a vector to null");
        }
        
        entries.set(i, x);
    }

    @Override
    public F get(int i) {
        return entries.get(i);
    }

    @Override
    public Vector<F> copy() {
        return new Vector<>(this);
    }

    @Override
    public Vector<F> newInstance(int size, F zero) {
        return new Vector<>(zero.zero(),size);
    }

}
