package linalg;

public class RationalArrayVectorTester
{
    public static void main(String[] args)
    {
	ArrayVectorTester<Rational> tester =
	    new ArrayVectorTester<Rational> (new Rational (0.0));
	tester.test();
    }
}
