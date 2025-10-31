import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import linalg.algorithms.GaussElimination;
import linalg.algorithms.GaussJordanElimination;
import linalg.implementations.Matrix;
import linalg.implementations.Rational;
import linalg.implementations.Real;
import linalg.implementations.Vector;


class GaussEliminationTest {

    @Test
    void testSimple2x2System() {
        // System: 2x + y = 5,  x + 3y = 6
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(2), new Real(1) },
            { new Real(1), new Real(3) }
        });
        Vector<Real> b = new Vector<>(new Real(0),new Real[] { new Real(5), new Real(6) });

        GaussElimination<Real> gauss = new GaussElimination<>(A, b);
        assertTrue(gauss.eliminate());
        Vector<Real> x = gauss.backSubstitute();

        assertEquals(new Real(1.8), x.get(0));
        assertEquals(new Real(1.4), x.get(1));
        assertTrue(gauss.success());
    }

    @Test
    void test3x3System() {
        // System:
        //  x +  y +  z = 6
        // 2x -  y +  3z = 14
        // x +  2y -  z = 2
        Matrix<Rational> A = new Matrix<>(new Rational[][] {
            { new Rational(1,1), new Rational(1,1), new Rational(1,1) },
            { new Rational(2,1), new Rational(-1,1), new Rational(3,1) },
            { new Rational(1,1), new Rational(2,1), new Rational(-1,1) }
        });
        Vector<Rational> b = new Vector<>(new Rational(0,1),new Rational[] { new Rational(6,1), new Rational(14,1), new Rational(2,1) });

        GaussElimination<Rational> gauss = new GaussElimination<>(A, b);
        assertTrue(gauss.eliminate());
        Vector<Rational> x = gauss.backSubstitute();

        // Expected solution: x=4, y=0, z=2
        assertEquals(new Rational(4,1), x.get(0));
        assertEquals(new Rational(0,1), x.get(1));
        assertEquals(new Rational(2,1), x.get(2));
    }

    @Test
    void testConstructorThrowsOnNonSquareMatrix() {
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(1), new Real(2), new Real(3) },
            { new Real(4), new Real(5), new Real(6) }
        });
        Vector<Real> b = new Vector<>(new Real(0), new Real[] { new Real(1), new Real(2) });

        assertThrows(IllegalArgumentException.class, () -> new GaussElimination<>(A, b));
    }

    @Test
    void testConstructorThrowsOnDimensionMismatch() {
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(1), new Real(2) },
            { new Real(3), new Real(4) }
        });
        Vector<Real> b = new Vector<>(new Real(0), new Real[] { new Real(1), new Real(2), new Real(3) });

        assertThrows(IllegalArgumentException.class, () -> new GaussElimination<>(A, b));
    }

    @Test
    void testSingularMatrixFails() {
        // Singular: rows are multiples
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(2), new Real(4) },
            { new Real(1), new Real(2) }
        });
        Vector<Real> b = new Vector<>(new Real(0), new Real[] { new Real(6), new Real(3) });

        GaussElimination<Real> gauss = new GaussElimination<>(A, b);
        assertFalse(gauss.eliminate());
        assertFalse(gauss.success());

        // accessors should throw
        assertThrows(IllegalStateException.class, gauss::getU);
        assertThrows(IllegalStateException.class, gauss::getc);
        assertThrows(IllegalStateException.class, gauss::backSubstitute);
    }

    @Test
    void testRowExchangeOccurs() {
        // Pivot at (0,0) is zero → must swap
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(0), new Real(1) },
            { new Real(1), new Real(1) }
        });
        Vector<Real> b = new Vector<>(new Real(0), new Real[] { new Real(1), new Real(2) });

        GaussElimination<Real> gauss = new GaussElimination<>(A, b);
        assertTrue(gauss.eliminate());
        assertTrue(gauss.rowExchanged());
    }

    @Test
    void testAccessorsBeforeEliminationThrow() {
        Matrix<Real> A = new Matrix<>(new Real[][] {
            { new Real(1), new Real(0) },
            { new Real(0), new Real(1) }
        });
        Vector<Real> b = new Vector<>(new Real(0), new Real[] { new Real(1), new Real(2) });

        GaussElimination<Real> gauss = new GaussElimination<>(A, b);

        assertThrows(IllegalStateException.class, gauss::getU);
        assertThrows(IllegalStateException.class, gauss::getc);
        assertThrows(IllegalStateException.class, gauss::backSubstitute);
    }

    @Test
    void testRandomGaussEliminationRationals() {

    Random rand = new Random();
    int numSuccess = 0;
    int n = 10;

    for (int k = 0; k < 100; k++) {
        Rational[][] A_array = new Rational[n][n];

        // Random A
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = rand.nextInt(11) - 5;
                int den;
                do { den = rand.nextInt(11) - 5; } while (den == 0);
                A_array[i][j] = new Rational(num, den);
            }
        }
        Matrix<Rational> A = new Matrix<>(A_array);

        // Random b
        Vector<Rational> b = new Vector<>(new Rational(0, 1), n);
        for (int i = 0; i < n; i++) {
            int num = rand.nextInt(11) - 5;
            int den;
            do { den = rand.nextInt(11) - 5; } while (den == 0);
            b.set(i, new Rational(num, den));
        }

        GaussElimination<Rational> ge = new GaussElimination<>(A, b);
        boolean success = ge.eliminate();

        if (!success) continue; // skip singular matrices

        Vector<Rational> x = ge.backSubstitute();
        
        assertEquals(b, A.times(x));
        numSuccess++;
    }
    System.out.println("Tested " + numSuccess + " random (" + n + ", " + n + ") regular matrices succesfully");
}

    @Test
    void testRandomSingularGaussEliminationRationals() {

        Random rand = new Random();
        int n = 10;
        int numSingular = 0;

        for (int k = 0; k < 100; k++) {

            Rational[][] A_array = new Rational[n][n];

            // generate random array with values from -5 to 5
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int num = rand.nextInt(11) - 5;
                    int den;
                    do { den = rand.nextInt(11) - 5; } while (den == 0);
                    A_array[i][j] = new Rational(num, den);
                }
            }

            // force A to be singular
            int r1 = rand.nextInt(n);
            int r2;
            do { r2 = rand.nextInt(n); } while (r2 == r1);

            for (int j = 0; j < n; j++) {
                A_array[r2][j] = A_array[r1][j];
            }

            Matrix<Rational> A = new Matrix<>(A_array);

            // random b vector
            Vector<Rational> b = new Vector<>(new Rational(0, 1), n);
            for (int i = 0; i < n; i++) {
                int num = rand.nextInt(11) - 5;
                int den;
                do { den = rand.nextInt(11) - 5; } while (den == 0);
                b.set(i, new Rational(num, den));
            }

            // try Gaussian elimination
            GaussElimination<Rational> ge = new GaussElimination<>(A, b);
            boolean success = ge.eliminate();

            assertFalse(success);
            assertThrows(IllegalStateException.class, ge::backSubstitute);

            numSingular++;
        }

        System.out.println("Tested " + numSingular + " random (" + n + ", " + n + ") singular matrices correctly detected as unsolvable");
    }

    @Test
    void testRandomGaussEliminationReals() {

        Random rand = new Random();

        double total_residual_norm = 0.0;
        double worst_residual_norm = 0.0;
        int number_of_gauss = 0;

        for (int k = 0; k < 1000; k++) {

            Real[][] A_array = new Real[100][100];

            for (int i = 0; i< 100; i++) {
                for (int j = 0; j < 100; j++) {
                    A_array[i][j] = new Real(rand.nextDouble());
                }
            }

            Matrix<Real> A = new Matrix<>(A_array);
            Vector<Real> b = new Vector<>(new Real(0.0), 100);
            
            b.forEach((i) -> b.set(i, new Real(rand.nextDouble())));

            GaussElimination<Real> ge = new GaussElimination<>(A, b);
            boolean success = ge.eliminate();
            
            if (!success) {
                assertThrows(IllegalArgumentException.class, () -> ge.backSubstitute());
            } else {

                Vector<Real> x = ge.backSubstitute();
                double residual_norm = A.times(x).minus(b).euclideanNorm();

                number_of_gauss++;
                total_residual_norm += residual_norm;

                if (residual_norm > worst_residual_norm) {
                    worst_residual_norm = residual_norm;
                }

            }

        }
        System.out.println(" - - - - - - - - - - - - ");
        System.out.println("Tested " + number_of_gauss + " random 100x100 real matrices.");
        System.out.println("Mean residual norm: " + total_residual_norm/number_of_gauss);
        System.out.println("Worst residual norm: " + worst_residual_norm);
    }

    @Test
    void testRandomGaussEliminationRationalsRigorous3x3(){

        Random r = new Random();

        int count_regular = 0;
        int count_singular = 0;

        for (int test = 0; test < 100000; test++) {
            
            Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
            Vector<Rational> b = new Vector<>(new Rational(0,1), 3);

            // initialize each value to a random integer in [-5,5]
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    A.set(i, j, new Rational(r.nextInt(11)-5, 1));
                }
                b.set(i, new Rational(r.nextInt(11)-5, 1));
            }

            GaussElimination<Rational> GE = new GaussElimination<>(A,b);

            boolean success = GE.eliminate();

            if (!success) {
                // show that columns are not lin. independet <=> rank < 3 
                // we can show this with Gauss-Jordan elimination
                
                GaussJordanElimination<Rational> GJE = new GaussJordanElimination<>(A);
                GJE.eliminate();
                assertTrue(GJE.rank() < 3);
                count_singular++;
            } else {

                assertEquals(b, A.times(GE.backSubstitute()));
                count_regular++;

            }

        }

        System.out.println("Tested randomly " + count_regular + " regular  matrices and " + count_singular + " singular matrices");


    }

}   