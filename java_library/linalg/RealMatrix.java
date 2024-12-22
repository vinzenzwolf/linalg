package linalg;

public class RealMatrix extends ArrayMatrix<Real>
{
    // zero matrix
    public RealMatrix (int h, int w)
    {
	super (Real.ZERO, h, w);
    }
    
    // matrix from h*w entries
    public RealMatrix (int h, int w, double... values)
    {
	super (Real.ZERO, h, w, values);
    }
}
