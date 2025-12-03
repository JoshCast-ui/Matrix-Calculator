import java.util.Arrays;

/**
 * @param <T> Generic class that is used to fill in the method from the interface
 */

public class Matrix<T extends Number> implements IMatrix<T> {
    private T[][] data;
    private int rows;
    private int cols;

    /**
     * Default Constructor
     */
    public Matrix() {
        this.rows = 0;
        this.cols = 0;
        this.data = (T[][]) new Number[0][0];
    }

    /**
     * Constructor with Generic array name
     * @param data -  an array that can be either of Wrapper in this case(e.g Integer & Double)
     */
    // Overloaded constructor
    public Matrix(T[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = data;
    }

    /**
     * return the amount of rows for the matrix
     */
    @Override
    public Integer numberRows() {
        return this.rows;
    }

    /**
     * return the number of columns for the matrix
     */
    @Override
    public Integer numberCols() {
        return this.cols;
    }

    /**
     * Used to get a specific row in an array
     */
    @Override
    public IMatrix<T> getRow(Integer i) throws MatrixException {
        if (i < 0 || i >= this.rows) {
            throw new MatrixException("Invalid row index");
        }
        T[][] row = (T[][]) new Number[1][this.cols];
        row[0] = this.data[i];
        return new Matrix<>(row);
    }

    /**
     * used to get a specific column in an array
     */
    @Override
    public IMatrix<T> getCol(Integer j) throws MatrixException {
        if (j < 0 || j >= this.cols) {
            throw new MatrixException("Invalid column index");
        }
        T[][] col = (T[][]) new Number[this.rows][1];
        for (int i = 0; i < this.rows; i++) {
            col[i][0] = this.data[i][j];
        }
        return new Matrix<>(col);
    }

    /**
     * Method used to access any element in the array
     */
    @Override
    public T getElement(Integer i, Integer j) throws MatrixException {
        if (i < 0 || i >= this.rows || j < 0 || j >= this.cols) {
            throw new MatrixException("Invalid row or column index");
        }
        return this.data[i][j];
    }
     /**
      * This method adds any two matrices of the same size
      */
    @Override
    public IMatrix<T> addMatrix(IMatrix<T> otherMatrix) throws MatrixException {
        if (this.rows != otherMatrix.numberRows() || this.cols != otherMatrix.numberCols()) {
            throw new MatrixException("Matrices dimensions do not match");
        }
        T[][] result = (T[][]) new Number[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = (T) (Number) (this.data[i][j].doubleValue() + otherMatrix.getElement(i, j).doubleValue());
            }
        }
        return new Matrix<>(result);
    }

    /**
     * This method adds a scalar to the array of type Integer
     */
    @Override
    public IMatrix<T> addScalar(Integer c) {
        T[][] result = (T[][]) new Number[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = (T) (Number) (this.data[i][j].doubleValue() + c);
            }
        }
        return new Matrix<>(result);
    }

    /**
     *  This method adds a scalar to the array of type Double
     */
    @Override
    public IMatrix<Double> addScalar(Double c) {
        Double[][] result = new Double[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = this.data[i][j].doubleValue() + c;
            }
        }
        return new Matrix<>(result);
    }

    /**
     * This method multiplies a scalar Integer to an array
     */
    @Override
    public IMatrix<T> multiplyScalar(Integer c) {
        T[][] result = (T[][]) new Number[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = (T) (Number) (this.data[i][j].doubleValue() * c);
            }
        }
        return new Matrix<>(result);
    }

    /**
     * This method multiplies a scalar Double to an array
     */
    @Override
    public IMatrix<Double> multiplyScalar(Double c) {
        Double[][] result = new Double[this.rows][this.cols];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[i][j] = this.data[i][j].doubleValue() * c;
            }
        }
        return new Matrix<>(result);
    }

    /**
     * This method multiplies two matrices , but it checks if the rows of the first matrix equal the 
     * columns of the 2nd matrix
     */
    @Override
    public IMatrix<T> multiplyMatrix(IMatrix<T> otherMatrix) throws MatrixException {
        if (this.cols != otherMatrix.numberRows()) {
            throw new MatrixException("Matrices cannot be multiplied");
        }
        T[][] result = (T[][]) new Number[this.rows][otherMatrix.numberCols()];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < otherMatrix.numberCols(); j++) {
                result[i][j] = (T) (Number) 0.0;
                for (int k = 0; k < this.cols; k++) {
                    result[i][j] = (T) (Number) (result[i][j].doubleValue() + this.data[i][k].doubleValue() * otherMatrix.getElement(k, j).doubleValue());
                }
            }
        }
        return new Matrix<>(result);
    }

    /**
     * This method transposes a matrices(rows swapped with columns and vice versa)
     */
    @Override
    public IMatrix<T> transpose() {
        T[][] result = (T[][]) new Number[this.cols][this.rows];
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result[j][i] = this.data[i][j];
            }
        }
        return new Matrix<>(result);
    }

    /**
     * Describes the Array in a textual representation
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (T[] row : this.data) {
            sb.append(Arrays.toString(row)).append("\n");
        }
        return sb.toString();
    }
}