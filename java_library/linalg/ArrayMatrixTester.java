package linalg;

public class ArrayMatrixTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	ArrayMatrix<F> A = new ArrayMatrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	ArrayMatrix<F> B = new ArrayMatrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	assert A.isEqualTo (B);
	assert A.isEqualTo (A.copy());

	System.out.println (A);

	A.exchangeRows (1,2);
	assert !A.isEqualTo(B);

	
	System.out.println (A);
	A.scaleRow (1, scalar.valueOf(5.0));
	System.out.println (A);
	A.addMultipleOfRowToRow (scalar.valueOf(-5.0), 0, 2);
	System.out.println (A);

	System.out.println (A.transpose());
    }

    public ArrayMatrixTester (F f)
    {
	scalar = f;
    }
}
