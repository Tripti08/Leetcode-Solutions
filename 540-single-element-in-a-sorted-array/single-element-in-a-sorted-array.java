class Solution {
    public int singleNonDuplicate(int[] nums) {
        int start = 0,end = nums.length-1;
        int n = nums.length;

        if(n == 1) return nums[0];
        if(nums[start] != nums[start+1]) return nums[start];
        if(nums[end] != nums[end-1]) return nums[end];

        while(start <= end){
            int mid = start + (end-start)/2;
            if(nums[mid] != nums[mid-1] && nums[mid] != nums[mid+1]){
                return nums[mid];
            }

            if(mid % 2 == 0){
                if(nums[mid-1] == nums[mid]){
                    end = mid-1;
                }
                else{
                    start = mid +1;
                }
            }

            else{
                if(nums[mid] == nums[mid+1]){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }
        return -1;

        // int result = 0;
        // for(int i=0; i<nums.length; i++){
        //     result ^= nums[i];
        // }
        // return result;
    }
}