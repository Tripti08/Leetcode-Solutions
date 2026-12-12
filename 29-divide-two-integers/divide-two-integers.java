class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == Integer.MIN_VALUE && divisor == -1)
        return Integer.MAX_VALUE;

        boolean negative = (dividend < 0) ^ (divisor < 0);

        long dividend1 = Math.abs((long) dividend);
        long divisor1 = Math.abs((long) divisor);


        int ans = 0;

        while(dividend1 >= divisor1){
            int count = 0;
            while(dividend1 >= (divisor1 << (count+1)))
            count++;

            ans += (1<<count);
            dividend1 = dividend1 - (divisor1 << count);
        } 
        return negative ? -ans : ans;
    }
}