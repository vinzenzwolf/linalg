package linalg;

public class Assert
{
    public static void nonnegative (int s)
    {
	if (s < 0)
	   throw new RuntimeException
	       ("\n" + s + " < 0");
    }
    
    public static void equal (int s1, int s2)
    {
	if (s1 != s2)
	    throw new RuntimeException
		("\n" + s1 + " != " + s2);
    }

    public static void notEqual (int s1, int s2)
    {
	if (s1 == s2)
	    throw new RuntimeException
		("\n" + s1 + " == " + s2);
    }
    
    public static void equal (Object o1, Object o2)
    {
	if (!o1.equals (o2))
	     throw new RuntimeException
		 ("\n" + o1.toString() + " != \n" + o2.toString());
    }
    
    public static void notEqual (Object o1, Object o2)
    {
	if (o1.equals (o2))
	     throw new RuntimeException
		 ("\n" + o1.toString() + " == \n" + o2.toString());
    }
}
