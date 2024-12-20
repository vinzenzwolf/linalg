package linalg;

public class Arguments
{
    static void nonnegative (int s)
    {
	if (s < 0)
	   throw new IllegalArgumentException
	       ("\n" + s + " < 0");
    }
    
    static void equal (int s1, int s2)
    {
	if (s1 != s2)
	    throw new IllegalArgumentException
		("\n" + s1 + " != " + s2);
    }

    static void notEqual (int s1, int s2)
    {
	if (s1 == s2)
	    throw new IllegalArgumentException
		("\n" + s1 + " == " + s2);
    }
    
    static void equal (Object o1, Object o2)
    {
	if (!o1.equals (o2))
	     throw new IllegalArgumentException
		 ("\n" + o1.toString() + " != \n" + o2.toString());
    }
    
    static void notEqual (Object o1, Object o2)
    {
	if (o1.equals (o2))
	     throw new IllegalArgumentException
		 ("\n" + o1.toString() + " == \n" + o2.toString());
    }
}
