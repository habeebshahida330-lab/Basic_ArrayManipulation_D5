
public class MinimumSwapsToGroupElements   {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 6, 3};
        int k = 3;

        int count = 0;

        // Count elements <= K
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= k) {
                count++;
            }
        }

        // Count bad elements in first window
        int bad = 0;

        for (int i = 0; i < count; i++) {
            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // Slide the window
        for (int i = count; i < arr.length; i++) {

            // Remove outgoing element
            if (arr[i - count] > k) {
                bad--;
            }

            // Add incoming element
            if (arr[i] > k) {
                bad++;
            }

            minSwaps = Math.min(minSwaps, bad);
        }

        System.out.println(minSwaps);
    }
}
