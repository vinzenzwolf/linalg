package linalg;

public class RealMatrix extends ArrayMatrix<Real>
{
    // zero matrix of height m and width n
    public RealMatrix (int m, int n)
    {
	super (new Real(0.0), m, n);
    }

    // matrix from double coordinates
    public RealMatrix (int m, int n, double... coordinates)
    {
	super (new Real (0.0), m, n);
	if (m*n != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + m*n +
		 " required, " + coordinates.length +
		 " provided.");
	forEach ((i,j) -> set (i, j, new Real (coordinates[i*n+j])));
    }
}
