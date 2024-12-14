package linalg;

public class RealVector extends ArrayVector<ScalarDouble>
{
    // zero vector of dimension m
    public RealVector (int m)
    {
	super (m, new ScalarDouble(0.0));
    }

    // vector from double coordinates
    public RealVector (int m, double... coordinates)
    {
	super (m, new ScalarDouble (0.0));
	if (m != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + m +
		 " required, " + coordinates.length +
		 " provided.");
	for (int i=0; i<m; ++i)
	    set (i, new ScalarDouble (coordinates[i]));
    }
}

