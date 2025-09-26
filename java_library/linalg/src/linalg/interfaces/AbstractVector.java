package linalg.interfaces;

/*
 * An AbstractVector (the interface) should represent a mathematical vector over the field F.
 * V is the actual type of the implementation (a class) of the Vector, which ensures that 
 * operations return again the same type of Vector. 
 * 
 *  See: lecture notes (chapter 1)
*/

public interface AbstractVector<V extends AbstractVector<V,F>, F extends Scalar<F>> {
 
    // v == this

    // set i-th value of v to x
    void set(int i, F x);

    // return i-th value of v
    F get(int i);

    //return the size of v
    int size();

    // v = v+w
    V plus (V w);

    // v = v-w
    V minus(V w);

    // v = c * v
    V times(F c);

    // v = -v
    V negate();

}
