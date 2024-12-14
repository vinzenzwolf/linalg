package linalg;

// By implementing MultiplicativeGroup<G>, G becomes a multiplicative Abelian group 
public interface MultiplicativeGroup<G>
{
    // g = this (immutable)
    G times (G h);  // g*h
    G inverse();    // 1/g
    G one ();       // 1
}
