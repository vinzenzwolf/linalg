package linalg;

public class Real implements Scalar<Real>
{
    double d;

    @Override // from AdditiveGroup
    public Real plus (Real D)
    {
	return new Real (d+D.d);
    }

    @Override // from AdditiveGroup
    public Real negative ()
    {
	return new Real (-d);
    }

    @Override // from AdditiveGroup
    public Real zero ()
    {
	return new Real (0.0);
    }

    @Override // from  MultiplicativeGroup
    public Real times (Real D)
    {
	return new Real (d*D.d);
    }

    @Override // from MultiplicativeGroup
    public Real inverse ()
    {
	return new Real (1.0/d);
    }

    @Override // from MultiplicativeGroup
    public Real one ()
    {
	return new Real (1.0);
    }
  
    @Override // from Object
    public String toString ()
    {
	return String.valueOf (d);
    }

    @Override // from Field
    public boolean isEqualTo (Real other)
    {
	return d == other.d;
    }

    @Override // from Field
    public Real valueOf (double _d)
    {
	return new Real (_d);
    }

    Real (double _d)
    {
	d = _d;
    }
}
