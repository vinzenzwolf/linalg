package linalg;

public class RationalVector extends ArrayVector<Rational>
{
    // zero vector
    public RationalVector (int s)
    {
	super (Rational.ZERO, s);
    }
    
    // vector from s values
    public RationalVector (int s, double... values)
    {
	super (Rational.ZERO, s, values);
    }
}
