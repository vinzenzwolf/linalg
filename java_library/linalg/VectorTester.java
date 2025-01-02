package linalg;

public class VectorTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	Vector<F> o =       new Vector<F> (scalar, 3, 0.0, 0.0, 0.0);
	Vector<F> v =       new Vector<F> (scalar, 3, 1.0, 2.0, 3.0);
	Vector<F> w =       new Vector<F> (scalar, 3, 4.0, 5.0, 6.0);
	Vector<F> w2 =      new Vector<F> (scalar, 3, 4.0, 5.0, 6.0);
	Vector<F> negw =    new Vector<F> (scalar, 3, -4.0, -5.0, -6.0);
	Vector<F> sumvw =   new Vector<F> (scalar, 3, 5.0, 7.0, 9.0);
	Vector<F> diff =    new Vector<F> (scalar, 3, -3.0, -3.0, -3.0);
	Vector<F> halfv =   new Vector<F> (scalar, 3, 0.5, 1.0, 1.5);
	Vector<F> twov =    new Vector<F> (scalar, 3, 2.0, 4.0, 6.0);
	F half =  scalar.valueOf (0.5);
	F vw =    scalar.valueOf (32.0);
	
	assert sumvw.equals (v.plus (w));
	assert diff.equals (v.minus (w));
	w2 = w2.negative();
	System.out.println (w2); 
	System.out.println (w.negative());
	System.out.println (v.minus(w));
	assert halfv.equals (v.times (half));
	assert twov.equals (v.dividedBy (half));
	assert negw.equals (w.negative());
	assert o.equals (v.zero());
	assert vw.equals (v.scalarProduct(w));
	assert !(sumvw.equals (v));
	assert v.size() == 3;

	System.out.println (v.plus(w).plus(o));
	System.out.println (v.plus(w));
    }

    public VectorTester (F f)
    {
	scalar = f;
    }
}
