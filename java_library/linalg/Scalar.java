package linalg;
    
// By implementing Scalar<F>, F becomes an algebraic field
public interface Scalar<F>
{
    // f = this

    // f+g
    F plus (F g);

    // -f
    F negative ();

    // 0
    F zero();              

    // f*g
    F times (F g);

     // 1/f
    F inverse();

    // 1
    F one();               

    // d
    F valueOf (double d);

    // f
    double doubleValue();   
}
