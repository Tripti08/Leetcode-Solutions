class Solution {

    static int firstOcurrence(int[] nums,int target){
        int fo = -1;
        int start = 0; 
        int end = nums.length-1;

        while(start <= end){
            int mid = start + (end-start)/2;

            if(nums[mid] == target){
                fo = mid;
                end = mid-1;
            }
            else if(nums[mid] < target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return fo;
    }

    static int lastOcurrence(int[] nums,int target){
        int lo = -1;
        int start = 0;
        int end = nums.length-1;

        while(start <= end){
            int mid = start + (end-start)/2;

            if(nums[mid] == target){
                lo = mid;
                start = mid+1;
            }

            else if(nums[mid] < target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return lo;
    }


    public int[] searchRange(int[] nums, int target) {
      int[] ans = new int[2];
      ans[0] = firstOcurrence(nums,target);
      ans[1] = lastOcurrence(nums,target);
      return ans;  
    }
}