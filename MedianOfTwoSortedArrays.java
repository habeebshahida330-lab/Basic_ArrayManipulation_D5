
public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {

        int[] arr1 = {1, 3};
        int[] arr2 = {2};

        int n = arr1.length;
        int m = arr2.length;

        int total = n + m;

        int left = 0;
        int right = 0;

        int previous = 0;
        int current = 0;

        // Find middle elements
        for (int i = 0; i <= total / 2; i++) {

            previous = current;

            if (left < n && (right >= m || arr1[left] <= arr2[right])) {
                current = arr1[left];
                left++;
            } else {
                current = arr2[right];
                right++;
            }
        }

        double median;

        if (total % 2 == 1) {
            median = current;
        } else {
            median = (previous + current) / 2.0;
        }

        System.out.println("Median: " + median);
    }
}
