class Solution {
    public boolean equalFrequency(String word) {
        for(int i=0; i<word.length(); i++){
            StringBuilder temp = new StringBuilder(word);
            temp.deleteCharAt(i);

            String str = temp.toString();
            int[] f = new int[26];
            for(int j=0; j<str.length(); j++){
                f[str.charAt(j) - 'a']++;
            }

            Set<Integer> s = new HashSet<>();
            for(int j=0; j<26; j++){
                if(f[j] != 0){
                    s.add(f[j]);
                }
            }
            if(s.size() == 1){
                return true;
            }
        }
        return false;
    }
}