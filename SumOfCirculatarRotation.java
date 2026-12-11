public class SumOfCirculatarRotation {

    public static void main(String[] args) {

        int[] arr = {8, 3, 1, 2};

        int n = arr.length;

        int sum = 0;
        int currentSum = 0;

        // Calculate total sum and initial weighted sum
        for (int i = 0; i < n; i++) {

            sum = sum + arr[i];

            currentSum = currentSum + (i * arr[i]);
        }

        int maxSum = currentSum;

        // Calculate all other rotations
        for (int i = 1; i < n; i++) {

            currentSum = currentSum + sum - (n * arr[n - i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum rotation sum: " + maxSum);
    }
}

    

