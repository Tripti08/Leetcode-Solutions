class Solution {
    public int[] sortedSquares(int[] nums) {
        
        int n = nums.length;
        int[] ans = new int[n];
        int left = 0;
        int right = n-1;
        int index = n-1;

        while(left <= right){
            int leftSquares = nums[left]*nums[left];
            int rightSquares = nums[right]*nums[right];

            if(leftSquares > rightSquares){
                ans[index] = leftSquares;
                index--;
                left++;
            }
            else{
                ans[index] = rightSquares;
                index--;
                right--;
            }
        }
        return ans;
    }
}