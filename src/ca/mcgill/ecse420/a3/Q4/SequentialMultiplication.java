package ca.mcgill.ecse420.a3.Q4;

import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateIdentityMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomVector;

public class SequentialMultiplication {
    private static final int MATRIX_SIZE = 2;
    
    public static void main(String[] args){
        //int[][] M = generateIdentityMatrix(MATRIX_SIZE);
        int[][] M = generateRandomMatrix(MATRIX_SIZE, MATRIX_SIZE);
        int[] V = generateRandomVector(MATRIX_SIZE);
        
        testSequential(M, V);
    }

    public static int[] multiply(int[][] matrix, int[] vector){
        int n = vector.length; // num of rows of vector V
        int[] result = new int[n];

        if (matrix[0].length != vector.length){
            throw new IllegalArgumentException("");
        }

        for (int i=0; i<n; i++){
            result[i] = MatrixMultiplicationHelpers.dotProduct(matrix[i], vector);
        }

        return result;
    }

    
    public static void testSequential(int[][] M, int[] V){
        System.out.println("MxV (sequential):");

        System.out.println("matrix M:");
        MatrixMultiplicationHelpers.printMatrix(M);
        
        System.out.println("vector V:");
        MatrixMultiplicationHelpers.printVector(V);

        long startSeq = System.nanoTime();
        int[] matrixSeq = multiply(M, V);
        long endSeq = System.nanoTime();

        long sequentialTime = endSeq - startSeq;
        System.out.println("Sequential: " + sequentialTime / 1000000.0 + " ms");

        MatrixMultiplicationHelpers.printVector(matrixSeq);
    }
}
