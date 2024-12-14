package linalg;

public class RealMatrix extends ArrayMatrix<ScalarDouble>
{
    // zero matrix of height m and width n
    public RealMatrix (int m, int n)
    {
	super (m, n, new ScalarDouble(0.0));
    }

    // matrix from double coordinates
    public RealMatrix (int m, int n, double... coordinates)
    {
	super (m, n, new ScalarDouble (0.0));
	if (m*n != coordinates.length)
	    throw new IllegalArgumentException
		("Wrong number of coordinates: " + m*n +
		 " required, " + coordinates.length +
		 " provided.");
	forEach ((i,j) -> set (i, j, new ScalarDouble (coordinates[i*n+j])));
    }
}
