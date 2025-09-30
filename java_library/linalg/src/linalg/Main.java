package linalg;

import linalg.implementations.scalar.Real;
import linalg.implementations.vector.Vector;

public class Main {
    public static void main(String[] args) {
        
        Real[] testarr = {new Real(0), new Real(1), new Real(2)};
        Real[] testarr2 = {new Real(1), new Real(2), new Real(3)};

        Vector<Real> vec = new Vector<>(testarr);
        Vector<Real> vec2 = new Vector<>(testarr2);
        Real r = new Real(2);

        System.out.println(vec2.times(r));

    }
}
