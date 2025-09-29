package linalg.interfaces;

import java.util.function.Consumer;

/*
 * An AbstractVector (the interface) should represent a mathematical vector over the field F.
 * V is the actual type of the implementation (a class) of the Vector, which ensures that 
 * operations return again the same type of Vector. 
 * 
 *  See: lecture notes (chapter 1)
*/

public abstract class AbstractVector<V extends AbstractVector<V,F>, F extends Scalar<F>> {
 
    protected final int size;

    protected AbstractVector(int size) {
        
        
        this.size = size;
    }
    
    // v == this

    // set i-th value of v to x
    public abstract void set(int i, F x);

    // return i-th value of v
    public abstract F get(int i);

    // Factory-Method: create a new instance of a Vector
    protected abstract V newInstance(int size, F zero);

    //return the size of v
    public int size() {
        return size;
    }

    // v = v+w
    public V plus (V w) {
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        V result = newInstance(size, get(0).zero());
        
        forEach((i) -> result.set(i, this.get(i).plus(w.get(i))));

        return result;
    }

    // v = v-w
    public V minus(V w) {
        return plus(w.negate());
    }

    // v = c * v
    public V times(F c) {

        V result = newInstance(size, get(0).zero());
        forEach((i) -> result.set(i, this.get(i).times(c)));

        return result;
    }

    // v = -v
    public V negate() {

        V result = newInstance(size, get(0).zero());
        forEach((i) -> result.set(i, get(i).negate()));
        
        return result;
    }

    //convenience method iterate over elements in vector
    public void forEach(Consumer<Integer> action) {
        for(int i = 0; i < size(); i++) {
            action.accept(i);
        }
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof AbstractVector<?, ?>)) {
            return false;
        }

        AbstractVector<?, ?> other = (AbstractVector<?, ?>) o;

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
    public int hashCode() {
        int result = 1;
        
        for (int i = 0; i < size(); i++) {
            result = 31 * result + get(i).hashCode();
        }
        return result;
    }
    
}
