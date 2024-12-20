package linalg;

public interface Scalable<F extends Scalar<F>>
{
    // v = this

    // some element of F 
    F getScalar();
    
    void multiply (F lambda); // v = v * lambda

    default void setZero ()   // v = 0
    {
	// 0 = 0*v
	multiply (getScalar().zero());
    }

    default void negate ()    // v = -v
    {
	// -v = (-1)*v
	multiply (getScalar().one().negative());
    }
}
