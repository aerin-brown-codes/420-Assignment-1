package ca.mcgill.ecse420.a3.Q4;

import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateIdentityMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomVector;

public class MultiplicationTest {
    private static final int MATRIX_SIZE = 2;
    private static int[][] M;
    private static int[] V;

    public static void main(String[] args){
        testSequential();
        //testParallel();
 
    }

    public static void setUp(){
        M = generateIdentityMatrix(MATRIX_SIZE);
        V = generateRandomVector(MATRIX_SIZE);
    }

    public static void testSequential(){
        setUp();
        System.out.println("MxV (sequential):");

        long startSeq = System.nanoTime();
        int[] matrixSeq = SequentialMultiplication.multiply(M, V);
        long endSeq = System.nanoTime();

        long sequentialTime = endSeq - startSeq;
        System.out.println("Sequential: " + sequentialTime / 1000000.0 + " ms");

        System.out.println(MatrixMultiplicationHelpers.verify(matrixSeq, true));
    }

    public static void testParallel(){
        setUp();
        System.out.println("MxV (parallel):");

        long startSeq = System.nanoTime();
        int[] matrixSeq = ParallelMultiplication.multiply(M, V);
        long endSeq = System.nanoTime();

        long sequentialTime = endSeq - startSeq;
        System.out.println("Sequential: " + sequentialTime / 1000000.0 + " ms");

        System.out.println(MatrixMultiplicationHelpers.verify(matrixSeq, false));
    }
}
