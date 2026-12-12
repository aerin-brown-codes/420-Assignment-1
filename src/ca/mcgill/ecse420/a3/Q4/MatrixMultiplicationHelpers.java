package ca.mcgill.ecse420.a3.Q4;


public class MatrixMultiplicationHelpers {
    
    public static int dotProduct(int[] A, int[] B){
        int numRows = A.length;
        int sum=0;

        for (int row=0; row < numRows; row++){
            sum += A[row] * B[row];
        }

        return sum;
    }
    
    /**
     * Populates a matrix of given size with randomly generated integers between 0-10.
     * @param numRows number of rows
     * @param numCols number of cols
     * @return matrix
     */
    public static int[][] generateRandomMatrix (int numRows, int numCols) {
        int matrix[][] = new int[numRows][numCols];
        for (int row = 0 ; row < numRows ; row++ ) {
            for (int col = 0 ; col < numCols ; col++ ) {
                matrix[row][col] =  (int) (Math.random() * 10);
            }
        }
        return matrix;
    }

    public static int[] generateRandomVector(int vectorSize){
        int[] vector = new int[vectorSize];
        for (int i=0; i < vectorSize ; i++){
            vector[i] = (int) (Math.random() * 10);
        }
        return vector;
    }

    /**
     * Print elements of a matrix
     * @param matrix the matrix
     */
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t"); 
            }
            System.out.println(); 
        }
    }

    /**
     *
     */
    public static void printVector(int[] vector){
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + "\t"); 
        }
        System.out.println(); 
        
    }

    /**
     * Generate identity matrix, of same size as the given matrix
     * @return identity matrix of the same size
     */
    public static int[][] generateIdentityMatrix(int matrix_size) {
        int[][] identity = new int[matrix_size][matrix_size];
        for (int i = 0; i < matrix_size; i++) {
            identity[i][i] = 1;
        }
        return identity;
    }

    public static boolean compareVectors(int[] vectorA, int[] vectorB){
        if (vectorA.length != vectorB.length) {
            System.out.println("Vectors are not the same size");
            return false;
        }

        int n = vectorA.length;

        for (int i=0; i<n; i++){
            if (vectorA[i] != vectorB[i]){
                return false;
            }
        }
        
        return true;
    }

    // IxV = V 
    public static boolean verify(int[] vector, boolean isSequential) {
        int n = vector.length;
        int[][] I = generateIdentityMatrix(n);
        int[] check = new int[n];
        
        if (isSequential) {
            System.out.println("Verify vector size (sequential):");

            check = SequentialMultiplication.multiply(I, vector);
            compareVectors(check, vector);

        } else {
            System.out.println("Verify vector size (parallel):");
            
            check = ParallelMultiplication.multiply(I, vector);
            compareVectors(check, vector);

        }
        return true;
    }

    /**
     * 
     * @param task to get the length of duration
     * @return duration of the task
     */
    public static double measureTime(Runnable task) {
        long startTime = System.nanoTime();

        task.run();

        long endTime = System.nanoTime();

        double duration = (endTime-startTime)/1000000.0;

        return duration;
    }
}
