package linalg;
import java.math.BigInteger;

public final class Rational implements Scalar<Rational>
{
    private  BigInteger n; // numerator
    private  BigInteger d; // denominator, d > 0

    public static Rational ZERO
	= new Rational (BigInteger.ZERO, BigInteger.ONE);
    public static Rational ONE
	= new Rational (BigInteger.ONE, BigInteger.ONE);

    @Override // from  Scalar
    public Rational plus (Rational r)
    {
	return new Rational (n.multiply(r.d).add (d.multiply(r.n)),
			     d.multiply(r.d));
    }

    @Override // from  Scalar
    public Rational negative ()
    {
	return new Rational (n.negate(), d);
    }

    @Override // from  Scalar
    public Rational zero ()
    {
	return ZERO;
    }

    @Override // from  Scalar
    public Rational times (Rational r)
    {
	return new Rational (n.multiply(r.n), d.multiply(r.d));
    }

    @Override // from Scalar
    public Rational inverse ()
    {
	return new Rational (d, n);
    }

    @Override // from Scalar
    public Rational one ()
    {
	return ONE;
    }
  
    @Override // from Object
    public String toString ()
    {
	if (d.equals (BigInteger.ONE))
	    return n.toString();
	else {
	    return n.toString() + "/" + d.toString();
	}
    }

    @Override // from Object
    public boolean equals (Object other)
    {
	if (!(other instanceof Rational)) return false;
	Rational r = (Rational)other;
	return n.equals (r.n) && d.equals (r.d);
    }
  
    @Override // from Scalar
    public Rational valueOf (double x)
    {
	return new Rational (x);
    }

    @Override // from Scalar
    public double doubleValue ()
    {
	return n.doubleValue() / d.doubleValue();
    }

    private void normalize ()
    {
	if (d.compareTo (BigInteger.ZERO) < 0) {
	    n = n.negate();
	    d = d.negate();
	}
	BigInteger g = n.gcd (d);
	n = n.divide(g);
	d = d.divide(g);
    }

    Rational (BigInteger _n, BigInteger _d)
    {
	Arguments.assertPrecondition (!_d.equals(BigInteger.ZERO));
	n = _n;
	d = _d;
	normalize();
    }

    static private double l = (1L << 53);   // 2^53
    static private double p = (1L << 10);   // 2^10
    static private double u = l*p;          // 2^63
    
    Rational (double x)
    {
	if (x == 0.0) {
	    n = BigInteger.ZERO;
	    d = BigInteger.ONE;
	    return;
	} 
	// write abs(x) as m*2^e, with 2^53 <= m < 2^63;
	// then m is an integer and fits into a long
	boolean negative = (x < 0.0);
	double m = negative ? -x : x;
	int e = 0;
	while (m < l) {   // < 2^53 ?
	    m *= p; e -= 10; // m *= 2^10
	}
	while (m >= u) {  // >= 2^63 ?
	    m /= p; e += 10; // m /= 2^10
	}
	assert m == (long)m;
	n = BigInteger.valueOf ((long)m);
	if (e < 0) {
	    // denominator is 2^(-e)
	    d = BigInteger.ONE.shiftLeft (-e);
	    normalize();
	} else {
	    // multiply numerator by 2^e
	    n = n.shiftLeft (e);
	    d = BigInteger.ONE;
	}
	if (negative) n = n.negate();
    }
}
