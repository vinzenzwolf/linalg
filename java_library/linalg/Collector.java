package linalg;

// builds a total value of the form f ( f (init, next1), next2),...
// this implements functionality in the spirit of Java's Collector
// interface, but for a much simpler setting where all involved
// objects are of the same type T
public class Collector<T> {
    interface BiFunction<T> {
	// return f (current, next)
	T apply (T current, T next);
    }
    T total;
    BiFunction<T> combiner;

    // total = f (total, next) 
    void accumulate (T next)
    {
	total = combiner.apply (total, next);
    }

    T finish ()
    {
	return total;
    }
    
    Collector (T init, BiFunction<T> f)
    {
	total = init;
	combiner = f;
    }
}
