class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder result = new StringBuilder();

        Arrays.sort(strs);

        String start = strs[0];
        String last = strs[strs.length-1];

        for(int i=0; i<start.length(); i++){
            if(start.charAt(i) != last.charAt(i)){
                break;
            }
            result.append(start.charAt(i));
        }
        return result.toString();
    }
}

