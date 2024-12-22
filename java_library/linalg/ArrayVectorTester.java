package linalg;

public class ArrayVectorTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	Vector<F> o =       new ArrayVector<F> (scalar, 3, 0.0, 0.0, 0.0);
	Vector<F> v =       new ArrayVector<F> (scalar, 3, 1.0, 2.0, 3.0);
	Vector<F> w =       new ArrayVector<F> (scalar, 3, 4.0, 5.0, 6.0);
	Vector<F> w2 =      new ArrayVector<F> (scalar, 3, 4.0, 5.0, 6.0);
	Vector<F> negw =    new ArrayVector<F> (scalar, 3, -4.0, -5.0, -6.0);
	Vector<F> sumvw =   new ArrayVector<F> (scalar, 3, 5.0, 7.0, 9.0);
	Vector<F> diff =    new ArrayVector<F> (scalar, 3, -3.0, -3.0, -3.0);
	Vector<F> halfv =   new ArrayVector<F> (scalar, 3, 0.5, 1.0, 1.5);
	Vector<F> twov =    new ArrayVector<F> (scalar, 3, 2.0, 4.0, 6.0);
	F half =  scalar.valueOf (0.5);
	F vw =    scalar.valueOf (32.0);
	
	Assert.equal (sumvw, v.plus (w));
	Assert.equal (diff, v.minus (w));
	w2 = w2.negative();
	System.out.println (w2); 
	System.out.println (w.negative());
	System.out.println (v.minus(w));
	Assert.equal (halfv, v.times (half));
	Assert.equal (twov, v.over (half));
	Assert.equal (negw, w.negative());
	Assert.equal (o, v.zero());
	Assert.equal (vw, v.scalarProduct(w));
	Assert.notEqual (sumvw, v);
	Assert.equal (v.size(), 3);

	System.out.println (v.plus(w).plus(o));
	System.out.println (v.plus(w));
    }

    public ArrayVectorTester (F f)
    {
	scalar = f;
    }
}
