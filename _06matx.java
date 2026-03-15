/* 
Q6: Write a Java program to add and multiply two matrices
 */
import java.util.Scanner;
public class _06matx{
    
    // Method to read a matrix
    public static int[][] readMatrix(Scanner sc, int rows, int cols, String matrixName) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter elements of " + matrixName + " (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }
        return matrix;
    }
    
    // Method to display a matrix
    public static void displayMatrix(int[][] matrix, String matrixName) {
        System.out.println("\n" + matrixName + ":");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    // Method to add two matrices
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }
    
    // Method to multiply two matrices
    public static int[][] multiplyMatrices(int[][] matrix1, int[][] matrix2) {
        int rows1 = matrix1.length;
        int cols1 = matrix1[0].length;
        int cols2 = matrix2[0].length;
        int[][] result = new int[rows1][cols2];
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                result[i][j] = 0;
                for (int k = 0; k < cols1; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        return result;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Matrix Operations ===\n");
        // Input for first matrix
        System.out.print("Enter number of rows for Matrix 1: ");
        int rows1 = sc.nextInt();
        System.out.print("Enter number of columns for Matrix 1: ");
        int cols1 = sc.nextInt();
        int[][] matrix1 = readMatrix(sc, rows1, cols1, "Matrix 1");
        // Input for second matrix
        System.out.print("\nEnter number of rows for Matrix 2: ");
        int rows2 = sc.nextInt();
        System.out.print("Enter number of columns for Matrix 2: ");
        int cols2 = sc.nextInt();       
        int[][] matrix2 = readMatrix(sc, rows2, cols2, "Matrix 2");
        // Display input matrices
        displayMatrix(matrix1, "Matrix 1");
        displayMatrix(matrix2, "Matrix 2");  
        // Matrix Addition
        if (rows1 == rows2 && cols1 == cols2) {
            int[][] sum = addMatrices(matrix1, matrix2);
            displayMatrix(sum, "Sum of Matrices");
        } else {
            System.out.println("\nMatrix addition not possible! Dimensions must be same.");
        }
        // Matrix Multiplication
        if (cols1 == rows2) {
            int[][] product = multiplyMatrices(matrix1, matrix2);
            displayMatrix(product, "Product of Matrices");
        } else {
            System.out.println("\nMatrix multiplication not possible!");
            System.out.println("Number of columns in Matrix 1 must equal number of rows in Matrix 2.");
        } 
        sc.close();
    }
}