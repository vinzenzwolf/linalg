package linalg;

public class Arguments
{
    // c
    public static void assertPrecondition (boolean c)
    {
	if (!c)
	    throw new IllegalArgumentException
	       ("\n"+ "precondition violation");
    }

    // i>=0
    public static void assertNonnegative (int i)
    {
	if (i < 0)
	    throw new IndexOutOfBoundsException
	       ("\n" + i + " < 0");
    }

    // 0<=i<upper 
    public static void assertRange (int i, int bound)
    {
	if (i < 0 || i >= bound)
	    throw new IndexOutOfBoundsException
		 ("\n" + i + " < 0  or " + i + " >= " + bound);
    }

    // i==j
    public static void assertEqual (int i, int j)
    {
	if (i != j)
	    throw new IllegalArgumentException
		("\n" + i + " != " + j);
    }
}
