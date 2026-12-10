package ca.mcgill.ecse420.a3.Q4;

public class SequentialMultiplication {
    /*
    * Multiplies a matrix by a vector
     */
    public static int[] multiply(int[][] M, int[] V){
        int n = V.length; // num of rows of vector V
        int[] result = new int[n];

        if (M[0].length != V.length){
            throw new IllegalArgumentException("");
        }

        for (int i=0; i<n; i++){
            result[i] = MatrixMultiplicationHelpers.dotProduct(M[i], V);
        }

        return result;
    }
}
