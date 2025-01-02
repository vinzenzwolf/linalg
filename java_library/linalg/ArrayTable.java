package linalg;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


class ArrayTable<T> implements Table<T>
{
    private final int height;
    private final int width;
    private final List<List<T>> rows;

    public int height() {
	assert height == rows.size();
	return height;
    }

    // number of columns
    public int width() {
	assert height == 0 || width == rows.get(0).size();
	return width;
    }

    public T get (int i, int j) {
	return rows.get(i).get(j);
    }

    public void set (int i, int j, T t) {
	rows.get(i).set(j, t);
    }

    @Override // from Table
    public void exchangeRows (int i1, int i2) {
	Collections.swap (rows, i1, i2);
    }

    @Override // from Object
    public boolean equals (Object other) {
	if (!(other instanceof ArrayTable<?>)) return false;
	ArrayTable<?> otherTable = (ArrayTable<?>)(other);
	return rows.equals (otherTable.rows);
    }
    
    @Override // from Object
    public int hashCode () {
	return rows.hashCode();
    }

    // Table of given height and width, all entries equal to t
    ArrayTable (T t, int height, int width) {
	this.height = height;
	this.width = width;
	rows = new ArrayList<List<T>> (height);
	for (int i=0; i<height; ++i) {
	    rows.add (new ArrayList<T> (width));
	    for (int j=0; j<width; ++j)
		rows.get(i).add (t);
	}
    }
}
