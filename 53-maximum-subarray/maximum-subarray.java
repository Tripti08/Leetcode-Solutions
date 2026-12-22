class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int maxSum = nums[0];

        for(int i=1; i<nums.length; i++){
            int sum = currSum + nums[i];

            currSum = Math.max(sum,nums[i]);
            maxSum = Math.max(currSum,maxSum);
        }
        return maxSum;
    }
}
