package linalg;

public final class Real implements Scalar<Real>
{
    private final double d;

    @Override // from  Scalar
    public Real plus (Real D)
    {
	return new Real (d+D.d);
    }

    @Override // from  Scalar
    public Real negative ()
    {
	return new Real (-d);
    }

    @Override // from  Scalar
    public Real zero ()
    {
	return new Real (0.0);
    }

    @Override // from  Scalar
    public Real times (Real D)
    {
	return new Real (d*D.d);
    }

    @Override // from Scalar
    public Real inverse ()
    {
	return new Real (1.0/d);
    }

    @Override // from Scalar
    public Real one ()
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
