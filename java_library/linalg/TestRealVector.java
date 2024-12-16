package linalg;

public class TestRealVector
{
    public static void main(String[] args)
    {
	RealVector o =       new RealVector (3, 0.0, 0.0, 0.0);
	RealVector v =       new RealVector (3, 1.0, 2.0, 3.0);
	RealVector w =       new RealVector (3, 4.0, 5.0, 6.0);
	RealVector w2 =       new RealVector (3, 4.0, 5.0, 6.0);
	RealVector negw =    new RealVector (3, -4.0, -5.0, -6.0);
	RealVector sumvw =   new RealVector (3, 5.0, 7.0, 9.0);
	RealVector diff =    new RealVector (3, -3.0, -3.0, -3.0);
	RealVector halfv =   new RealVector (3, 0.5, 1.0, 1.5);
	RealVector twov =    new RealVector (3, 2.0, 4.0, 6.0);
	Real half =  new Real (0.5);
	Real vw =    new Real (32.0);
	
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
}
