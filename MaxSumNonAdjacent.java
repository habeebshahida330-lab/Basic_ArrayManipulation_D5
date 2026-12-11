public class MaxSumNonAdjacent {

    public static int maxSum(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int include = 0;  
        int exclude = 0;  

        for (int num : nums) {
            int newInclude = exclude + num;      
            int newExclude = Math.max(include, exclude); 

            include = newInclude;
            exclude = newExclude;
        }

        return Math.max(include, exclude);
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 7, 10};
        System.out.println(maxSum(nums));  // 13
    }
}