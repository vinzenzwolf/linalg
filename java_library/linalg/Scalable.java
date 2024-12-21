package linalg;

public interface Scalable<F extends Scalar<F>>
{
    // v = this

    F getScalar();            // some element of F 
    
    void scale (F lambda);    // v = v * lambda

    // default void setZero ()   // v = 0
    // {
    // 	// 0 = 0*v
    // 	multiply (getScalar().zero());
    // }
    // default void negate ()    // v = -v
    // {
    // 	// -v = (-1)*v
    // 	multiply (getScalar().one().negative());
    // }

    // default void divide (F lambda) // v = v / lambda
    // {
    // 	// v/lambda = (1/lambda)*v
    // 	multiply (lambda.inverse());
    // }
}
