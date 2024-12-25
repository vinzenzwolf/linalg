package linalg;

public class ArrayMatrixTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	Matrix<F> A = new ArrayMatrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	Matrix<F> B = new ArrayMatrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	assert A.isEqualTo (B);
	assert A.isEqualTo (A.copy());

	System.out.println (A);

	A.exchangeRows (1,2);
	assert !A.isEqualTo (B);
	B.row(1).exchange (B.row (2));
	assert A.isEqualTo (B);

	
	System.out.println (A);
	A.scaleRow (1, scalar.valueOf(5.0));
	B.row (1).multiply (5.0);
	assert A.isEqualTo (B);
    
	System.out.println (A);
	A.addMultipleOfRowToRow (scalar.valueOf(-5.0), 0, 2);
	B.row(2).add (B.getRow(0).times (scalar.valueOf(-5.0)));
	assert A.isEqualTo (B);
	
	System.out.println (A);

	System.out.println (A.transpose());

	Matrix<F> C = new ArrayMatrix<F> (scalar, 5, 5,
					  1, 3, 8, 5, 27,
					  4, 9, 101, 12, 0,
					  -6, 14, 15, 79, 123,
					  -87, 4, 19, 15, 41,
					  45, 72, -23, -1, 42);
	Matrix<F> D = C.inverse();
	assert (C.times (D).isEqualTo (C.identity()));
	assert (D.times (C).isEqualTo (C.identity()));		
	System.out.println (D);
	assert (C.inverse().inverse().isEqualTo (C));
    }

    public ArrayMatrixTester (F f)
    {
	scalar = f;
    }
}
