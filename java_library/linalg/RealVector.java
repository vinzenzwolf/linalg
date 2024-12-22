package linalg;

public class RealVector extends ArrayVector<Real>
{
    // zero vector
    public RealVector (int s)
    {
	super (Real.ZERO, s);
    }
    
    // vector from s values
    public RealVector (int s, double... values)
    {
	super (Real.ZERO, s, values);
    }
}
