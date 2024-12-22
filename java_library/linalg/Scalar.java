package linalg;
    
// By implementing Scalar<F>, F becomes an algebraic field whose 
// elements can be constructed from double 
public interface Scalar<F>
{
    // f = this
    F add (F g);            // f+g
    F negate ();            // -f
    F zero();               // 0

    F multiply (F g);       // f*g
    F invert();             // 1/f
    F one();                // 1

    F valueOf (double d);    // d
}
