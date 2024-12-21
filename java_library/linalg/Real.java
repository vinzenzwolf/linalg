package linalg;

public class Real implements Scalar<Real>
{
    private final double d;

    @Override // from  Scalar
    public Real add (Real D)
    {
	return new Real (d+D.d);
    }

    @Override // from  Scalar
    public Real negate ()
    {
	return new Real (-d);
    }

    @Override // from  Scalar
    public Real ZERO ()
    {
	return new Real (0.0);
    }

    @Override // from  Scalar
    public Real multiply (Real D)
    {
	return new Real (d*D.d);
    }

    @Override // from Scalar
    public Real invert ()
    {
	return new Real (1.0/d);
    }

    @Override // from Scalar
    public Real ONE ()
    {
	return new Real (1.0);
    }
  
    @Override // from Object
    public String toString ()
    {
	return String.valueOf (d);
    }

    @Override // from Object
    public boolean equals (Object other)
    {
	if (!(other instanceof Real)) return false;
	return d == ((Real)other).d;
    }
    
    @Override // from Scalar
    public Real valueOf (double _d)
    {
	return new Real (_d);
    }

    Real (double _d)
    {
	d = _d;
    }
}
