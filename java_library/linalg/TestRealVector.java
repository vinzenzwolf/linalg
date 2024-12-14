package linalg;

public class TestRealVector
{
    public static void main(String[] args)
    {
	RealVector o =       new RealVector (3, 0.0, 0.0, 0.0);
	RealVector v =       new RealVector (3, 1.0, 2.0, 3.0);
	RealVector w =       new RealVector (3, 4.0, 5.0, 6.0);
	RealVector negw =    new RealVector (3, -4.0, -5.0, -6.0);
	RealVector sumvw =   new RealVector (3, 5.0, 7.0, 9.0);
	RealVector diff =    new RealVector (3, -3.0, -3.0, -3.0);
	RealVector halfv =   new RealVector (3, 0.5, 1.0, 1.5);
	RealVector twov =    new RealVector (3, 2.0, 4.0, 6.0);
	ScalarDouble half =  new ScalarDouble (0.5);
	ScalarDouble vw =    new ScalarDouble (32.0);
	
	assert sumvw.equals (v.plus (w));
	assert diff.equals (v.minus (w));
	assert halfv.equals (v.times (half));
	assert twov.equals (v.over (half));
	assert negw.equals (w.negative());
	assert o.equals (v.zero());
	assert vw.equals (v.scalarProduct(w));
	assert !sumvw.equals (v);
	assert v.size() == 3;

	System.out.println (v.plus(w).plus(o));
	System.out.println (v.plus(w));
    }
}
