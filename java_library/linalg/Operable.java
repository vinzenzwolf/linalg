package linalg;

// By extending Operable<V,F>, V supports F-vector operations
// as needed for row and column operations in matrices
abstract class Operable<V, F extends Scalar<F>>
{
    final F ZERO;
    final F ONE;
    
    // v=this

    // v=v+lambda*w
    abstract void add (F lambda, V w);

    // v=lambda*v
    abstract void multiply (F lambda);

    // v<->w
    abstract void exchange (V w);

    // v==w?
    abstract boolean isEqualTo (V w);

    // v=v+w
    void add (V w) {
	add (ONE, w);
    }

    // v=v-lambda*w
    void subtract (F lambda, V w) {
	add (lambda.negative(), w);
    }

    // v=v-w
    void subtract (V w) {
	subtract (ONE, w);
    }

    // v=v/lambda
    void divide (F lambda) {
	multiply (lambda.inverse());
    }

    // v=0
    void setZero() {
	multiply (ZERO);
    }
    
    // v=w
    void set (V w) {
	setZero(); add (w);
    }

    Operable (F scalar)
    {
	ZERO = scalar.zero();
	ONE = scalar.one();
    }
}
