package linalg;

public class RealVector extends ArrayVector<Real>
{
    // zero vector of dimension m
    public RealVector (int m)
    {
	super (new Real(0.0), m);
    }

    // vector from double coordinates
    public RealVector (int m, double... coordinates)
    {
	super (new Real (0.0), m);
	if (m != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + m +
		 " required, " + coordinates.length +
		 " provided.");
	for (int i=0; i<m; ++i)
	    set (i, new Real (coordinates[i]));
    }
}

