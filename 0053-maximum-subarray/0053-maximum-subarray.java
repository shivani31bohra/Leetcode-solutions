class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        // kadas algorithm
        for (int i = 0 ; i < nums.length ; i ++){
            // Step 1
            sum = sum + nums[i];

            // Step 2
            if ( sum > maxSum){
                maxSum = sum ;
            }

            //  Step 3
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxSum;
    }
}