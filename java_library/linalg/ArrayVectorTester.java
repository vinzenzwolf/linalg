package linalg;

public class ArrayVectorTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	ArrayVector<F> o =       new ArrayVector<F> (scalar, 3, 0.0, 0.0, 0.0);
	ArrayVector<F> v =       new ArrayVector<F> (scalar, 3, 1.0, 2.0, 3.0);
	ArrayVector<F> w =       new ArrayVector<F> (scalar,3, 4.0, 5.0, 6.0);
	ArrayVector<F> w2 =      new ArrayVector<F> (scalar,3, 4.0, 5.0, 6.0);
	ArrayVector<F> negw =    new ArrayVector<F> (scalar,3, -4.0, -5.0, -6.0);
	ArrayVector<F> sumvw =   new ArrayVector<F> (scalar,3, 5.0, 7.0, 9.0);
	ArrayVector<F> diff =    new ArrayVector<F> (scalar,3, -3.0, -3.0, -3.0);
	ArrayVector<F> halfv =   new ArrayVector<F> (scalar,3, 0.5, 1.0, 1.5);
	ArrayVector<F> twov =    new ArrayVector<F> (scalar,3, 2.0, 4.0, 6.0);
	F half =  scalar.valueOf (0.5);
	F vw =    scalar.valueOf (32.0);
	
	assert sumvw.isEqualTo (v.plus (w));
	assert diff.isEqualTo (v.minus (w));
	w2.negate();
	System.out.println (w2); 
	System.out.println (w.negative());
	System.out.println (v.minus(w));
	assert halfv.isEqualTo (v.times (half));
	assert twov.isEqualTo (v.over (half));
	assert negw.isEqualTo (w.negative());
	assert o.isEqualTo (v.zero());
	assert vw.isEqualTo (v.scalarProduct(w));
	assert !sumvw.isEqualTo (v);
	assert v.size() == 3;

	System.out.println (v.plus(w).plus(o));
	System.out.println (v.plus(w));
    }

    public ArrayVectorTester (F f)
    {
	scalar = f;
    }
}
