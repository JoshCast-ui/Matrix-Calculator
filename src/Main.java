import java.util.Scanner;

/**
 * Computer Science 3A
 * Practical Assignment 01
 * @author Joshua Prince
 * student no: 219110836
 * 
 */
public class Main {

	/**
	 * Global variables that 
	 */
    protected static Integer[][] matrix1;
    protected static Integer[][] matrix2;
    protected static Scanner scInput = new Scanner(System.in);
    protected static Integer index1;
    protected static Integer index2;
    protected static Integer index3;
    protected static Integer index4;

    /**
     * Main method that contains the matrix operations to be displayed
     * @param args
     */
    public static void main(String[] args) {

        System.out.println("Enter number of rows for matrix 1: ");
        index1 = scInput.nextInt();

        System.out.println("Enter number of columns for matrix 1: ");
        index2 = scInput.nextInt();

        System.out.println("Enter number of rows for matrix 2: ");
        index3 = scInput.nextInt();

        System.out.println("Enter number of columns for matrix 2: ");
        index4 = scInput.nextInt();

        matrix1 = new Integer[index1][index2];
        matrix2 = new Integer[index3][index4];

        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                matrix1[i][j] = (int) (Math.random() * 100);
            }
        }

        System.out.println("Matrix 1:");
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2[i].length; j++) {
                matrix2[i][j] = (int) (Math.random() * 100);
            }
        }

        System.out.println("Matrix 2:");
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2[i].length; j++) {
                System.out.print(matrix2[i][j] + " ");
            }
            System.out.println();
        }

        /**
         * Try catch containing matrix operations
         */
        try {
            Matrix<Integer> mat1 = new Matrix<>(matrix1);
            Matrix<Integer> mat2 = new Matrix<>(matrix2);

            System.out.println("Matrix 1 + Matrix 2:");
            System.out.println(mat1.addMatrix(mat2));

            System.out.println("Matrix 1 * 2:");
            System.out.println(mat1.multiplyScalar(2));
            
            System.out.println();

            System.out.println("Transpose of Matrix 1:");
            System.out.println(mat1.transpose());

        } catch (MatrixException e) {
            System.err.println(e.getMessage());
        }
    }
}
