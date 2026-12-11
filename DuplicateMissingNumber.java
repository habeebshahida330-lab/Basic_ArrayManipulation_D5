
import java.util.*;

public class DuplicateMissingNumber {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 4, 5};
        int n = arr.length;

        int[] frequency = new int[n + 1];

        // Count frequency of each number
        for (int i = 0; i < arr.length; i++) {
            frequency[arr[i]]++;
        }

        int duplicate = -1;
        int missing = -1;

        // Find duplicate and missing numbers
        for (int i = 1; i <= n; i++) {

            if (frequency[i] == 0) {
                missing = i;
            }

            if (frequency[i] > 1) {
                duplicate = i;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);
    }
}
