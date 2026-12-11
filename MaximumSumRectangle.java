
public class MaximumSumRectangle {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, -1},
            {-3, 4, 5},
            {2, -1, 3}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        int maxSum = Integer.MIN_VALUE;

        // Select starting column
        for (int left = 0; left < cols; left++) {

            int[] temp = new int[rows];

            // Select ending column
            for (int right = left; right < cols; right++) {

                // Add column elements row by row
                for (int i = 0; i < rows; i++) {
                    temp[i] += matrix[i][right];
                }

                // Apply Kadane's algorithm
                int currentSum = temp[0];
                int maxSubarray = temp[0];

                for (int i = 1; i < rows; i++) {

                    currentSum = Math.max(
                        temp[i],
                        currentSum + temp[i]
                    );

                    maxSubarray = Math.max(
                        maxSubarray,
                        currentSum
                    );
                }

                maxSum = Math.max(maxSum, maxSubarray);
            }
        }

        System.out.println("Maximum sum rectangle: " + maxSum);
    }
}
