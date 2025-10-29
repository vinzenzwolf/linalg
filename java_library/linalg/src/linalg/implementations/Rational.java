package linalg.implementations;
import java.math.BigInteger;
import java.util.Objects;
import linalg.interfaces.Scalar;

/*
 * A Scalar implementation for rational numbers backed by BigInteger numerators and denominators.
 * Instances are immutable, maintaining normalization and provide the full set of field operations.
 */

public class Rational implements Scalar<Rational>{

    private BigInteger numerator;
    private BigInteger denominator;

    public Rational(BigInteger n, BigInteger d) {
        if (d.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = n;
        this.denominator = d;
        normalize();
    }
    
    public Rational(int n, int d) {
        if (d == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.numerator = BigInteger.valueOf(n);
        this.denominator = BigInteger.valueOf(d);
        normalize();
    }

    // convenience constructor: creates a Rational out of x
    public Rational (double x) {

        if (Double.isNaN(x) || Double.isInfinite(x)) {
            throw new IllegalArgumentException("Cannot convert non-finite double to Rational");
        }

        // get the bit representation of x
        long bits = Double.doubleToLongBits(x);

        // get the sign bit, mantissa and the exponent
        boolean sign = (bits >> 63) != 0; // sign bit is bit nr. 63
        int exponent = (int)((bits >>> 52) & 0x7ffL); // exponent bits are bits 52 - 62
        long mantissa = bits & 0xfffffffffffffL; // mantissa bits are 0 - 51
    
        if (exponent == 0) {
            exponent = 1 - 1023;  // denormalized number => exp = 1 - 1023
        } else {
            mantissa |= 1L << 52; // add leading 1
            exponent -= 1023; // subtract the bias
        }

        // basis fraction: mantissa / 2^52
        long n = mantissa;
        long d = 1L << 52;

        // apply exponent on fraction
        if (exponent > 0) {
            n <<= exponent;    // *2^exp
        } else {
            d <<= -exponent;   // /2^-exp
        }

        // take care of sign bit
        if (sign) {
            n = -n;
        } 

        this.numerator = BigInteger.valueOf(n);
        this.denominator = BigInteger.valueOf(d);
        normalize();
    }

    public BigInteger getNumerator(){
        return this.numerator;
    }

    public BigInteger getDenominator(){
        return this.denominator;
    }

    private void normalize() {
        
        if (denominator.compareTo (BigInteger.ZERO) < 0) {
	        numerator = numerator.negate();
	        denominator = denominator.negate();
        }
	    
        BigInteger gcd = numerator.gcd(denominator);
	    numerator = numerator.divide(gcd);
	    denominator = denominator.divide(gcd);
    }

    @Override
    public Rational plus(Rational g) {
        
        /*
         * this == a/b
         * g == c / d
         * a/b + c/d = (ad + bc) / bd
        */

        BigInteger ad = this.getNumerator().multiply(g.getDenominator());
        BigInteger bc = g.getNumerator().multiply(this.getDenominator());
        BigInteger bd = this.getDenominator().multiply(g.getDenominator());
        
        return new Rational(ad.add(bc), bd);
    }

    @Override
    public Rational minus(Rational g) {
        return plus(g.negate());
    }

    @Override
    public Rational times(Rational g) {
        return new Rational(this.getNumerator().multiply(g.getNumerator()), this.getDenominator().multiply(g.getDenominator()));
    }

    @Override
    public Rational dividedBy(Rational g) {
        return times(g.inverse());
    }

    @Override
    public Rational negate() {
        return new Rational(getNumerator().negate(),getDenominator());
    }

    @Override
    public Rational inverse() {
        
        if (isZero()) {
            throw new ArithmeticException("The inverse of 0 is not defined");
        }
        
        return new Rational(this.getDenominator(), this.getNumerator());
    }

    @Override
    public Rational zero() {
        return new Rational(BigInteger.ZERO, BigInteger.ONE);
    }

    @Override
    public Rational one() {
        return new Rational(BigInteger.ONE, BigInteger.ONE);
    }
    
    @Override
    public double getValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Rational)){
            return false;
        }

        Rational other = (Rational) o;

        return this.getNumerator().equals(other.getNumerator()) && this.getDenominator().equals(other.getDenominator());
    }

    @Override
    public int hashCode(){
        return Objects.hash(numerator,denominator);
    }

    @Override
    public int compareTo(Rational other) {
        
        // this == (a/b)
        // other == (c/d)
        // (a/b) < (c/d) <=> a*d < b*c (with b,c > 0)
        BigInteger ad = this.getNumerator().multiply(other.getDenominator());
        BigInteger bc = this.getDenominator().multiply(other.getNumerator());
        
        return ad.compareTo(bc);
    }

    @Override
    public String toString(){
        
        if (denominator.equals(BigInteger.ONE)) {
            return "(" + numerator.toString() + ")";
        }
        
        return "(" + numerator.toString() + "/" + denominator.toString() + ")";
    }

    @Override
    public Rational valueOf(double val) {
        return new Rational(val);
    }
}
