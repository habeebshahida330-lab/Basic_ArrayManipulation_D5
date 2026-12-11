public class MinJumps {

    public static int minJumps(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        if (nums[0] == 0) return -1;  // stuck at the start

        int jumps = 0;
        int currentEnd = 0;   // farthest index reachable with 'jumps' jumps
        int farthest = 0;     // farthest index reachable with 'jumps + 1' jumps

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {      // must jump to go further
                if (farthest <= i) return -1;  // can't progress
                jumps++;
                currentEnd = farthest;

                if (currentEnd >= nums.length - 1) break;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println(minJumps(nums));  // 2
    }
}