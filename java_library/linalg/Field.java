package linalg;
    
// By implementing Field<F>, F becomes an algebraic field whose 
// elements can be tested for equality and constructed from double 
public interface Field<F> extends AdditiveGroup<F>, MultiplicativeGroup<F>
{
    // f = this
    boolean isEqualTo (F g); // f==g?
    F valueOf (double d);    // d
}
