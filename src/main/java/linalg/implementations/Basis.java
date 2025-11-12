package linalg.implementations;

import java.util.ArrayList;
import java.util.List;
import linalg.interfaces.Scalar;

/* 
 * Represents a basis of a vector space over a scalar field.
 * The basis is immutable.
 */
public class Basis<F extends Scalar<F>> {
    
    private final List<Vector<F>> basis;

    // constructor of the basis -> takes a list of vectors
    public Basis(List<Vector<F>> basis) {

        if (basis == null) {
            throw new IllegalArgumentException("Cannot initialize with null");
        }
        
        this.basis = new ArrayList<>(basis);
    }

    // get an element of the basis
    public Vector<F> get(int i) {
        return new Vector<>(basis.get(i));
    }

    // return the size of the basis
    public int size() {
        return basis.size();
    }

    // get it back as list for convenience
    public List<Vector<F>> asList() {
        return new ArrayList<>(basis);
    }

    // prints the basis nicely formatted
    @Override
    public String toString(){
        
        if (basis.isEmpty()) {
            return "{ }";
        }
        
        StringBuilder sb = new StringBuilder();

        sb.append("{ ");

        for (int i = 0; i < basis.size() - 1; i++){
            sb.append(basis.get(i));
            sb.append(",  ");
        }

        sb.append(basis.get(basis.size() - 1));
        sb.append(" }");

        return sb.toString();
    }

}
