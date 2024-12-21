package linalg;
import java.math.BigInteger;

public final class Rational implements Scalar<Rational>
{
    private  BigInteger n; // numerator
    private  BigInteger d; // denominator, d > 0

    @Override // from  Scalar
    public Rational add (Rational g)
    {
	return null;
    }

    @Override // from  Scalar
    public Rational negate ()
    {
	return null;
    }

    @Override // from  Scalar
    public Rational ZERO ()
    {
	return null;
    }

    @Override // from  Scalar
    public Rational multiply (Rational g)
    {
	return null;
    }

    @Override // from Scalar
    public Rational invert ()
    {
	return null;
    }

    @Override // from Scalar
    public Rational ONE ()
    {
	return null;
    }
  
    @Override // from Object
    public String toString ()
    {
	return "";
    }

    @Override // from Object
    public boolean equals (Object other)
    {
	if (!(other instanceof Rational)) return false;
	Rational r = (Rational)other;
	return n.equals (r.n) && d.equals (r.d);
    }
    
    @Override // from Scalar
    public Rational valueOf (double _d)
    {
	return null;
    }

    Rational (BigInteger _n, BigInteger _d)
    {
	Assert.notEqual (_d, BigInteger.ZERO);
	BigInteger g = _n.gcd (_d);
	if (_d.compareTo (BigInteger.ZERO) < 0) {
	    n = _n.negate().divide(g);
	    d = _d.negate().divide(g);
	} else {
	    n = _n.divide(g);
	    d = _d.divide(g);
	}
    }
}
