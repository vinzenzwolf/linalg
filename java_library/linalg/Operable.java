package linalg;

// By implementing Operable<V,F>, V supports F-vector operations
// as needed for row and column operations in matrices
public interface Operable<V, F extends Scalar<F>>
{
    // some element of F
    F getScalar();
    
    // v=this

    // v=v+lambda*w
    void add (F lambda, V w);

    // v=lambda*v
    void multiply (F lambda);

    // v<->w
    void exchange (V w);

    // v==w?
    boolean isEqualTo (V w);

    // v=v+lambda*w
    default void add (double lambda, V w) {
	add (getScalar().valueOf(lambda), w);
    }

    // v=lambda*v
    default void multiply (double lambda) {
	multiply (getScalar().valueOf(lambda));
    }

    // v=v+w
    default void add (V w) {
	add (getScalar().one(), w);
    }

    // v=v-lambda*w
    default void subtract (F lambda, V w) {
	add (lambda.negative(), w);
    }

    // v=v-lambda*w
    default void subtract (double lambda, V w) {
	add (getScalar().valueOf(-lambda), w);
    }

    // v=v-w
    default void subtract (V w) {
	subtract (getScalar().one(), w);
    }

    // v=v/lambda
    default void divide (F lambda) {
	multiply (lambda.inverse());
    }

    // v=v/lambda
    default void divide (double lambda) {
	divide (getScalar().valueOf(lambda));
    }

    // v=0
    default void setZero() {
	// 0*v == 0
	multiply (getScalar().zero());
    }
    
    // v=w
    default void set (V w) {
	setZero(); add (w);
    }
}
