package linalg;

public abstract class MutableMatrix<F extends Field<F>>
    implements MutableVectorSpace<MutableMatrix<F>,F>
{  
    // dimensions
    protected final int height;
    protected final int width;
    public int height() {return height; }
    public int width() {return width; }
    
    // get entry at index i=0..height-1, j=0..width-1
    abstract public F get (int i, int j);

    // set entry at indices i,j
    abstract void set (int i, int j, F f);

    // A=A+B (matrix additon)
    @Override // from MutableVectorSpace
    public void add (MutableMatrix<F> B)
    {
	MutableMatrix<F> A = this;
	Dimensions.assertMatch (A.height, A.width, B.height, B.width);
	forEach ((i,j) -> A.set (i, j, A.get(i,j).plus (B.get(i,j))) );
    }

    // A=lambda* (matrix scalar multiplication)
    @Override // from MutableVectorSpace
    public void multiply (F lambda)
    {
	MutableMatrix<F> A = this;
	forEach ( (i,j) -> A.set (i, j, A.get(i,j).times (lambda)) );
    }

    // A==B?
    @Override // from MutableVectorSpace
    public boolean isEqualTo (MutableMatrix<F> B)
    {
	MutableMatrix<F> A = this;
	if (!Dimensions.match (A.height, A.width, B.height, B.width)) return false;
	for (int i=0; i<height; i++)
	    for (int j=0; j<width; j++)
		if (!A.get(i,j).isEqualTo (B.get (i,j))) return false;
	return true;
    }
    
    // action on entry i,j
    protected interface BiConsumer {
	void accept (int i, int j);
    }

    // perform action for all entries
    public void forEach (BiConsumer action)
    {
	for (int i=0; i<height; i++)
	    for (int j=0; j<width; j++)
		action.accept (i, j);
    }

    // action on row i or column j
    protected interface Consumer {
	void accept (int k);
    }

    // perform action for all rows
    public void forEachRow (Consumer action)
    {
	for (int i=0; i<height; ++i)
	    action.accept (i);
    }

    // perform action for all columns
    public void forEachColumn (Consumer action)
    {
	for (int j=0; j<width; ++j)
	    action.accept (j);
    }

    // new mutable h x w matrix
    MutableMatrix (int h, int w)
    {
	Dimensions.assertNonNegative (h, w);
	height = h;
	width = w;
    }
}
