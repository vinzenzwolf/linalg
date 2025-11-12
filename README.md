# Algorithms in Linear Algebra

**Author:** Vinzenz Wolf  
**Supervisors:** Prof. Bernd Gärtner, Sebastian Haslebacher  
**Semester:** HS25  

---

## Project Overview
This project develops a Java library for linear algebra algorithms based on the material taught in the first part of the *Lineare Algebra* course.  
Its goal is to demonstrate how these algorithms can be implemented in a **generic and type-safe** way in Java, so that they work over **any algebraic field**.  

All algorithms are tested using **rational numbers**, while no numerical guarantees are provided when using floating-point types.

---

## Library Structure
The library is structured as follows:

```text
src/
└─ main/java/linalg/
   ├─ interfaces/
   ├─ implementations/
   ├─ algorithms/
   ├─ Main.java
   └─ LightsOutGame.java
```

The **interfaces** package contains the fundamental interfaces (and abstract classes), such as 
- *AbstractMatrix*, which describes what a matrix should be capable of 
- *AbstractVector*, which defines the operations supported by a vector
- *Scalar*, which represents an algebraic field

The **implementations** package consists of the actual implementations of the interfaces. 
- *ColumnVector*, *RowVector*, and *Vector* implement the *AbstractVector* interface. While Vector is the main implementation used throughout the project, *ColumnVector* and *RowVector* (used within matrices) support all the vector operations.
- *Matrix* implements the *AbstractMatrix* operations using an ArrayList as data structure for storing the values.
- *Rational*, *Real* and *GF2* implement *Scalar*, so they are implementations of their respective algebraic fields.

The **algorithms** package contains the algorithmic implementations taught in the course, including *GaussElimination*, *CRDecomposition*, *GaussJordanElimination*, and *Subspaces*.

*Main.java* contains a runnable example demonstrating how to use the library.
*LightsOutGame.java* is an implementation of the “Lights Out” game shown in the CS Lens part of the lecture.

---

## Types Overview
This section provides an overview of the most important types. We begin with the field types. 

### Field Types
**Rational** represents a rational number. It is straightforward to initialize and use. Other field types behave similarly.
```java
    // initialize numbers
    Rational x = new Rational (2,5);    // x = (2/5)
    Rational y = new Rational(6,7);     // y = (6/7)

    // do operations
    Rational z = x.plus(y);             // z = x + y 

    // print, compare etc. 
    System.out.println(z);              // (44/35)
    boolean e = x.equals(y);            // e = (x == y) = false
```

### Vector
The **Vector** type is generic over an algebraic field. There are several ways to initialize a vector:
```java
    // creates a vector v of dimension 3, filled with value c
    Rational c = new Rational(1,1);
    Vector<Rational> v1 = new Vector<>(c, 3);
    System.out.println(v1); // [(1), (1), (1)]

    // creates a vector out of an array
    // note: the first argument has to be some instance of the field
    Rational[] array =  new Rational[] {new Rational(1,1), new Rational(2,1), new Rational(3,1)};
    Vector<Rational> v2 = new Vector<>(new Rational(0,1), array);
    System.out.println(v2); // [(1), (2), (3)]

    // creates a copy of vector v1
    Vector<Rational> v3 = new Vector<>(v1);
```

As expected the vector type supports **vector operations**. All vector operations (except set() and those containing “inplace” in the name) are immutable. They create a new vector without modifying the original. Here are some examples of those operations:
```java
    // access the element with index 1 of vector v2
    System.out.println(v2.get(1)); // (2)
    
    // set the element with index 0 to (3)
    v1.set(0,new Rational(3,1)); 
    System.out.println(v1); // [(3), (1), (1)]

    // v4 = v2 + v3
    Vector <Rational> v4 = v2.plus(v3); 
    System.out.println(v4); // [(2), (3), (4)]

    // return the size of a vector
    int size = v1.size();   // 3
    
    // return the (approximate) norm of a vector as double
    double norm = v1.euclideanNorm(); // 3.3166247903554

    // calculate <v3,v4>
    Rational scalarProduct = v3.scalarProduct(v4);
    System.out.println(scalarProduct); // (9)
```

### Matrix
A **Matrix** is also generic over an algebraic field. It can be initialized in several ways, for example:

```java
    // initializes a 3x5 matrix with each entry set to val
    Rational val = new Rational(0, 1);
    Matrix<Rational> A = new Matrix<>(val, 3, 5);
    System.out.println(A);
    /*
        (0)         (0)         (0)         (0)         (0)
        (0)         (0)         (0)         (0)         (0)
        (0)         (0)         (0)         (0)         (0)
    */
```

Matrices support all standard operations from the course. Again, all methods are immutable unless marked otherwise.

```java
    // sets the value of the (0,0)-entry of A to 1
    A.set(0,0, new Rational(1,1));

    // access the value of the (0,0)-entry of A
    System.out.println(A.get(0,0)); // (1)

    // transpose a matrix
    Matrix<Rational> B = A.transpose();

    // matrix matrix multiplication
    Matrix<Rational> C = A.times(B); // 3x3 matrix

    // matrix vector product
    Vector<Rational> v5 = C.times(v4);

```
There are more operations supported, you can find them documented in the *AbstractMatrix* class. 

---

## Implemented Algorithms
All algorithms are located in the **algorithms** package. To use them, create an instance of the respective class with the matrices or vectors you want to manipulate, and then call the documented methods. The algorithms perform immutable operations: they do not modify their inputs.

### Gauss Elimination

The Gauss elimination algorithm can be applied to a matrix ( A ) with either:
- A single right-hand side vector ( b ), or
- Multiple right-hand sides stored in a matrix ( B ) (with each column representing one)

The implementation closely follows the pseudocode from the lecture notes.

Example with a single right-hand side:

```java
    /* We are interested in the linear system: 2x + y = 5,  x + 3y = 6
    * 
    *  Hence A = 2 1     b = 5          and we are looking for [x,y]
    *            1 3         6          such that A * [x,y]^T = b
    */

    Matrix<Rational> A = new Matrix<>(new Rational[][] {
                    {new Rational(2,1), new Rational(1,1)},
                    {new Rational(1,1), new Rational(3,1)}});

    Vector<Rational> b = new Vector<>(new Rational(0,1), new Rational[] { 
                                                                new Rational(5,1), 
                                                                new Rational(6,1)});

    // we initialize the Gauss Elimination object on A and b.
    // note: this class is also programmed with generic type, hence we have to add the field (Rational in this case)
    GaussElimination<Rational> GE = new GaussElimination<>(A,b);

    // now we try to solve the system
    // the eliminate method returns a boolean whether it was successful or not
    boolean success = GE.eliminate();

    if (success) {
        // in the given system GaussElimination is successful
        
        // we can obtain the transformed upper triangular system
        Matrix<Rational> U = GE.getU();
        System.out.println(U);
        // (2)         (1)
        // (0)       (5/2)

        // and the transformed right-hand side c
        Vector<Rational> c = GE.getc();
        System.out.println(c);
        // [(5), (7/2)]

        // we can obtain the solution vector [x,y] using backSubstitute() method
        Vector<Rational> x = GE.backSubstitute();
        System.out.println(x);
        // [(9/5), (7/5)] 
        
        // -> x = 9/5 = 1.8
        // -> y = 7/5 = 1.4
        
    } else {
        System.out.println("System not solvable using Gauss elimination");
    }
```

### Gauss-Jordan Elimination
This algorithm can be initialized in three ways:
- With a matrix ( A ) and a right-hand side vector ( b )
- With a matrix ( A ) and multiple right-hand sides ( B )
- With just a matrix ( A )

As before, the methods have no side effects on the original matrix.

``` java
    // in this example we want to transform a matrix A (equation 3.4 lecture notes) into RREF
        
    Matrix<Rational> A = new Matrix<>(new Rational[][] {
        {new Rational(2,1), new Rational(4,1), new Rational(2,1), new Rational(2,1), new Rational(-2,1)},
        {new Rational(6,1), new Rational(12,1), new Rational(6,1), new Rational(7,1), new Rational(1,1)},
        {new Rational(4,1), new Rational(8,1), new Rational(2,1), new Rational(2,1), new Rational(6,1)}
    });
    
    /*
     * A =    (2)         (4)         (2)         (2)        (-2)
     *        (6)        (12)         (6)         (7)         (1)
     *        (4)         (8)         (2)         (2)         (6)
     */
    
    // initialize elimination object
    GaussJordanElimination<Rational> GJE = new GaussJordanElimination<>(A);

    // do Gauss Jordan elimination
    GJE.eliminate();

    // print out the Matrix in RREF
    System.out.println(GJE.getR());
    
    /* 
     * R =    (1)         (2)         (0)         (0)         (4)
     *        (0)         (0)         (1)         (0)       (-12)
     *        (0)         (0)         (0)         (1)         (7)
     */

    // get rank(A) = 3
    int rank = GJE.rank();
```

### CR Decomposition

The CRDecomposition class computes the CR decomposition of a matrix.

``` java
    /* Example from the lecture:
     * A =  (1)         (2)         (0)         (3)
     *      (2)         (4)         (1)         (4)
     *      (3)         (6)         (2)         (5)
     */

    Matrix<Rational> A = new Matrix<>(new Rational[][] {
        {new Rational(1,1), new Rational(2,1), new Rational(0,1), new Rational(3,1)},
        {new Rational(2,1), new Rational(4,1), new Rational(1,1), new Rational(4,1)},
        {new Rational(3,1), new Rational(6,1), new Rational(2,1), new Rational(5,1)}});

    // initialize CRDecomposition object
    CRDecomposition<Rational> CR = new CRDecomposition<>(A);

    // get the decomposition for A
    Matrix<Rational> C = CR.getC();
    Matrix<Rational> R = CR.getR();

    /* 
     * C =  (1)         (0)         R =     (1)         (2)         (0)         (3)
     *      (2)         (1)                 (0)         (0)         (1)        (-2)    
     *      (3)         (2)
     */
```

### Fundamental Subspaces
The *Subspaces* class computes bases for the fundamental subspaces of a matrix:
the row space, column space, and null space. Each of these is returned as a Basis<F> object, which is immutable and provides convenient methods such as size(), get(i), and asList(). Moreover the Basis type provides a pretty toString() method.

``` java
    /* We want to calculate basis for the fundamental subspaces of
     * A =  (1)         (2)         (0)         (3)
     *      (2)         (4)         (1)         (4)
     *      (3)         (6)         (2)         (5)
     */

    Matrix<Rational> A = new Matrix<>(new Rational[][] {
        {new Rational(1,1), new Rational(2,1), new Rational(0,1), new Rational(3,1)},
        {new Rational(2,1), new Rational(4,1), new Rational(1,1), new Rational(4,1)},
        {new Rational(3,1), new Rational(6,1), new Rational(2,1), new Rational(5,1)}});
    
    // initialize subspace object for A
    Subspaces<Rational> sb = new Subspaces<>(A);
    
    // get the basis
    Basis<Rational> rowSpaceBasis = sb.getRowSpaceBasis();
    Basis<Rational> columnSpaceBasis = sb.getColumnSpaceBasis();
    Basis<Rational> nullSpaceBasis = sb.getNullSpaceBasis();

    /*
     * rowSpaceBasis: 
     * { [(1), (2), (0), (3)],  [(0), (0), (1), (-2)] } 
     * 
     * columnSpaceBasis: 
     * { [(1), (2), (3)],  [(0), (1), (2)] } 
     * 
     * nullSpaceBasis: 
     * { [(-2), (1), (0), (0)],  [(-3), (0), (2), (1)] } 
     */
```

---

## Getting Started

The easiest way to experiment with the library is via Main.java, which contains an executable example. Make sure to import the following packages:
 
``` java
    import linalg.interfaces.*;
    import linalg.implementations.*;
    import linalg.algorithms.*;
```

Otherwise, your IDE might import java.util.Vector by default or is not able to recognize the types, which will cause errors. 

Feel free to explore and extend the library with new functionality. If you are unsure which functions are supported or how they are named, check the source code. It’s designed to be intuitive and easy to follow. All the implementations of the algorithms follow the pseudocode from the lecture. Have fun!
