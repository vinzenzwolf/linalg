package linalg;

public class TestRealMatrix
{
    public static void main(String[] args)
    {
	RealMatrix A = new RealMatrix (3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	RealMatrix B = new RealMatrix (3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	assert A.equals (B);
	assert A.equals (A.copy());

	System.out.println (A);

	A.exchangeRows (1,2);
	assert !A.equals(B);

	
	System.out.println (A);
	A.scaleRow (1, new ScalarDouble(5.0));
	System.out.println (A);
	A.addMultipleOfRowToRow (new ScalarDouble(-5.0), 0, 2);
	System.out.println (A);

	RealMatrix AT = A.transpose();
    }
}
