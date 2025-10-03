package linalg;

import linalg.implementations.Matrix;
import linalg.implementations.Rational;

public class Main {
    public static void main(String[] args) {
        
        Matrix<Rational> m = new Matrix<>(new Rational(1, 1),3,3);

        System.out.println(m.identity());

    }
}
