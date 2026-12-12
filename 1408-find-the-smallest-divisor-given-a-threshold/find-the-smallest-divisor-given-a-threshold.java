class Solution {

    public boolean possible(int[] nums,int threshold,int divisor){
        int sum = 0;
        for(int num : nums){
            sum += (num + divisor - 1)/divisor;

            if(sum > threshold) return false;
        }
        return sum <= threshold;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1, high = 0;
        
        for(int num : nums){
            high = Math.max(high,num);
        }
        int ans = high;

        while(low <= high){
            int mid = low + (high-low)/2;

            if(possible(nums,threshold,mid)){

                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
}