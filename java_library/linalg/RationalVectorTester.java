package linalg;

public class RationalVectorTester
{
    public static void main(String[] args)
    {
	VectorTester<Rational> tester =
	    new VectorTester<Rational> (new Rational (0.0));
	tester.test();
    }
}
