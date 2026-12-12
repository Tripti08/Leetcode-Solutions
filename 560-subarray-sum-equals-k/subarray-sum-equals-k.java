class Solution {
    public int subarraySum(int[] nums, int k) {
    //   int n = nums.length;
    //     int[] prefix = new int[n + 1];
        
    //     prefix[0] = 0;
    //     for (int i = 1; i <= n; i++) {
    //         prefix[i] = prefix[i - 1] + nums[i - 1];
    //     }
        
    //     int count = 0;
        
    //     for (int i = 0; i < n; i++) {
    //         for (int j = i; j < n; j++) {
    //             if (prefix[j + 1] - prefix[i] == k) {
    //                 count++;
    //             }
    //         }
    //     }
        
    //     return count;

    // HashMap<Integer,Integer> map = new HashMap<>();

    // map.put(0,1);

    // int prefixSum = 0;
    // int count = 0;

    // for(int num : nums){
    //     prefixSum += num;

    //     if(map.contains(prefixSum -k)){
    //         count += map.get(prefixSum-k);
    //     }

    //     map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
    // }
    // return count;
  

  int count = 0;
  for(int i=0; i<nums.length; i++){
    int result = 0;
    for(int j=i; j<nums.length; j++){
        result += nums[j];

        if(result == k){
            count++;
        }
    }
  }
  return count;
    }
}