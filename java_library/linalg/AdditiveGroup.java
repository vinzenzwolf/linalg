package linalg;

// By implementing AdditiveGroup<G>, G becomes an additive Abelian group 
public interface AdditiveGroup<G>
{
    // g = this (immutable)
    G plus (G h);   // g+h
    G negative ();  // -g
    G zero();       // 0
}
