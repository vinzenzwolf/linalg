package linalg;

interface MatrixUtil<F> 
{
    // loops and lambdas
    // -----------------

    int height();
    int width();

    // action on entry i,j
    interface BiConsumer {
	void accept (int i, int j);
    }

    // perform action for all entries
    default void forEach (BiConsumer action) {
	for (int i=0; i<height(); i++)
	    for (int j=0; j<width(); j++)
		action.accept (i, j);
    }

    // action on row i
    interface Consumer {
	void accept (int i);
    }

    // perform action for all rows
    default void forEachRow (Consumer action) {
    	for (int i=0; i<height(); ++i)
    	    action.accept (i);
    }
    

    // action on entry i,j
    public interface BooleanBiFunction {
    	boolean apply (int i, int j);
    }

    // check condition for all entries
    default boolean trueForEach (BooleanBiFunction condition) {
    	for (int i=0; i<height(); i++)
    	    for (int j=0; j<width(); j++)
    		if (!condition.apply (i, j))
    		    return false;
    	return true;
    }

   
    // // perform action for all columns
    // void forEachColumn (Consumer action) {
    // 	for (int j=0; j<width; ++j)
    // 	    action.accept (j);
    // }

    // // collect values from all rows
    // <T> T collectForEachRow (Function<T> values, T initial, Combiner<T> howTo) {
    // 	T current = initial;
    // 	for (int i=0; i<height; ++i)
    // 	    current = howTo.accumulate (current, values.apply(i));
    // 	return current;
    // }


    // boolean expressions of the form IF(a).THEN(b) (a implies b)
    class Implication {
	private boolean premise;
	Implication (boolean p) {
	    premise = p;
	}
	boolean THEN (boolean conclusion) {
	    return !premise || conclusion;
	}
    }

    default Implication IF (boolean premise) {
	return new Implication (premise);
    }
}
