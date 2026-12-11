
import java.util.Arrays;

public class MinimumMaximumOrder {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        int n = arr.length;

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int i = 0;

        while (left <= right) {

            result[i] = arr[right];
            i++;
            right--;
        }

            if (left <= right) {
                result[i] = arr[left];
                i++;
                left++;
            }
        

        System.out.println(Arrays.toString(result));
    }
}
