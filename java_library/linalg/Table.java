package linalg;

interface Table<T> extends TableUtil<T>
{
    int height();
    int width();

    // returns entry in row i and column j 
    T get (int i, int j);

    // sets entry in row i and column j to f
    void set (int i, int j, T t);

    // swaps two rows
    default void exchangeRows (int i1, int i2)
    {
	forEachColumn (j -> {
		T t = get (i1, j);
		set (i1, j, get (i2, j));
		set (i2, j, t);
	    });
    }

    // swaps two columns
    default void exchangeColumns (int j1, int j2)
    {
	forEachRow (i -> {
		T t = get (i, j1);
		set (i, j1, get (i, j2));
		set (i, j2, t);
	    });
    }
}
