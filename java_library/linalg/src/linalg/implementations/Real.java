package linalg.implementations;

import linalg.interfaces.*;

/*
 * An implementation of the Scalar interface that represents real numbers using Java doubles.
 * Instances are immutable and provide the standard field operations via double arithmetic.
 */

public class Real implements Scalar<Real>{
    
    private final double value;

    public Real(double value) {
        this.value = value;
    }

    @Override
    public double getValue(){
        return value;
    }

    @Override
    public Real plus(Real g) {
        return new Real(this.value + g.value);
    }

    @Override
    public Real minus(Real g) { 
        return new Real(this.value - g.value); 
    }

    @Override
    public Real times(Real g) { 
        return new Real(this.value * g.value); 
    }

    @Override
    public Real dividedBy(Real g) { 
        return new Real(this.value / g.value); 
    }

    @Override
    public Real negate() { 
        return new Real(-this.value); 
    }

    @Override
    public Real inverse() { 
        
        if (isZero()){
            throw new ArithmeticException("The inverse of 0 is not defined");
        }
        
        return new Real(1.0 / this.value); 
    }

    @Override
    public Real zero() { 
        return new Real(0.0); 
    }

    @Override
    public Real one() { 
        return new Real(1.0); 
    }
    
    @Override
    public boolean equals(Object o){
        
        if(this == o) {
            return true;
        } 
        
        if (!(o instanceof Real)) {
            return false;
        } 
        
        Real other = (Real) o;

        return (this.getValue() == other.getValue());
    }

    @Override
    public int compareTo(Real other) {
        return Double.compare(this.getValue(), other.getValue());
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }

    @Override
    public String toString(){
        
        // represent integer values without dot/comma
        if (value == Math.rint(value)) {
            return String.format("%.0f", value);
        }

        // scientific notation for big/small values
        if (Math.abs(value) >= 1e6 || (Math.abs(value) < 1e-4)) {
            return String.format("%.3e", value); 
        }
        
        return String.format("%.6f", value)               // display 6 places after komma
                     .replaceAll("0+$", "")    // remove unecessary 0s
                     .replaceAll("\\.$", "");  // remove unnecessary dots
    
    }

    @Override
    public Real valueOf(double val) {
        return new Real(val);
    }
}
