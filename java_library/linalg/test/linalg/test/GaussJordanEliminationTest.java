package linalg.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import linalg.implementations.*;
import linalg.interfaces.*;
import linalg.algorithms.*;

public class GaussJordanEliminationTest {

    @Test
    void testRandomGaussEliminationRationalsUnderdetermined(){
        
        Random r = new Random();

        int m = r.nextInt(1,10);
        int n = r.nextInt(m, 11);

        // Initialize random xTrue
        Vector<Rational> xTrue = new Vector<Rational>(new Rational(0,1), n);
        xTrue.forEach((i) -> xTrue.set(i, new Rational(r.nextInt(100), r.nextInt(1,10))));

        // Initialize random A
        Matrix<Rational> A = new Matrix<>(new Rational(0, 1),m,n);
        A.forEach((i,j) -> A.set(i,j, new Rational(r.nextInt(100), r.nextInt(1,100))));

        // Generate b
        Vector<Rational> b = A.times(xTrue);

        
        GaussJordanElimination<Rational> gje = new GaussJordanElimination<>(A, b);
        gje.eliminate();

        Vector<Rational> x = gje.directSolution();

        assertEquals(b, A.times(x));

    }

    @Test
    void testNumericalStabilityRandomGaussJordanRationals() {

        Random r = new Random();

        double total_residual_norm = 0.0;
        double worst_residual_norm = 0.0;
        int number_of_gauss = 0;
        
        for (int test = 0; test < 100; test++) {
            
            int m = r.nextInt(2,10);
            int n = r.nextInt(2,10);

            Matrix<Rational> A = new Matrix<>(new Rational(0, 1), m,n);
            A.forEach((i,j)-> A.set(i,j, new Rational(r.nextInt(1000), r.nextInt(1,1000))));

            Vector<Rational> xTrue = new Vector<>(new Rational(0, 1),n);
            xTrue.forEach(i -> xTrue.set(i, new Rational(r.nextInt(1000), r.nextInt(1,1000))));

            //calculate b
            Vector<Rational> b = A.times(xTrue);


            GaussJordanElimination<Rational> gje = new GaussJordanElimination<>(A, b);
            gje.eliminate();
            Vector<Rational> xSolved = gje.directSolution();

            double residual_norm = A.times(xSolved).minus(b).euclideanNorm();

            number_of_gauss++;
            total_residual_norm += residual_norm;

            if (residual_norm > worst_residual_norm) {
                worst_residual_norm = residual_norm;
            }

        }

        System.out.println(" - - - - - - - - - - - - ");
        System.out.println("Tested " + number_of_gauss + " random rational matrices.");
        System.out.println("Mean residual norm: " + total_residual_norm/number_of_gauss);
        System.out.println("Worst residual norm: " + worst_residual_norm);



    }

    @Test
    void testNumericalStabilityRandomGaussJordanReals(){

        Random r = new Random();

        double total_residual_norm = 0.0;
        double worst_residual_norm = 0.0;
        int number_of_gauss = 0;
        
        for (int test = 0; test < 100; test++) {
            
            int m = r.nextInt(10,100);
            int n = r.nextInt(10,100);

            Matrix<Real> A = new Matrix<>(new Real(0), m,n);
            A.forEach((i,j)-> A.set(i,j, new Real(r.nextDouble())));

            Vector<Real> xTrue = new Vector<>(new Real(0), n);
            xTrue.forEach(i -> xTrue.set(i, new Real(r.nextDouble())));

            //calculate b
            Vector<Real> b = A.times(xTrue);


            GaussJordanElimination<Real> gje = new GaussJordanElimination<>(A, b);
            gje.eliminate();
            Vector<Real> xSolved = gje.directSolution();

            double residual_norm = A.times(xSolved).minus(b).euclideanNorm();

            number_of_gauss++;
            total_residual_norm += residual_norm;

            if (residual_norm > worst_residual_norm) {
                worst_residual_norm = residual_norm;
            }

        }

        System.out.println(" - - - - - - - - - - - - ");
        System.out.println("Tested " + number_of_gauss + " random real matrices.");
        System.out.println("Mean residual norm: " + total_residual_norm/number_of_gauss);
        System.out.println("Worst residual norm: " + worst_residual_norm);

    }

    @Test
    void testNumericalStabilityNearlySingularMatrixReal() {

        Real epsilon = new Real(0.00000001);
        
        Matrix<Real> A = new Matrix<>(new Real(1),100,100);

        A.forEachCol(i -> A.set(i,i, A.get(i, i).plus(epsilon)));

        Vector<Real> b = new Vector<>(new Real(1), 100);

        for (int i = 0; i < 100; i= i+2) {
            b.set(i, new Real(-1));
        }

        GaussJordanElimination<Real> gje = new GaussJordanElimination<>(A, b);
        gje.eliminate();

        Vector<Real> x = gje.directSolution();
        double residual_norm = A.times(x).minus(b).euclideanNorm();

        System.out.println(gje.getc());

        System.out.println(" - - - - - - - - - - - - ");
        System.out.println("Tested 100 x 100 matrix (nearly singular): 1 + Identity times " + epsilon);
        System.out.println("Residual norm of solution: " + residual_norm);

    }

}
