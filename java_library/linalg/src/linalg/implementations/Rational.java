package linalg.implementations;
import java.math.BigInteger;
import java.util.Objects;
import linalg.interfaces.Scalar;

/*
 * A Scalar implementation for rational numbers backed by BigInteger numerators and denominators.
 * Instances are immutable, maintaining normalization and provide the full set of field operations.
 */

public class Rational implements Scalar<Rational>{

    private BigInteger nominator;
    private BigInteger denominator;

    public Rational(BigInteger n, BigInteger d) {
        if (d.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.nominator = n;
        this.denominator = d;
        normalize();
    }
    
    public Rational(int n, int d) {
        if (d == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        this.nominator = BigInteger.valueOf(n);
        this.denominator = BigInteger.valueOf(d);
        normalize();
    }

    public BigInteger getNominator(){
        return this.nominator;
    }

    public BigInteger getDenominator(){
        return this.denominator;
    }

    private void normalize() {
        
        if (denominator.compareTo (BigInteger.ZERO) < 0) {
	        nominator = nominator.negate();
	        denominator = denominator.negate();
        }
	    
        BigInteger gcd = nominator.gcd(denominator);
	    nominator = nominator.divide(gcd);
	    denominator = denominator.divide(gcd);
    }

    @Override
    public Rational plus(Rational g) {
        
        /*
         * this == a/b
         * g == c / d
         * a/b + c/d = (ad + bc) / bd
        */

        BigInteger ad = this.getNominator().multiply(g.getDenominator());
        BigInteger bc = g.getNominator().multiply(this.getDenominator());
        BigInteger bd = this.getDenominator().multiply(g.getDenominator());
        
        return new Rational(ad.add(bc), bd);
    }

    @Override
    public Rational minus(Rational g) {
        return plus(g.negate());
    }

    @Override
    public Rational times(Rational g) {
        return new Rational(this.getNominator().multiply(g.getNominator()), this.getDenominator().multiply(g.getDenominator()));
    }

    @Override
    public Rational dividedBy(Rational g) {
        return times(g.inverse());
    }

    @Override
    public Rational negate() {
        return new Rational(getNominator().negate(),getDenominator());
    }

    @Override
    public Rational inverse() {
        
        if (isZero()) {
            throw new ArithmeticException("The inverse of 0 is not defined");
        }
        
        return new Rational(this.getDenominator(), this.getNominator());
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
        return nominator.doubleValue() / denominator.doubleValue();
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

        return this.getNominator().equals(other.getNominator()) && this.getDenominator().equals(other.getDenominator());
    }

    @Override
    public int hashCode(){
        return Objects.hash(nominator,denominator);
    }

    @Override
    public int compareTo(Rational other) {
        
        // this == (a/b)
        // other == (c/d)
        // (a/b) < (c/d) <=> a*d < b*c (with b,c > 0)
        BigInteger ad = this.getNominator().multiply(other.getDenominator());
        BigInteger bc = this.getDenominator().multiply(other.getNominator());
        
        return ad.compareTo(bc);
    }

    @Override
    public String toString(){
        
        if (denominator.equals(BigInteger.ONE)) {
            return "(" + nominator.toString() + ")";
        }
        
        return "(" + nominator.toString() + "/" + denominator.toString() + ")";
    }
}
