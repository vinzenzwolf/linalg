package linalg;

public interface Scalable<F extends Scalar<F>>
{
    // some element of Fx
    F getScalar();            
    
    // v = this

    // v = lambda * v
    void scale (F lambda);   

    // v = 0
    default void setZero () 
    {
    	// 0 = 0*v
    	scale (getScalar().zero());
    }
}
