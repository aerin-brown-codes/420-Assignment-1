package ca.mcgill.ecse420.a3.Q4;

import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomVector;
import static ca.mcgill.ecse420.a3.Q4.SequentialMultiplication.multiply;

public class MultiplicationTest {
    private static final int MATRIX_SIZE = 2;
    private static int[][] M;
    private static int[] V;

    public static void main(String[] args){
        testSequential();
    }

    public static void setUp(){
        M = generateRandomMatrix(MATRIX_SIZE, MATRIX_SIZE);
        V = generateRandomVector(MATRIX_SIZE);
    }

    public static void testSequential(){
        setUp();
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
