package linalg;

public interface Sequence<F extends Field<F>>
{
    int size();
    
    // get entry at index i=0..size()-1
    F get (int i);

    // set entry at index i to f
    void set (int i, F f);
}
