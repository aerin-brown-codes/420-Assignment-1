package ca.mcgill.ecse420.a3.Q4;

import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateIdentityMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomMatrix;
import static ca.mcgill.ecse420.a3.Q4.MatrixMultiplicationHelpers.generateRandomVector;
import java.util.concurrent.*;

public class ParallelMultiplication {
    private static final int MATRIX_SIZE = 2;
    private static ExecutorService threadPool = Executors.newCachedThreadPool();

    
    public static void main(String[] args){
        //int[][] M = generateIdentityMatrix(MATRIX_SIZE);
        int[][] M = generateRandomMatrix(MATRIX_SIZE, MATRIX_SIZE);
        int[] V = generateRandomVector(MATRIX_SIZE);

        testParallel(M, V);
 
    }


    public static int[] multiply(int[][] matrix, int[] vector){
        int n = vector.length; // num of rows of vector V
        int[] result = new int[n];


        if (matrix[0].length != vector.length){
            throw new IllegalArgumentException("");
        }

        try{
            Future<?> future = threadPool.submit(new MultiplicationTask(matrix, vector, 0, n, result)); 
            
            try{
                future.get();
            } catch(Exception e){
                // error catch
                e.printStackTrace();
                System.exit(1); 
            }

            threadPool.shutdown();
            threadPool.awaitTermination(60, TimeUnit.SECONDS); // wait for 30 seconds
        } catch(Exception e){
            // error catch
            e.printStackTrace();
            System.exit(1);
        }

        return result;
    }

    static class MultiplicationTask implements Runnable{
        int[][] matrix;
        int[] vector, result;
        int startRow, numRows;

        MultiplicationTask(int[][] matrix, int[] vector, int startRow, int numRows, int[] result){
            this.matrix = matrix;
            this.vector = vector;
            this.startRow = startRow;
            this.numRows = numRows;
            this.result = result;
        }

        public void run(){
            try{
                // dimmension = 1, base case
                if (numRows == 1){
                    Future<Integer> dotProduct = threadPool.submit(new DotProductTask(matrix[startRow], vector, 0, vector.length));
                    result[startRow] = dotProduct.get();
                } else{
                    Future<?> left = threadPool.submit(new MultiplicationTask(matrix, vector, startRow, numRows/2, result));

                    int newStartRow = startRow + numRows/2;
                    Future<?> right = threadPool.submit(new MultiplicationTask(matrix, vector, newStartRow, numRows-(newStartRow-startRow), result));
                    
                    left.get();
                    right.get();
                }
            } catch(Exception e){
                // error catch
                e.printStackTrace();
                System.exit(1); 
            }
        }
    }

    static class DotProductTask implements Callable<Integer>{
        int[] vector1, vector2;
        int startCol, numCols;

        DotProductTask(int[] vector1, int[] vector2, int startCol, int numCols){
            this.vector1 = vector1;
            this.vector2 = vector2;
            this.startCol = startCol;
            this.numCols = numCols;
        }

        public Integer call(){
            try{
                // base case
                if (numCols == 1){
                    return vector1[startCol] * vector2[startCol];
                } else{
                    // parallel calls
                    Future<Integer> left = threadPool.submit(new DotProductTask(vector1, vector2, startCol, numCols/2));

                    int newStartCol = startCol + numCols/2;
                    Future<Integer> right = threadPool.submit(new DotProductTask(vector1, vector2, newStartCol, numCols-(newStartCol-startCol)));
                    
                    return left.get() + right.get();
                }
            } catch (Exception e){
                // error catch
                e.printStackTrace();
                System.exit(1); 
                return null;
            }
        }
    }

    public static void testParallel(int[][] M, int[] V){
        
        System.out.println("MxV (parallel):");

        System.out.println("matrix M:");
        MatrixMultiplicationHelpers.printMatrix(M);
        
        System.out.println("vector V:");
        MatrixMultiplicationHelpers.printVector(V);

        long startPar = System.nanoTime();
        int[] matrixPar = multiply(M, V);
        long endPar = System.nanoTime();

        long parallelTime = endPar - startPar;
        System.out.println("Parallel: " + parallelTime / 1000000.0 + " ms");

        MatrixMultiplicationHelpers.printVector(matrixPar);
    }
}
