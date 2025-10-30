package linalg.interfaces;

import java.util.function.Consumer;

/*
 * An AbstractVector should represent a mathematical vector over the field F.
 * V is the actual type of the implementation (a class) of the Vector, which ensures that 
 * operations return again the same type of Vector. All methods (wich aren't declared as *_inplace)
 * return a new Vector (result). 
*/

public abstract class AbstractVector<V extends AbstractVector<V,F>, F extends Scalar<F>> {
 
    //dimension of the vector
    protected final int size; 
    
    //used to return the right scalar for scalarProduct()
    protected final F scalar; 

    protected AbstractVector(int size, F scalar) {
        
        if (size < 0) {
            throw new IllegalArgumentException("Size has to be non-negative");
        }

        if (scalar == null){
            throw new IllegalArgumentException("scalar is not allowed to be null.");
        }
        
        this.size = size;
        this.scalar = scalar.zero();
    }
    
    // v == this

    // set i-th value of v to x
    public abstract void set(int i, F x);

    // return i-th value of v
    public abstract F get(int i);

    // return a copy of the current vector
    public abstract V copy();

    // factory-method: create a new instance of a Vector
    protected abstract V newInstance(int size, F zero);

    //return the size of v
    public int size() {
        return size;
    }

    // result = v + w 
    public V plus (V w) {
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        V result = newInstance(size, scalar.zero());
        
        forEach((i) -> result.set(i, this.get(i).plus(w.get(i))));

        return result;
    }

    // v = v + w
    public void plus_inplace(V w) {
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        forEach((i) -> this.set(i, this.get(i).plus(w.get(i))));
    }

    // result = v - w
    public V minus(V w) {
        return plus(w.negate());
    }

    // v = v - w
    public void minus_inplace(V w) {
        plus_inplace(w.negate());
    }
    
    // v = v - c*w     (convencience method used in gauss elimination)
    public void minus_inplace (F c, V w) {
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        forEach((i) -> this.set(i, this.get(i).minus(w.get(i).times(c))));
    }

    // result = c * v
    public V times(F c) {
        V result = newInstance(size, scalar.zero());
        
        forEach((i) -> result.set(i, this.get(i).times(c)));

        return result;
    }

    // v = c * v
    public void times_inplace(F c) {
        forEach((i) -> this.set(i, this.get(i).times(c)));
    }

    // result = -v
    public V negate() {

        V result = newInstance(size, scalar.zero());
        forEach((i) -> result.set(i, get(i).negate()));
        
        return result;
    }

    // result = v*w
    public F scalarProduct(AbstractVector<?,F> w) {
        if (this.size != w.size) {
            throw new IllegalArgumentException("Dimensions of the two vectors don't match");
        }

        F result = scalar.zero();

        for(int i = 0; i < size; i++) {
            result = result.plus(this.get(i).times(w.get(i)));
        }

        return result;
    }

    // returns the euclidean norm of the vector as (approximate) double value
    public double euclideanNorm(){
        double norm = 0.0;

        for (int i = 0; i < size(); i++) {
              norm += get(i).getValue() * get(i).getValue();
        }

        return Math.sqrt(norm);
    }

    // convenience method iterate over elements in vector
    public void forEach(Consumer<Integer> action) {
        for(int i = 0; i < size(); i++) {
            action.accept(i);
        }
    }
    
    // convenience function which checks is a vector is the zero vector
    public boolean isZero(){
        
        for (int i = 0; i < size; i++) {

            if (!get(i).equals(scalar.zero())) {
                return false;
            }
        }

        return true;
    }

    //getter method for the scalar type of the vector
    public F getScalar(){
        return scalar;
    }

    // swap i1-th element with i2-th element in vector 
    public void exchangeRows(int i1, int i2) {
        F temp = get(i1);
        set(i1, get(i2));
        set(i2, temp);
    }

    @Override
    public String toString(){
        
        if (size == 0) {
            return "[]";
        }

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

        //two AbstractVectors can be equal even when its not the same type of vector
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
