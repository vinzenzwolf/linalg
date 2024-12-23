package linalg;

public interface List<F extends Scalar<F>>
{
    // some element of F
    F getScalar();            
    
    int size ();
    
    // get entry at index i=0..size()-1
    F get (int i);

    // set entry at index i to f
    void set (int i, F f);

    default void set (int i, double d)
    {
	set (i, getScalar().valueOf (d));
    }
    
    // action on entry i
    public interface Consumer {
	void accept (int i);
    }

    // perform action for all entries
    default void forEach (Consumer action)
    {
	for (int i=0; i<size(); i++)
	    action.accept (i);
    }

}
