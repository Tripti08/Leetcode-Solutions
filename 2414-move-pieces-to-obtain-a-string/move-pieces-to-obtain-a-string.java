class Solution {
    public boolean canChange(String start, String target) {
        String s1 = start.replace("_","");
        String s2 = target.replace("_","");

        if(!s1.equals(s2))return false;

        int i = 0;
        int j = 0;

        while(i < start.length() && j < target.length()){

            if(start.charAt(i) == '_'){
                i++;
                continue;
            }

            if(target.charAt(j) == '_'){
                j++;
                continue;
            }

            if(start.charAt(i) == 'L' && i<j){
                return false;
            }

            if(start.charAt(i) == 'R' && i>j){
                return false;
            }

            i++;
            j++;
        }
        return true;
    }
}