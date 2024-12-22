package linalg;

public class RationalMatrix extends ArrayMatrix<Rational>
{
    // zero matrix
    public RationalMatrix (int h, int w)
    {
	super (Rational.ZERO, h, w);
    }
    
    // matrix from h*w entries
    public RationalMatrix (int h, int w, double... values)
    {
	super (Rational.ZERO, h, w, values);
    }
}
