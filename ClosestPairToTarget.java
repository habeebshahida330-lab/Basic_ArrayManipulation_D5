import java.util.*;

public class ClosestPairToTarget {

    public static int[] closestPair(int[] nums, int k) {
        if (nums == null || nums.length < 2) return new int[0];

        Arrays.sort(nums);

        int left = 0, right = nums.length - 1;
        int bestLeft = left, bestRight = right;
        long minDiff = Long.MAX_VALUE;

        while (left < right) {
            long sum = (long) nums[left] + nums[right];
            long diff = Math.abs(sum - k);

            if (diff < minDiff) {
                minDiff = diff;
                bestLeft = left;
                bestRight = right;
            }

            if (sum == k) break;        
            else if (sum < k) left++;    
            else right--;                
        }

        return new int[]{nums[bestLeft], nums[bestRight]};
    }

    public static void main(String[] args) {
        int[] nums = {10, 22, 28, 29, 30, 40};
        int k = 54;

        int[] pair = closestPair(nums, k);
        System.out.println(pair[0] + " + " + pair[1] + " = " + (pair[0] + pair[1]));
        // 22 + 30 = 52
    }
}