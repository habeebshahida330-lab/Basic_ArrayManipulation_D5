
public class SubarraysProductLessThanK {
    public static void main(String[] args) {

        int[] arr = {10, 5, 2, 6};
        int k = 100;

        int left = 0;
        int product = 1;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {

            product = product * arr[right];

            // Reduce product if it becomes >= k
            while (left <= right && product >= k) {
                product = product / arr[left];
                left++;
            }

            // Count valid subarrays ending at right
            count = count + (right - left + 1);
        }

        System.out.println("Number of subarrays: " + count);
    }
}
