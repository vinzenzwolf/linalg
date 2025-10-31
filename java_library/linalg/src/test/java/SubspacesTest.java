import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import linalg.algorithms.GaussJordanElimination;
import linalg.algorithms.Subspaces;
import linalg.implementations.Matrix;
import linalg.implementations.Rational;
import linalg.implementations.Vector;

public class SubspacesTest {
    
    //TODO: test ege cases with matrices with 0 dimensions

    @Test
    void testZeroMatrixNullSpace3x3(){
        
        // initialize 3x3 zero matrix
        Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
        Subspaces<Rational> subs = new Subspaces<>(A);
        List<Vector<Rational>> nullSpaceBasis = subs.getNullSpaceBasis().asList();

        // check that there are 3 basis vectors
        assertEquals(3, nullSpaceBasis.size());

        // check that they are linearly independent
        assertTrue(areLinearlyIndependent(nullSpaceBasis));

        // they trivially lie in the nullspace (since its the null marix)
        
        
    }
    
    @Test
    void testRandomNullSpace3x3(){
        
        for (int test = 0; test < 10000; test++) {

            // initialize random 3x3 Matrix with integer values between 0 and 9
            Random r = new Random();
            Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
            A.forEach((i,j) -> A.set(i, j, new Rational(r.nextInt(10),1)));

            //System.out.println(A);

            // calculate null Space
            Subspaces<Rational> subs = new Subspaces<>(A);
            List<Vector<Rational>> nullSpaceBasis = subs.getNullSpaceBasis().asList();

            // calculate the rank of the Matrix (for test purpuses)
            // assumes that gauss jordan elimination is correctly implemented
            GaussJordanElimination<Rational> gje = new GaussJordanElimination<>(A);
            gje.eliminate();
            int rank = gje.rank();

            // check that all basis elements lie in the null space (i.e. Ax = 0)
            for(Vector<Rational> x : nullSpaceBasis) {
                assertTrue(A.times(x).isZero());
            }

            // check that the dimension of the null space is correct (should be n-r)
            assertEquals(A.cols()-rank, nullSpaceBasis.size());

            // check that the basis vectors are linearly independent
            assertTrue(areLinearlyIndependent(nullSpaceBasis));

        }

    }
    
    @Test
    void testRandomNullSpace(){
        // tests random matrices with random dimensions between 1 and 10
        
        for (int test = 0; test < 100; test++) {

            Random r = new Random();

            // Set random dimensions
            int m = r.nextInt(1,11);
            int n = r.nextInt(1,11);

            // initialize Matrix
            Matrix<Rational> A = new Matrix<>(new Rational(0,1), m, n);
            A.forEach((i,j) -> A.set(i, j, new Rational(r.nextInt(10), r.nextInt(1,10))));
            
            Subspaces<Rational> sb = new Subspaces<>(A);
            List<Vector<Rational>> nullSpaceBasis = sb.getNullSpaceBasis().asList();

            // calculate the rank of the Matrix (for test purpuses)
            // assumes that gauss jordan elimination is correctly implemented
            GaussJordanElimination<Rational> gje = new GaussJordanElimination<>(A);
            gje.eliminate();
            int rank = gje.rank();

            // check that all basis elements lie in the null space (i.e. Ax = 0)
            for(Vector<Rational> x : nullSpaceBasis) {
                assertTrue(A.times(x).isZero());
            }

            // check that the dimension of the null space is correct (should be n-r)
            assertEquals(A.cols()-rank, nullSpaceBasis.size());

            // check that the basis vectors are linearly independent
            assertTrue(areLinearlyIndependent(nullSpaceBasis));
        }


    }
    
    @Test
    void testZeroMatrixColumnSpace3x3() {
        
        // initialize 3x3 zero matrix
        Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
        Subspaces<Rational> subs = new Subspaces<>(A);
        List<Vector<Rational>> ColSpaceBasis = subs.getColumnSpaceBasis().asList();

         // check that there are 0 basis vectors (rank 0)
        assertEquals(0, ColSpaceBasis.size());
    }

    @Test
    void testRandomColumnSpace3x3() {

        for (int test = 0; test < 10000; test++) {

            // initialize random 3x3 Matrix with integer values between 0 and 9
            Random r = new Random();
            Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
            A.forEach((i,j) -> A.set(i, j, new Rational(r.nextInt(10),1)));

            // calculate null Space
            Subspaces<Rational> subs = new Subspaces<>(A);
            List<Vector<Rational>> colSpaceBasis = subs.getColumnSpaceBasis().asList();

            // calculate the rank of the Matrix (for test purpuses)
            // assumes that gauss jordan elimination is correctly implemented
            GaussJordanElimination<Rational> gjeA = new GaussJordanElimination<>(A);
            gjeA.eliminate();
            int rankA = gjeA.rank();

            //Create a Matrix out of Column space
            Matrix<Rational> C = new Matrix<>(new Rational(0, 1), 3, colSpaceBasis.size());
            C.forEach((i,j) -> C.set(i,j, colSpaceBasis.get(j).get(i)));

            GaussJordanElimination<Rational> gjeC = new GaussJordanElimination<>(C);
            gjeC.eliminate();
            int rankC = gjeC.rank();

            //Create a block matrix A | C
            Matrix<Rational> AC = new Matrix<>(new Rational(0, 1),3, 3 + colSpaceBasis.size());
            
            A.forEach((i,j) -> AC.set(i, j, A.get(i, j)));

            for (int j = 0; j < colSpaceBasis.size(); j++) {
                for (int i = 0; i < 3; i++){
                    AC.set(i,j + 3,colSpaceBasis.get(j).get(i));
                }
            }

            GaussJordanElimination<Rational> gjeAC= new GaussJordanElimination<>(AC);
            gjeAC.eliminate();
            int rankAC = gjeAC.rank();

            //check if rank(A) == rank(C)
            assertEquals(rankA, rankC);

            //check if rank(A) == rank (AC)
            assertEquals(rankA, rankAC);

        }
    }

    @Test
    void testRandomRowSpace3x3() {
        for (int test = 0; test < 10000; test++) {

            // initialize random 3x3 Matrix with integer values between 0 and 9
            Random r = new Random();
            Matrix<Rational> A = new Matrix<>(new Rational(0, 1), 3,3);
            A.forEach((i,j) -> A.set(i, j, new Rational(r.nextInt(10),1)));

            // calculate null Space
            Subspaces<Rational> subs = new Subspaces<>(A);
            List<Vector<Rational>> rowSpaceBasis = subs.getRowSpaceBasis().asList();

            // calculate the rank of the Matrix (for test purpuses)
            // assumes that gauss jordan elimination is correctly implemented
            GaussJordanElimination<Rational> gjeA = new GaussJordanElimination<>(A);
            gjeA.eliminate();
            int rankA = gjeA.rank();

            //Create a Matrix out of row space
            Matrix<Rational> R = new Matrix<>(new Rational(0, 1), rowSpaceBasis.size(),3);
            R.forEach((i,j) -> R.set(i,j, rowSpaceBasis.get(i).get(j)));

            GaussJordanElimination<Rational> gjeR = new GaussJordanElimination<>(R);
            gjeR.eliminate();
            int rankR = gjeR.rank();

            //Create a block matrix A | C
            Matrix<Rational> AR = new Matrix<>(new Rational(0, 1),3 + rowSpaceBasis.size(), 3);
            A.forEach((i,j) -> AR.set(i, j, A.get(i, j)));
            for(int i=0; i < rowSpaceBasis.size();i++){
                for (int j= 0; j < 3; j++) {
                    AR.set(3+i, j, R.get(i, j));
                }
            }

            GaussJordanElimination<Rational> gjeAR= new GaussJordanElimination<>(AR);
            gjeAR.eliminate();
            int rankAR = gjeAR.rank();

            //check if rank(A) == rank(C)
            assertEquals(rankA, rankR);

            //check if rank(A) == rank (AC)
            assertEquals(rankA, rankAR);

        }
    }

    // tests if vectors are linearly independent using gauss jordan elimination
    // assumes that all vectors have the same length(which is fine in this test setting)
    private boolean areLinearlyIndependent(List<Vector<Rational>> vectors) {

        // trivial case
        if (vectors.isEmpty()) {
            return true;
        }

        //build a Matrix which columns are the vectors
        Matrix<Rational> A = new Matrix<>(vectors.get(0).getScalar(), vectors.get(0).size(), vectors.size());
        A.forEach((i,j) -> A.set(i,j, vectors.get(j).get(i)));

        //test if the rank is equal to number of vectors
        GaussJordanElimination<Rational> gje = new GaussJordanElimination<>(A);
        gje.eliminate();
        return (gje.rank() == vectors.size());

    }
}
