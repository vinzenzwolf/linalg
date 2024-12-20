package linalg;
    
// By implementing Field<F>, F becomes an algebraic field whose 
// elements can be constructed from double 
public interface Scalar<F>
{
    // f = this
    F plus (F g);             // f+g
    F negative ();            // -f
    F zero();                 // 0

    F times (F g);            // f*g
    F inverse();              // 1/f
    F one ();                 // 1

    F valueOf (double d);    // d
}
