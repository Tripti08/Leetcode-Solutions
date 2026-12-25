class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder str = new StringBuilder(s);

        int left = 0;
        int right = s.length()-1;

        while(left < right){

            if(!Character.isLetter(str.charAt(left))){
                left++;
            }
            else if(!Character.isLetter(str.charAt(right))){
                right--;
            }
            else{
                char temp = str.charAt(left);
                str.setCharAt(left,str.charAt(right));
                str.setCharAt(right,temp); 
                left++;
                right--;
            }
        }
        return str.toString();
    }
}




