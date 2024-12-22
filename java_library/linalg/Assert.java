package linalg;

public class Assert
{
    static void nonnegative (int s)
    {
	if (s < 0)
	   throw new RuntimeException
	       ("\n" + s + " < 0");
    }

    static void lessThan (int s, int upper)
    {
	if (s >= upper)
	   throw new RuntimeException
	       ("\n" + s + " >= " + upper);
    }
    
    static void equal (int s1, int s2)
    {
	if (s1 != s2)
	    throw new RuntimeException
		("\n" + s1 + " != " + s2);
    }

    static void notEqual (int s1, int s2)
    {
	if (s1 == s2)
	    throw new RuntimeException
		("\n" + s1 + " == " + s2);
    }
    
    static void equal (Object o1, Object o2)
    {
	if (!o1.equals (o2))
	     throw new RuntimeException
		 ("\n" + o1.toString() + " != \n" + o2.toString());
    }
    
    static void notEqual (Object o1, Object o2)
    {
	if (o1.equals (o2))
	     throw new RuntimeException
		 ("\n" + o1.toString() + " == \n" + o2.toString());
    }
}
