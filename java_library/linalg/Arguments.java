package linalg;

public class Arguments
{
    static void assertNonnegative (int s)
    {
	if (s < 0)
	   throw new IndexOutOfBoundsException
	       ("\n" + s + " < 0");
    }

    // 0 <= s < upper 
    static void assertRange (int s, int upper)
    {
	if (s < 0 || s >= upper)
	     throw new IndexOutOfBoundsException
		 ("\n" + s + " < 0  or " + s + " >= " + upper);
    }
    
    static void assertEqual (int s1, int s2)
    {
	if (s1 != s2)
	    throw new IllegalArgumentException
		("\n" + s1 + " != " + s2);
    }
}
