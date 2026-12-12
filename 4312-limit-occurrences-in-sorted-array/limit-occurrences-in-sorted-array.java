class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
    
       int idx = 0;

       for(int num : nums){
            if(idx < k || nums[idx-k] != num){
                nums[idx] = num;
                idx++;
            }
       }
       return Arrays.copyOf(nums,idx);
    }
}