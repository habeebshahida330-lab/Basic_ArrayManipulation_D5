
import java.util.Arrays;

public class ReplaceRank {
    public static void main(String[] args) {

        int[] arr = {40, 20, 10, 30};

        int n = arr.length;

        int[] sorted = arr.clone();

        Arrays.sort(sorted);

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (arr[i] == sorted[j]) {

                    result[i] = j + 1;
                    break;
                }
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
