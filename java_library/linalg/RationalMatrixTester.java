package linalg;

public class RationalMatrixTester
{
    public static void main(String[] args)
    {
	MatrixTester<Rational> tester = new MatrixTester<Rational> (new Rational (0.0));
	tester.test();
    }
}
