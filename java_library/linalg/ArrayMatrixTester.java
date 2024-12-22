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

	Assert.equal (A, B);
	Assert.equal (A, A.copy());

	System.out.println (A);

	A.exchangeRows (1,2);
	Assert.notEqual (A, B);
	B.row(1).exchange (B.row (2));
	Assert.equal (A, B);

	
	System.out.println (A);
	A.scaleRow (1, scalar.valueOf(5.0));
	B.row (1).scale (scalar.valueOf(5.0));
	Assert.equal (A, B);
    
	System.out.println (A);
	A.addMultipleOfRowToRow (scalar.valueOf(-5.0), 0, 2);
	B.row(2).move (B.getRow(0).multiply (scalar.valueOf(-5.0)));
	Assert.equal (A, B);
	
	System.out.println (A);

	System.out.println (A.transpose());
    }

    public ArrayMatrixTester (F f)
    {
	scalar = f;
    }
}
