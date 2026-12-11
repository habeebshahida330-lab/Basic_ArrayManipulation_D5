
import java.util.*;

public class MaxOccurring {
    public static void main(String[] args) {

        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < arr.length; i++) {

            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

        int maxFrequency = 0;
        int answer = Integer.MAX_VALUE;

        // Find maximum frequency
        for (int key : map.keySet()) {

            int frequency = map.get(key);

            if (frequency > maxFrequency) {
                maxFrequency = frequency;
                answer = key;
            }
            else if (frequency == maxFrequency && key < answer) {
                answer = key;
            }
        }

        System.out.println("Maximum occurring element: " + answer);
    }
}
