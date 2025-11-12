import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import linalg.algorithms.CRDecomposition;
import linalg.implementations.Matrix;
import linalg.implementations.Rational;
import linalg.implementations.Real;

public class CRDecompositionTest {
    
    @Test
    void exampleCRDecompostion() {

        Matrix<Real> A = new Matrix<>(new Real[][] {{new Real(1),new Real(2),new Real(0),new Real(3)},
                                                    {new Real(2),new Real(4),new Real(1),new Real(4)},
                                                    {new Real(3),new Real(6),new Real(2),new Real(5)}});
        
        Matrix<Real> C = new Matrix<>(new Real[][] {{new Real(1),new Real(0)},
                                                    {new Real(2),new Real(1)},
                                                    {new Real(3),new Real(2)}});

        Matrix<Real> R = new Matrix<>(new Real[][] {{new Real(1),new Real(2),new Real(0),new Real(3)},
                                                    {new Real(0),new Real(0),new Real(1),new Real(-2)}});



        CRDecomposition<Real> cr = new CRDecomposition<>(A);

        assertEquals(C, cr.getC());
        assertEquals(R, cr.getR());
    }

    @Test
    void rankZeroCR() {

        Matrix<Real> A = new Matrix(new Real(0), 10,10);

        Matrix<Real> trueC = new Matrix<>(new Real(1), 10,0);
        Matrix<Real> trueR = new Matrix<>(new Real(1), 0,10);

        CRDecomposition<Real> CR = new CRDecomposition<>(A);

        assertEquals(trueC, CR.getC());
        assertEquals(trueR, CR.getR());

    }

    @Test
    void randomCRDecompositionSquareRational() {

        Random rand = new Random();
        
        for (int k = 0; k < 100; k++) {

            Rational[][] A_array = new Rational[10][10];

            for (int i = 0; i< 10; i++) {
                for (int j = 0; j < 10; j++) {
                    A_array[i][j] = new Rational(rand.nextInt(100), rand.nextInt(1,100));
                }
            }

            Matrix<Rational> A = new Matrix<>(A_array);

            CRDecomposition<Rational> CR = new CRDecomposition<>(A);

            assertEquals(A, CR.getC().times(CR.getR()));
        }
    }

}
