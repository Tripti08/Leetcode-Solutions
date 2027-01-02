class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0;
        int currTank = 0;
        int totalTank = 0;

        for(int i=0; i<gas.length; i++){
            int diff = gas[i] - cost[i];

            totalTank += diff;
            currTank += diff;

            if(currTank < 0){
                start = i+1;
                currTank = 0;
            }
        }
        if(totalTank < 0){
                return -1;
            }
            
        return start;
    }
}