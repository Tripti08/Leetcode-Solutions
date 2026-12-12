class Solution {
    public int maxDepth(String s) {
        int curr = 0, max = 0;

        for(int i=0; i<s.length(); i++){
            
            if(s.charAt(i) == '('){
                curr++;
                max = Math.max(curr,max);
            }

            if(s.charAt(i) == ')'){
                curr--;
            }
        }
        return max;
    }
}