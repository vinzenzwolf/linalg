package linalg;

public interface RowVector<F extends Field<F>> extends Matrix<F>
{
    default public F times (ColumnVector<F> w)
    {
	RowVector<F> v = this;
	Dimensions.assertMatch (v.size(), w.size());
	F product = getScalar().zero();
	for (int i=0; i<size(); ++i) 
	    product = product.plus (v.get(i).times (w.get(i)));
	return product;
    }
}
