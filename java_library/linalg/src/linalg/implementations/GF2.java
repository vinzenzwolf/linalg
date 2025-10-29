package linalg.implementations;

import linalg.interfaces.*;

public class GF2 implements Scalar<GF2>{

    protected final int value;

    public GF2(int value) {
        // take the modulu 2 value 
        this.value = (value & 1); 
    }
    
    
    @Override
    public GF2 plus(GF2 g) {
        // in GF2 plus is equivalent to logical XOR
        return new GF2(this.value ^ g.value); 
    }

    @Override
    public GF2 minus(GF2 g) {
        // we have (-value) == value in GF2
        // hence this - g = this + (-g) = this + g
        return plus(g);
    }

    @Override
    public GF2 times(GF2 g) {
        // times operation is equivalent to logical AND
        return new GF2(this.value & g.value);
    }

    @Override
    public GF2 dividedBy(GF2 g) {
        if (g.isZero()) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        // now: g.value == 1
        // hence (this.value / g.value) = (this.value / 1) = (this.value)
        return new GF2(this.value);
    }

    @Override
    public GF2 negate() {
       // we have (-value) == value in GF2
        return new GF2(this.value);
    }

    @Override
    public GF2 inverse() {
        if (this.isZero()){
            throw new ArithmeticException("The inverse of 0 is not defined");
        }
        // inverse of 1 = 1
        return new GF2(this.value);
    }

    @Override
    public GF2 zero() {
        return new GF2(0);
    }

    @Override
    public GF2 one() {
        return new GF2(1);
    }

    @Override
    public double getValue() {
       return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GF2)){
            return false;
        }

        GF2 other = (GF2) o;

        return this.value == other.value;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(value);
    }

    @Override
    public int compareTo(GF2 other) {
        return this.value - other.value;
    }

    @Override
    public String toString(){
        return "" + this.value;
    }

    @Override
    public GF2 valueOf(double val) {
        return new GF2((int) value);
    }
    
}
