package linalg;

public interface LinearTransformation
    <T extends LinearTransformation<T,V,F>,
	       V extends AbstractVector<V,F>,
			 F extends Scalar<F>>
    extends AbstractVector<T,F>
{
    // t = this
    
    // apply transformation x -> t(x)
    V transform (V x);
    
    // construct transformation x -> t(s(x))
    T compose (T s);
}
