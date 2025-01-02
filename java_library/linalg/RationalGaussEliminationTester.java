package linalg;

public class RationalGaussEliminationTester
{
    public static void main(String[] args) {
	Matrix<Rational> A = new Matrix<Rational> (Rational.ZERO, 4, 4, // 4 x 4
						 1, 9, 2, 5,
						 7, -3, 2, 0,
						 6, 8, 1, -1,
						 -2, 3, 0, -5);
	Matrix<Rational> b = new Matrix<Rational> (Rational.ZERO, 4, 1, // 4 x 1 
						-2,
						8,
						2,
						3);

	GaussElimination<Rational> g = new GaussElimination<Rational> (A, b);
	System.out.println(g.solution());
	System.out.println(g.U);
	System.out.println(g.L);
    }
}
