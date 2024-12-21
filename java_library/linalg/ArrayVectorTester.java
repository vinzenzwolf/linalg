package linalg;

public class ArrayVectorTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	CoordinateVector<F> o =       new ArrayVector<F> (scalar, 3, 0.0, 0.0, 0.0);
	CoordinateVector<F> v =       new ArrayVector<F> (scalar, 3, 1.0, 2.0, 3.0);
	CoordinateVector<F> w =       new ArrayVector<F> (scalar, 3, 4.0, 5.0, 6.0);
	CoordinateVector<F> w2 =      new ArrayVector<F> (scalar, 3, 4.0, 5.0, 6.0);
	CoordinateVector<F> negw =    new ArrayVector<F> (scalar, 3, -4.0, -5.0, -6.0);
	CoordinateVector<F> sumvw =   new ArrayVector<F> (scalar, 3, 5.0, 7.0, 9.0);
	CoordinateVector<F> diff =    new ArrayVector<F> (scalar, 3, -3.0, -3.0, -3.0);
	CoordinateVector<F> halfv =   new ArrayVector<F> (scalar, 3, 0.5, 1.0, 1.5);
	CoordinateVector<F> twov =    new ArrayVector<F> (scalar, 3, 2.0, 4.0, 6.0);
	F half =  scalar.valueOf (0.5);
	F vw =    scalar.valueOf (32.0);
	
	Assert.equal (sumvw, v.add (w));
	Assert.equal (diff, v.subtract (w));
	w2 = w2.negate();
	System.out.println (w2); 
	System.out.println (w.negate());
	System.out.println (v.subtract(w));
	Assert.equal (halfv, v.multiply (half));
	Assert.equal (twov, v.over (half));
	Assert.equal (negw, w.negate());
	Assert.equal (o, v.ZERO());
	Assert.equal (vw, v.scalarProduct(w));
	Assert.notEqual (sumvw, v);
	Assert.equal (v.size(), 3);

	System.out.println (v.add(w).add(o));
	System.out.println (v.add(w));
    }

    public ArrayVectorTester (F f)
    {
	scalar = f;
    }
}
