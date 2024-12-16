package linalg;

public interface Sequence<F extends Field<F>>
{
    int size();
    
    // get entry at index i=0..size()-1
    F get (int i);

    // set entry at index i to f
    void set (int i, F f);

    F getScalar();            // some element of F

     // s * t
    default F scalarProduct (Sequence<F> t)
    {
	Sequence<F> s = this;
	Dimensions.assertMatch (s.size(), t.size());
	F product = getScalar().zero();
	for (int i=0; i<size(); ++i) 
	    product = product.plus (s.get(i).times (t.get(i)));
	return product;
    }
}
