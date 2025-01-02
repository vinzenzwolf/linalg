package linalg;

public class MatrixTester<F extends Scalar<F>>
{
    private F scalar;
    
    public void test()
    {
	Matrix<F> A = new Matrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	Matrix<F> B = new Matrix<F> (scalar, 3, 4,
				       1.0, 2.0, 3.0, 4.0,
				       5.0, 6.0, 7.0, 8.0,
				       9.0, 10.0, 11.0, 12.0);

	assert A.equals (B);
	assert A.equals (A.copy());

	System.out.println (A);
	System.out.println (A.row(1));

	System.out.println (A.transpose());

	Matrix<F> C = new Matrix<F> (scalar, 5, 5,
					  1, 3, 8, 5, 27,
					  4, 9, 101, 12, 0,
					  -6, 14, 15, 79, 123,
					  -87, 4, 19, 15, 41,
					  45, 72, -23, -1, 42);
	Matrix<F> D = C.inverse();
	assert (C.times (D).equals (C.identity()));
	assert (D.times (C).equals (C.identity()));		
	System.out.println (D);
	assert (C.inverse().inverse().equals (C));

	LUDecomposition<F> lu = D.LU();
	System.out.println (lu.L());
	System.out.println (lu.U());
    }

    public MatrixTester (F _scalar)
    {
	scalar = _scalar;
    }
}
