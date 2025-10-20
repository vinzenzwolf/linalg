package linalg;

import java.util.Random;
import linalg.algorithms.GaussJordanElimination;
import linalg.implementations.*;

public class LightsOutGame {
    
    private Vector<GF2> startConfiguration;     // stores the startconfiguration in row major order
    private Vector<GF2> solution;               // stores the solution (ith entry == 1 <==> ith button must be pressed)
    private boolean solved;                     // stores internal state if system of equation is solved
    private int m;                              // stores number of rows of the playing field
    private int n;                              // stores number of columns of the playing field      

    // constructor (sets the "gaming field" to m times n with zeros)
    public LightsOutGame(int m, int n) {
        
        if (m <= 0 || n <= 0) {
            throw new IllegalArgumentException("Dimensions of the playboard should be at least 1");
        }
        
        this.m = m;
        this.n = n;
        this.startConfiguration = new Vector<>(new GF2(0), m*n);
        this.solved = false;
    }

    // generates a random startconfiguration
    public void generateRandomConfiguration(){
        Random r = new Random();
        startConfiguration.forEach((i) -> startConfiguration.set(i, new GF2(r.nextInt(2))));
    }

    // convenience method to take custom start configuration (as array in row major order)
    public void takeStartConfiguration(GF2[][] customStart){
        
        if (customStart.length != m || customStart[0].length != n) {
            throw new IllegalArgumentException("Dimension of the array should be M times N");
        }

        for (int row = 0; row < m; row++) {
            for (int column = 0; column < n; column++){
                startConfiguration.set(n*row + column, customStart[row][column]);
            }
        }
    }

    // convenience method to take custom start configuration (as vector in row major order)
    public void takeStartConfiguration(Vector<GF2> customStart) {
        this.startConfiguration = new Vector<>(customStart);
    }

    // prints out the start configuration
    public void printStartConfiguration() {
        printToMatrix(startConfiguration);
    }

    // solves the system
    public boolean solve(){

        Matrix<GF2> A = createButtonMatrix();

        GaussJordanElimination<GF2> solver = new GaussJordanElimination<>(A,startConfiguration);

        solver.eliminate();

        solved = solver.solvable();
        if (!solved) {
            System.out.println("There is no solution to this start configuration!");
            return solved;
        }

        solution = solver.directSolution();

        return solved;
    }

    // prints the solution
    public void printSolution() {

        if (!solved) {
            throw new IllegalStateException("Not possible to print the solution, use solve() before");
        }

        int step = 1;
        Vector<GF2> currentSolutionStep = startConfiguration;


        for (int i = 0; i < m*n; i++){

            if (!solution.get(i).isZero()){
                
                Vector<GF2> currentButton = generateButtonVector(i);
                
                System.out.println("Step " + (step++) + ":");
                printMatricesAsEquation(currentSolutionStep, currentButton, currentSolutionStep = currentSolutionStep.plus(currentButton));
                System.out.println("");
            }

        }


    }

    // getter method for the solution
    public Vector<GF2> getSolution(){
        return new Vector<>(solution);
    }

    // public method to generate the ith button (also used for testing)
    public Vector<GF2> generateButtonVector(int index) {
        Vector<GF2> button = new Vector<>(new GF2(0), m*n);

        // set the middle button to 1
        button.set(index, new GF2(1));

        // calculate board indices out of index
        int i = index / n;
        int j = index % n;

        // set top button to 1
        if (i > 0) {
            button.set(index - n, new GF2(1));
        }

        // set bottom button to 1
        if (i < m - 1) {
            button.set(index + n, new GF2(1));
        }

        // set left button to 1
        if (j > 0) {
            button.set(index - 1, new GF2(1));
        }

        // set right button to 1
        if (j < n - 1) {
            button.set(index + 1, new GF2(1));
        }

        return button;
    }

    // internal method to create the button matrix
    private Matrix<GF2> createButtonMatrix(){

        Matrix<GF2> buttons = new Matrix<>(new GF2(0),m*n,m*n);

        for (int column = 0; column < m*n; column++) {

            Vector<GF2> button = generateButtonVector(column);
            
            for (int row = 0; row < m*n; row++) {
                buttons.set(row, column, button.get(row));
            }
        }

        return buttons;
    }

    // internal method to print a Vector in row major order as a m times n matrix
    private  void printToMatrix(Vector<GF2> v) {
        for (int i = 0; i < m; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < n; j++) {
                row.append(v.get(i * n + j));
                if (j < n - 1) row.append(" ");
            }
            System.out.println(row);
        }
    }
    
    // used to show the solution steps (generated by ChatGPT)
    private void printMatricesAsEquation(Vector<GF2> A, Vector<GF2> B, Vector<GF2> C) {
        for (int i = 0; i < m; i++) {
            StringBuilder line = new StringBuilder();

            // ---- Matrix A ----
            for (int j = 0; j < n; j++) {
                line.append(A.get(i * n + j)).append(" ");
            }

            // + sign (centered at middle row)
            line.append("  ").append(i == m / 2 ? "+" : " ").append("  ");

            // ---- Matrix B ----
            for (int j = 0; j < n; j++) {
                line.append(B.get(i * n + j)).append(" ");
            }

            // = sign (centered at middle row)
            line.append("  ").append(i == m / 2 ? "=" : " ").append("  ");

            // ---- Matrix C ----
            for (int j = 0; j < n; j++) {
                line.append(C.get(i * n + j)).append(" ");
            }

            System.out.println(line);
        }
    }
}