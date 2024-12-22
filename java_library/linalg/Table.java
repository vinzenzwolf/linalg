package linalg;

public interface Table<F extends Scalar<F>>
{
    F getScalar();            // some element of F
    
    int height();
    int width();
    
    // get entry at index i=0..height-1, j=0..width-1
    F get (int i, int j);

    // set entry at indices i,j
    void set (int i, int j, F f);

    default void set (int i, int j, double d)
    {
	set (i, j, getScalar().valueOf (d));
    }

    // action on entry i,j
    public interface BiConsumer {
	void accept (int i, int j);
    }

    // perform action for all entries
    default void forEach (BiConsumer action)
    {
	for (int i=0; i<height(); i++)
	    for (int j=0; j<width(); j++)
		action.accept (i, j);
    }

    // action on row i or column j
    public interface Consumer {
	void accept (int k);
    }

    // perform action for all rows
    default void forEachRow (Consumer action)
    {
	for (int i=0; i<height(); ++i)
	    action.accept (i);
    }

    // perform action for all columns
    default void forEachColumn (Consumer action)
    {
	for (int j=0; j<width(); ++j)
	    action.accept (j);
    }

}
