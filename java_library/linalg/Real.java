package linalg;

public final class Real implements Scalar<Real>
{
    private final double d;

    public static Real ZERO = new Real (0.0);
    public static Real ONE = new Real (1.0);

    @Override // from  Scalar
    public Real plus (Real r)
    {
	return new Real (d+r.d);
    }

    @Override // from  Scalar
    public Real negative ()
    {
	return new Real (-d);
    }

    @Override // from  Scalar
    public Real zero ()
    {
	return ZERO;
    }

    @Override // from  Scalar
    public Real times (Real r)
    {
	return new Real (d*r.d);
    }

    @Override // from Scalar
    public Real inverse ()
    {
	return new Real (1.0/d);
    }

    @Override // from Scalar
    public Real one ()
    {
	return ONE;
    }
  
    @Override // from Object
    public String toString ()
    {
	return String.valueOf (d);
    }

    @Override // from Scalar
    public boolean equals (Object other)
    {
	if (!(other instanceof Real)) return false;
	Real r = (Real)other;
	return d == r.d;
    }
    
    @Override // from Scalar
    public Real valueOf (double x)
    {
	return new Real (x);
    }

    @Override // from Scalar
    public double doubleValue ()
    {
	return d;
    }

    Real (double x)
    {
	d = x;
    }
}
