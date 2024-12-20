package linalg;

public class Dimensions
{
    static void assertNonNegative (int size)
    {
	if (size < 0)
	   throw new IllegalArgumentException
	       (" negative dimension: " + size + "."); 
    }

    static void assertNonNegative (int height, int width)
    {
	if (height < 0 || width < 0)
	   throw new IllegalArgumentException
	       (" negative dimensions: (" + height + ", " + width + "."); 
    }
    
    static boolean match (int size1, int size2)
    {
	return size1 == size2;
    }

    static void assertMatch (int size1, int size2)
    {
	if (!match (size1, size2))
	     throw new IllegalArgumentException
		("incompatible dimensions: "
		 + size1 + " vs. " + size2 + ".");
    }
}
