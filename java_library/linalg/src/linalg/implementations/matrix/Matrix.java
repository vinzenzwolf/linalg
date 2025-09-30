package linalg.implementations.matrix;

import java.util.ArrayList;
import java.util.List;
import linalg.implementations.vector.Vector;
import linalg.interfaces.AbstractMatrix;
import linalg.interfaces.AbstractVector;
import linalg.interfaces.Scalar;

public class Matrix<F extends Scalar<F>> implements AbstractMatrix<Matrix<F>,F>{

    private final List<List<F>> entries;
    private final int rows;
    private final int cols;

    public Matrix(F val, int rows, int cols) {

        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("M x N - Matrix should have M,N greater or equal 1");
        }
        
        entries = new ArrayList<>();
        this.rows = rows;
        this.cols = cols;

        forEachRow(
            (i) -> {
                entries.add(new ArrayList<>());
                forEachCol(_ -> entries.get(i).add(val));
            }
        );
    }
    
    @Override
    public int rows() {
        return rows;
    }

    @Override
    public int cols() {
        return cols;
    }

    @Override
    public F get(int i, int j) {
        return entries.get(i).get(j);
    }

    @Override
    public void set(int i, int j, F value) {
        entries.get(i).set(j, value);
    }

    @Override
    public Matrix<F> plus(Matrix<F> other) {
        if (rows != other.rows() || cols != other.cols()) {
            throw new IllegalArgumentException("Matrices must have the same Dimensions");
        }

        Matrix <F> result = new Matrix<>(get(0,0).zero(), rows, cols);
        result.forEach((i,j) -> result.set(i, j, this.get(i, j).plus(other.get(i, j))));
        
        return result;
    }

    @Override
    public Matrix<F> minus(Matrix<F> other) {
        if (rows != other.rows() || cols != other.cols()) {
            throw new IllegalArgumentException("Matrices must have the same Dimensions");
        }

        Matrix <F> result = new Matrix<>(get(0,0).zero(), rows, cols);
        result.forEach((i,j) -> result.set(i, j, this.get(i, j).minus(other.get(i, j))));
        
        return result;
    }

    @Override
    public Matrix<F> times(Matrix<F> other) {
        if (cols != other.rows()) {
            throw new IllegalArgumentException("Matrices must have the proper Dimensions");
        }
        
        Matrix<F> result = new Matrix<>(get(0,0).zero(), rows, other.cols());

        result.forEach(
            (i,j) -> {
                forEachCol((k) -> result.set(i, j, result.get(i, j).plus(this.get(i, k).times(other.get(k,j)))));
            }
        );
        
        return result;
    }

    @Override
    public AbstractVector<?, F> times(AbstractVector<?, F> v) {
        if (cols != v.size()) {
            throw new IllegalArgumentException("Matrix and Vector should have the appropriate dimensions.");
        }

        Vector<F> result = new Vector<>(get(0, 0).zero(), v.size());

        forEach
        

        return null;
    }

    @Override
    public Matrix<F> scalarMultiply(F c) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'scalarMultiply'");
    }

    @Override
    public Matrix<F> transpose() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'transpose'");
    }

    @Override
    public Matrix<F> zero() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'zero'");
    }

    @Override
    public Matrix<F> identity() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'identity'");
    }

    @Override
    public String toString(){
        
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 9 && i < rows - 1; i++) {
            
            for (int j = 0; j < 9 && j < cols -1; j++) {
                sb.append(String.format("%6s", get(i, j).toString()));
            }
            
            if (cols > 10) {
                sb.append(String.format("%6s", "\u2026"));
            }

            sb.append(String.format("%6s", get(i, rows-1).toString()));
            sb.append("\n");
        }
        
        if (rows > 10) {
            for(int j = 0; j < 10 && j < cols;j++) {
                sb.append(String.format("%6s", "\u22EE"));
            }
            sb.append("\n");
        }

        for (int j = 0; j < 9 && j < cols-1; j++) {
            sb.append(String.format("%6s", get(rows-1, j).toString()));
        }

        if (cols > 10) {
            sb.append(String.format("%6s", "\u2026"));
        }

        sb.append(String.format("%6s", get(rows-1, cols-1).toString()));
        
        sb.append("\n");
        sb.append("(");
        sb.append(rows);
        sb.append(", ");
        sb.append(cols);
        sb.append(") Matrix");

        return sb.toString();
    }

    // Add equals and Hash functions!
}
