package linalg;
    
// By implementing Scalar<F>, F becomes an algebraic field
public interface Scalar<F>
{
    // f = this

    // f+g
    F add (F g);

    // -f
    F negate ();

    // 0
    F zero();              

    // f*g
    F multiply (F g);

     // 1/f
    F invert();

    // 1
    F one();               

    // d
    F valueOf (double d);

    // f
    double doubleValue();   
}
